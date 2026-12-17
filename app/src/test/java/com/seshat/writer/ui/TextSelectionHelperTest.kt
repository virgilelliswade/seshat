package com.seshat.writer.ui

import androidx.compose.ui.text.TextRange
import org.junit.Assert.assertEquals
import org.junit.Test

class TextSelectionHelperTest {

    @Test
    fun `findWordRangeAt highlights full word on middle click`() {
        val text = "INT. GREAT LIBRARY - NIGHT"
        val range = findWordRangeAt(text, 7) // inside "GREAT"
        assertEquals(TextRange(5, 10), range)
        assertEquals("GREAT", text.substring(range.start, range.end))
    }

    @Test
    fun `findWordRangeAt preserves apostrophes and hyphens`() {
        val text = "He doesn't want a half-baked plan."
        val contraction = findWordRangeAt(text, 6) // inside "doesn't"
        assertEquals("doesn't", text.substring(contraction.start, contraction.end))

        val hyphenated = findWordRangeAt(text, 22) // inside "half-baked"
        assertEquals("half-baked", text.substring(hyphenated.start, hyphenated.end))
    }

    @Test
    fun `findWordRangeAt handles end of string and empty text safely`() {
        assertEquals(TextRange(0), findWordRangeAt("", 0))
        val text = "FADE OUT"
        val endRange = findWordRangeAt(text, text.length)
        assertEquals("OUT", text.substring(endRange.start, endRange.end))
    }
}
