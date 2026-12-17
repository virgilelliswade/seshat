package com.seshat.writer.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToDownIgnoreConsumed
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextRange
import kotlin.math.hypot

/**
 * Finds the full word [TextRange] surrounding [offset] in [text].
 * Supports letters, digits, straight/curly apostrophes (e.g. "don't"), and internal hyphens.
 */
fun findWordRangeAt(text: String, offset: Int): TextRange {
    if (text.isEmpty()) return TextRange(0)
    val clamped = offset.coerceIn(0, text.length)

    fun isWordChar(c: Char): Boolean =
        c.isLetterOrDigit() || c == '\'' || c == '\u2019' || c == '-' || c == '_'

    var anchor = if (clamped == text.length) clamped - 1 else clamped
    if (!isWordChar(text[anchor]) && anchor > 0 && isWordChar(text[anchor - 1])) {
        anchor -= 1
    }

    if (isWordChar(text[anchor])) {
        var start = anchor
        while (start > 0 && isWordChar(text[start - 1])) {
            start--
        }
        var end = anchor + 1
        while (end < text.length && isWordChar(text[end])) {
            end++
        }
        return TextRange(start, end)
    } else {
        // Double-clicked on whitespace or punctuation: select contiguous non-word run
        var start = anchor
        while (start > 0 && !isWordChar(text[start - 1])) {
            start--
        }
        var end = anchor + 1
        while (end < text.length && !isWordChar(text[end])) {
            end++
        }
        return TextRange(start, end)
    }
}

/**
 * Adds universal desktop & mobile text-selection mechanics to any [androidx.compose.foundation.text.BasicTextField]:
 * 1. **Double-click a word** to highlight that entire word cleanly.
 * 2. **Triple-click** to highlight the entire block / paragraph.
 * 3. **Click-and-drag vertically across blocks** (directly from inside text) to highlight
 *    entire blocks for copy, cut, paste, or deletion — while keeping normal intra-block
 *    character drag-selection completely intact when staying inside the same block.
 */
fun Modifier.wordSelectAndCrossBlockDrag(
    key: Any?,
    getText: () -> String,
    getTextLayoutResult: () -> TextLayoutResult?,
    onSelectRange: (TextRange) -> Unit,
    getBlockCoordinates: (() -> LayoutCoordinates?)? = null,
    onCrossBlockDragStart: (() -> Unit)? = null,
    onCrossBlockDragMove: ((Float) -> Unit)? = null,
    onCrossBlockDragEnd: (() -> Unit)? = null,
    onSingleTapClearMultiHighlight: (() -> Unit)? = null
): Modifier = this.pointerInput(key) {
    var lastTapTimeMs = 0L
    var lastTapPos = Offset.Zero
    var tapCount = 0

    awaitPointerEventScope {
        while (true) {
            val downEvent = awaitPointerEvent(PointerEventPass.Initial)
            val downChange = downEvent.changes.firstOrNull { it.changedToDownIgnoreConsumed() } ?: continue
            val downPos = downChange.position
            val now = System.currentTimeMillis()
            val dist = hypot((downPos.x - lastTapPos.x).toDouble(), (downPos.y - lastTapPos.y).toDouble())

            if (now - lastTapTimeMs <= 380L && dist <= 24.0) {
                tapCount = (tapCount + 1).coerceAtMost(3)
            } else {
                tapCount = 1
            }
            lastTapTimeMs = now
            lastTapPos = downPos

            val text = getText()
            if (tapCount == 2 && text.isNotEmpty()) {
                val layout = getTextLayoutResult()
                if (layout != null) {
                    val offset = layout.getOffsetForPosition(downPos)
                    val wordRange = findWordRangeAt(text, offset)
                    onSingleTapClearMultiHighlight?.invoke()
                    onSelectRange(wordRange)
                    downChange.consume()
                }
            } else if (tapCount == 3 && text.isNotEmpty()) {
                onSingleTapClearMultiHighlight?.invoke()
                onSelectRange(TextRange(0, text.length))
                downChange.consume()
            } else if (tapCount == 1) {
                onSingleTapClearMultiHighlight?.invoke()
            }

            // Track pointer until release to detect cross-block vertical drag directly from text
            val pointerId = downChange.id
            var isCrossBlockDragging = false
            while (true) {
                val moveEvent = awaitPointerEvent(PointerEventPass.Initial)
                val change = moveEvent.changes.firstOrNull { it.id == pointerId } ?: break
                if (change.changedToUpIgnoreConsumed() || !change.pressed) {
                    if (isCrossBlockDragging) {
                        onCrossBlockDragEnd?.invoke()
                    }
                    break
                }

                if (tapCount == 1 && getBlockCoordinates != null && onCrossBlockDragMove != null) {
                    val coords = getBlockCoordinates()
                    if (coords != null && coords.isAttached) {
                        val ownBounds = coords.boundsInRoot()
                        val rootY = coords.localToRoot(change.position).y
                        if (!isCrossBlockDragging && (rootY < ownBounds.top - 4f || rootY > ownBounds.bottom + 4f)) {
                            isCrossBlockDragging = true
                            onCrossBlockDragStart?.invoke()
                        }
                        if (isCrossBlockDragging) {
                            onCrossBlockDragMove(rootY)
                            change.consume()
                        }
                    }
                }
            }
        }
    }
}

/**
 * Lightweight modifier for standalone text fields (Story Bible, Lore, Character Dossiers)
 * that adds double-click word highlighting and triple-click paragraph/field highlighting.
 */
fun Modifier.doubleClickWordSelect(
    key: Any?,
    getText: () -> String,
    getTextLayoutResult: () -> TextLayoutResult?,
    onSelectRange: (TextRange) -> Unit
): Modifier = wordSelectAndCrossBlockDrag(
    key = key,
    getText = getText,
    getTextLayoutResult = getTextLayoutResult,
    onSelectRange = onSelectRange
)
