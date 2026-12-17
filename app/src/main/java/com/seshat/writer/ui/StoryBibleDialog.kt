package com.seshat.writer.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.hoverable
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import com.seshat.writer.ui.theme.MainAppFontFamily
import com.seshat.writer.ui.theme.StudioMonoFontFamily
import com.seshat.writer.ui.theme.ScribeStarNeonRed
import com.seshat.writer.ui.theme.neonBloom
import com.seshat.writer.ui.theme.smokedGlassBrush
import com.seshat.writer.ui.theme.opticalPillBrush
import com.seshat.writer.ui.theme.prismaticGlassBorder
import com.seshat.writer.ui.theme.ambientWorkspaceBrush
import com.seshat.writer.ui.theme.LocalSeshatDarkTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.ui.res.painterResource
import com.seshat.writer.R
import com.seshat.writer.library.ProjectFormat
import com.seshat.writer.library.ScreenplayType
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import java.util.UUID
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.asImageBitmap
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.layout.ContentScale
import com.seshat.writer.ai.AiClient
import com.seshat.writer.ai.AiPreferences
import java.io.File
import java.io.FileOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.seshat.writer.bible.CharacterDossier
import com.seshat.writer.bible.LocationCodex
import com.seshat.writer.bible.LoreDocument
import com.seshat.writer.bible.StoryBeat
import com.seshat.writer.bible.StoryBible
import com.seshat.writer.bible.StoryBibleRepository
import com.seshat.writer.bible.TvEpisodeOutline
import com.seshat.writer.bible.TvSeriesBibleConfig
import com.seshat.writer.universe.BlendedAssignment
import com.seshat.writer.universe.BlendedUniverseProject
import com.seshat.writer.universe.BranchRole
import com.seshat.writer.universe.UniverseTimelineEra
import com.seshat.writer.universe.UniverseTimelineEvent
import com.seshat.writer.firstdraft.FirstDraftStage
import com.seshat.writer.firstdraft.FirstDraftState
import com.seshat.writer.firstdraft.FirstDraftTextMetrics
import com.seshat.writer.ui.theme.ElectrumGold
import com.seshat.writer.ui.theme.LightGold
import com.seshat.writer.ui.theme.ObsidianBlack
import com.seshat.writer.ui.theme.ObsidianSurface
import com.seshat.writer.ui.theme.ObsidianSurfaceVariant
import com.seshat.writer.ui.theme.ScreenplayCourierFontFamily
import com.seshat.writer.ui.theme.ScreenplayTextDark
import com.seshat.writer.ui.theme.ScreenplayTextMuted
import com.seshat.writer.ui.theme.DeskBackground
import com.seshat.writer.ui.theme.StudioIconType
import com.seshat.writer.ui.theme.StudioMonoIcon
import com.seshat.writer.ui.theme.floatingGlassIsland
import com.seshat.writer.ui.theme.parseStudioButtonLabel

private data class SeriesHubDescriptor(
    val tabLabel: String,
    val icon: String,
    val headerTitle: String,
    val description: String,
    val seriesTitleLabel: String,
    val formatLabel: String,
    val formatOptions: List<String>,
    val arcLabel: String,
    val arcPlaceholder: String,
    val itemsSectionTitle: String,
    val addItemButtonLabel: String,
    val itemPrefix: String,
    val itemTitleLabel: String,
    val itemStoryALabel: String,
    val itemStoryBLabel: String
)

private fun getSeriesHubDescriptor(
    projectFormat: ProjectFormat,
    screenplayType: ScreenplayType
): SeriesHubDescriptor {
    val isTv = projectFormat == ProjectFormat.TV_SERIES ||
            (projectFormat == ProjectFormat.SCREENPLAY &&
                    (screenplayType == ScreenplayType.TV_HOUR_DRAMA || screenplayType == ScreenplayType.TV_HALF_HOUR_COMEDY))

    return when {
        isTv -> SeriesHubDescriptor(
            tabLabel = "📺 TV Hub",
            icon = "📺",
            headerTitle = "TV SHOW BIBLE HUB",
            description = "A multi-script workspace linking episodic scripts to one unified Master Lore Document. Track season arcs, A/B episodic storylines, and character transformations.",
            seriesTitleLabel = "Series Title",
            formatLabel = "Format",
            formatOptions = listOf(
                "1-Hour Serialized Drama",
                "1-Hour Episodic Procedural",
                "30-Min Single-Cam Comedy",
                "30-Min Multi-Cam Sitcom",
                "Limited / Mini-Series (4-8 Ep)",
                "Anthology Series",
                "Animated Series (22-Min)",
                "Custom / Other..."
            ),
            arcLabel = "Season 1 Overarching Arc & Central Dramatic Question",
            arcPlaceholder = "Describe the engine that drives the whole season from Episode 1 to the Season Finale.",
            itemsSectionTitle = "EPISODES",
            addItemButtonLabel = "Add Episode",
            itemPrefix = "EP.",
            itemTitleLabel = "Episode Title",
            itemStoryALabel = "A-Story (Central Episode Engine)",
            itemStoryBLabel = "B-Story (Secondary Character Arc)"
        )
        projectFormat == ProjectFormat.NOVEL -> SeriesHubDescriptor(
            tabLabel = "📚 Book Series Hub",
            icon = "📚",
            headerTitle = "BOOK SERIES & SAGA HUB",
            description = "A multi-book saga workspace linking volumes to one unified Master Lore Document. Track overarching saga arcs, book-by-book storylines, and character transformations across volumes.",
            seriesTitleLabel = "Book Series / Saga Title",
            formatLabel = "Format",
            formatOptions = listOf(
                "Standalone Novel",
                "Book Trilogy (3 Books)",
                "Duology (2 Books)",
                "Ongoing Book Series (4+ Volumes)",
                "Novella Series",
                "Standalone with Sequel Potential",
                "Anthology / Short Story Collection",
                "Custom / Other..."
            ),
            arcLabel = "Overarching Saga Arc & Mythos",
            arcPlaceholder = "Describe the master narrative arc spanning from Volume 1 through the series climax.",
            itemsSectionTitle = "VOLUMES & INSTALLMENTS",
            addItemButtonLabel = "Add Volume",
            itemPrefix = "VOL.",
            itemTitleLabel = "Book / Volume Title",
            itemStoryALabel = "Primary Narrative & Climax",
            itemStoryBLabel = "Subplot & Long-Term Saga Thread"
        )
        projectFormat == ProjectFormat.STAGE_PLAY -> SeriesHubDescriptor(
            tabLabel = "🎭 Staging Hub",
            icon = "🎭",
            headerTitle = "PRODUCTION & STAGING HUB",
            description = "A theatrical workspace linking acts and repertory performances to one unified Master Lore Document. Track staging directions, act breaks, and dramatic developments.",
            seriesTitleLabel = "Production / Repertory Title",
            formatLabel = "Format",
            formatOptions = listOf(
                "Full-Length Two-Act Play",
                "Three-Act Dramatic Play",
                "One-Act Play",
                "Musical Theater (Two Acts)",
                "Repertory Cycle / Multi-Play",
                "Chamber Drama",
                "Custom / Other..."
            ),
            arcLabel = "Thematic Arc & Production Vision",
            arcPlaceholder = "Describe the staging concepts, dramatic progression, and thematic unity.",
            itemsSectionTitle = "ACTS & STAGING",
            addItemButtonLabel = "Add Act",
            itemPrefix = "ACT",
            itemTitleLabel = "Act / Staging Title",
            itemStoryALabel = "Primary Theatrical Drama",
            itemStoryBLabel = "Staging Focus & Character Beat"
        )
        projectFormat == ProjectFormat.COMIC_BOOK -> SeriesHubDescriptor(
            tabLabel = "💥 Comic Series Hub",
            icon = "💥",
            headerTitle = "COMIC SERIES & RUN HUB",
            description = "A multi-issue comic universe workspace linking issue scripts to one unified Master Lore Document. Track master run arcs, issue hooks, and character transformations.",
            seriesTitleLabel = "Comic Series Title",
            formatLabel = "Format",
            formatOptions = listOf(
                "6-Issue Mini-Series",
                "Ongoing Monthly Run (12+ Issues)",
                "Original Graphic Novel (OGN)",
                "4-Issue Limited Series",
                "Maxi-Series (12 Issues)",
                "Crossover Event Run",
                "Custom / Other..."
            ),
            arcLabel = "Master Run Arc & Universe Premise",
            arcPlaceholder = "Describe the multi-issue run arc, central villain/threat, and world stakes.",
            itemsSectionTitle = "ISSUES",
            addItemButtonLabel = "Add Issue",
            itemPrefix = "ISSUE",
            itemTitleLabel = "Issue Title",
            itemStoryALabel = "Main Issue Plot & Climax",
            itemStoryBLabel = "B-Plot & Series Thread"
        )
        else -> SeriesHubDescriptor(
            tabLabel = "🎬 Film Series Hub",
            icon = "🎬",
            headerTitle = "FILM SERIES & FRANCHISE HUB",
            description = "A multi-film cinematic workspace linking sequels and prequels to one unified Master Lore Document. Track franchise continuity, installment arcs, and character transformations across films.",
            seriesTitleLabel = "Film Franchise / Series Title",
            formatLabel = "Format",
            formatOptions = listOf(
                "Feature Film Trilogy",
                "Duology / Two-Part Feature",
                "Cinematic Franchise / Universe",
                "Standalone Feature (90-120m)",
                "Anthology Feature Film",
                "Short Film Series",
                "Custom / Other..."
            ),
            arcLabel = "Cinematic Universe Arc & Continuity",
            arcPlaceholder = "Describe the overarching conflict and mythos connecting each theatrical installment.",
            itemsSectionTitle = "FILMS & INSTALLMENTS",
            addItemButtonLabel = "Add Film",
            itemPrefix = "FILM",
            itemTitleLabel = "Film Title",
            itemStoryALabel = "Main Theatrical Plot & Climax",
            itemStoryBLabel = "Subplot & Franchise Arc Thread"
        )
    }
}

@Composable
fun StoryBibleDialog(
    initialBible: StoryBible,
    activeCharactersInScript: List<String> = emptyList(),
    activeLocationsInScript: List<String> = emptyList(),
    projectFormat: ProjectFormat = ProjectFormat.SCREENPLAY,
    screenplayType: ScreenplayType = ScreenplayType.FEATURE,
    isUniverseProject: Boolean = false,
    tvSeriesProject: com.seshat.writer.tv.TvSeriesProject? = null,
    blendedUniverseProject: com.seshat.writer.universe.BlendedUniverseProject? = null,
    activeAssignment: com.seshat.writer.universe.BlendedAssignment? = null,
    onSelectBlendedAssignment: ((Int) -> Unit)? = null,
    onAddBlendedAssignment: ((String, ProjectFormat, ScreenplayType, BranchRole, String?) -> Unit)? = null,
    onSelectTvEpisode: ((Int) -> Unit)? = null,
    onAddTvEpisode: ((String, String) -> Unit)? = null,
    onUpdateAssignmentCharacters: ((List<String>) -> Unit)? = null,
    onUpdateAllAssignments: ((List<com.seshat.writer.universe.BlendedAssignment>) -> Unit)? = null,
    onUpdateAssignmentNotes: ((String) -> Unit)? = null,
    onUpdateUniverseEras: ((List<com.seshat.writer.universe.UniverseTimelineEra>) -> Unit)? = null,
    onUpdateUniverseTimelineEvents: ((List<com.seshat.writer.universe.UniverseTimelineEvent>) -> Unit)? = null,
    onOpen3DTree: (() -> Unit)? = null,
    firstDraftState: FirstDraftState = FirstDraftState(isFirstDraftMode = false, stage = FirstDraftStage.STUDIO_UNLOCKED),
    onSaveBible: (StoryBible) -> Unit,
    onDismiss: () -> Unit,
    onToggleTheme: () -> Unit = {}
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val configuration = LocalConfiguration.current
    val isCompactScreen = configuration.screenWidthDp < 700
    val isReadOnlyAirlock = !firstDraftState.canEditBible()

    var bible by remember { mutableStateOf(initialBible) }
    var mainTab by remember { mutableIntStateOf(0) }
    var loreSubTab by remember { mutableIntStateOf(0) }
    var copyNotification by remember { mutableStateOf<String?>(null) }

    var docFontFamilyIndex by remember { mutableIntStateOf(0) }
    var docFontSizePt by remember { mutableIntStateOf(14) }
    var docLineHeightMultiplier by remember { mutableFloatStateOf(1.6f) }
    var docSurfaceThemeIndex by remember { mutableIntStateOf(0) }

    val hubDescriptor = remember(projectFormat, screenplayType) {
        getSeriesHubDescriptor(projectFormat, screenplayType)
    }

    fun updateAndPersist(updated: StoryBible) {
        if (isReadOnlyAirlock) {
            Toast.makeText(context, "🔒 Bible Airlock is sealed! Purchase a 15-min Airlock Pass in the XP Shop to edit.", Toast.LENGTH_SHORT).show()
            return
        }
        bible = updated
        onSaveBible(updated)
        StoryBibleRepository.saveBible(context, updated)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        val isDark = LocalSeshatDarkTheme.current
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ambientWorkspaceBrush(isDark))
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Concept C: Floating Glass Island Top Bar with Drop Shadow
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                        .floatingGlassIsland(isDark = isDark, elevation = 14.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Left: Close Button + Title + Continuity Score
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(0.dp))
                                    .background(ObsidianBlack)
                                    .border(BorderStroke(1.dp, ObsidianSurfaceVariant), RoundedCornerShape(0.dp))
                                    .clickable(onClick = onDismiss)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close Story Bible",
                                    tint = ScreenplayTextMuted,
                                    modifier = Modifier.size(16.dp)
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                StudioMonoIcon(type = StudioIconType.BIBLE, tint = ScribeStarNeonRed, size = 15.dp)
                                Text(
                                    text = if (isCompactScreen) "STORY BIBLE" else "STORY BIBLE & LORE CODEX",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontFamily = MainAppFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 0.8.sp,
                                        color = ScreenplayTextDark,
                                        fontSize = 12.5.sp
                                    )
                                )
                                if (!isCompactScreen) {
                                    Box(modifier = Modifier.width(1.dp).height(16.dp).background(ObsidianSurfaceVariant))
                                    val completeness = bible.lore.completenessScore()
                                    Text(
                                        text = "CONTINUITY $completeness% · ${bible.lore.wordCount()} WORDS",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = ScreenplayCourierFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            color = ScreenplayTextMuted,
                                            fontSize = 10.5.sp
                                        )
                                    )
                                }
                            }
                        }

                        // Center/Right: Joined Segmented Navigation Tabs + Copy Markdown + Theme Toggle
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            val tabs = listOf(
                                "📖 Lore Pillars (${if (activeAssignment != null) 5 else 4})",
                                "🎭 Characters (${bible.characters.size})",
                                "🔍 Locations (${bible.locations.size})",
                                "📌 Beats (${bible.beats.size})"
                            )
                            Row(
                                modifier = Modifier
                                    .horizontalScroll(rememberScrollState())
                                    .clip(RoundedCornerShape(0.dp))
                                    .background(ObsidianBlack)
                                    .border(BorderStroke(1.dp, ObsidianSurfaceVariant), RoundedCornerShape(0.dp)),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                tabs.forEachIndexed { index, title ->
                                    val isSelected = mainTab == index
                                    val (tabIcon, cleanTabTitle) = remember(title) { parseStudioButtonLabel(title) }
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier
                                            .background(if (isSelected) ScribeStarNeonRed.copy(alpha = 0.14f) else Color.Transparent)
                                            .clickable { mainTab = index }
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        ) {
                                            if (tabIcon != StudioIconType.NONE) {
                                                StudioMonoIcon(
                                                    type = tabIcon,
                                                    tint = if (isSelected) ScribeStarNeonRed else ScreenplayTextMuted,
                                                    size = 13.dp
                                                )
                                            }
                                            Text(
                                                text = cleanTabTitle,
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontFamily = MainAppFontFamily,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                                    color = if (isSelected) ScreenplayTextDark else ScreenplayTextMuted,
                                                    fontSize = 11.5.sp
                                                ),
                                                maxLines = 1
                                            )
                                        }
                                        Box(
                                            modifier = Modifier
                                                .width(42.dp)
                                                .height(2.dp)
                                                .background(if (isSelected) ScribeStarNeonRed else Color.Transparent)
                                        )
                                    }
                                    if (index < tabs.lastIndex) {
                                        Box(modifier = Modifier.width(1.dp).height(26.dp).background(ObsidianSurfaceVariant))
                                    }
                                }
                            }

                            GlassActionButton(
                                text = copyNotification ?: (if (isCompactScreen) "📋 Copy" else "📋 Export Markdown"),
                                onClick = {
                                    val md = StoryBibleRepository.exportBibleToMarkdown(bible)
                                    clipboardManager.setText(AnnotatedString(md))
                                    copyNotification = "Copied!"
                                }
                            )

                            FloatingThemeTogglePill(
                                isDark = isDark,
                                onToggleTheme = onToggleTheme,
                                isCompact = isCompactScreen
                            )

                            val isUniverse = isUniverseProject || blendedUniverseProject != null
                            if (onOpen3DTree != null && isUniverse) {
                                Surface(
                                    color = if (isDark) Color(0xFF1E1B4B) else Color(0xFFEEF2FF),
                                    border = BorderStroke(1.dp, if (isDark) Color(0xFF818CF8) else Color(0xFF6366F1)),
                                    shape = RoundedCornerShape(0.dp),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(0.dp))
                                        .clickable(onClick = onOpen3DTree)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    ) {
                                        Text("🪐", fontSize = 12.sp)
                                        Text(
                                            text = if (isCompactScreen) "3D Tree" else "🪐 3D Universe Tree",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = MainAppFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isDark) Color(0xFFA5B4FC) else Color(0xFF4338CA),
                                                fontSize = 11.5.sp
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                    HorizontalDivider(thickness = 1.dp, color = ObsidianSurfaceVariant)
                }

                // Airlock Status Banner when in First Draft Mode
                if (firstDraftState.isArcadeLocked) {
                    Surface(
                        color = if (isReadOnlyAirlock) Color(0xFF280811) else Color(0xFF0A2418),
                        border = BorderStroke(1.dp, if (isReadOnlyAirlock) ScribeStarNeonRed else Color(0xFF10B981)),
                        shape = RoundedCornerShape(0.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = if (isReadOnlyAirlock) {
                                "🔒 BIBLE AIRLOCK SEALED (READ-ONLY) • Purchase 15-min Airlock Pass (2,500 XP) in XP Shop to unlock edits"
                            } else {
                                "🔓 BIBLE STAGE ACTIVE • Max ${firstDraftState.maxCharacterDossierSlots()} Character Dossiers (${firstDraftState.maxWordsPerCharacterDossier()}w each) • Max ${firstDraftState.maxWordsPerLorePillar()}w per Lore Pillar"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isReadOnlyAirlock) Color(0xFFFFB4AB) else Color(0xFF6EE7B7),
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                // Tab Content - Fills the entire screen
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    when (mainTab) {
                        0 -> LorePillarsSection(
                            lore = bible.lore,
                            subTab = loreSubTab,
                            onSubTabChange = { loreSubTab = it },
                            onUpdateLore = { updatedLore ->
                                updateAndPersist(bible.copy(lore = updatedLore))
                            },
                            firstDraftState = firstDraftState,
                            isCompactScreen = isCompactScreen,
                            blendedUniverseProject = blendedUniverseProject,
                            activeAssignment = activeAssignment,
                            characters = bible.characters,
                            onUpdateAssignmentNotes = onUpdateAssignmentNotes,
                            onUpdateUniverseEras = onUpdateUniverseEras,
                            onUpdateUniverseTimelineEvents = onUpdateUniverseTimelineEvents,
                            onOpen3DTree = onOpen3DTree,
                            onAddBlendedAssignment = onAddBlendedAssignment,
                            fontIndex = docFontFamilyIndex,
                            onFontIndexChange = { docFontFamilyIndex = it },
                            fontSizePt = docFontSizePt,
                            onFontSizeChange = { docFontSizePt = it },
                            lineHeightMultiplier = docLineHeightMultiplier,
                            onLineHeightMultiplierChange = { docLineHeightMultiplier = it },
                            surfaceThemeIndex = docSurfaceThemeIndex,
                            onSurfaceThemeIndexChange = { docSurfaceThemeIndex = it }
                        )
                        1 -> CharacterDossiersSection(
                            characters = bible.characters,
                            activeCharactersInScript = activeCharactersInScript,
                            onUpdateCharacters = { updatedList ->
                                updateAndPersist(bible.copy(characters = updatedList))
                            },
                            firstDraftState = firstDraftState,
                            isCompactScreen = isCompactScreen,
                            blendedUniverseProject = blendedUniverseProject,
                            activeAssignment = activeAssignment,
                            onUpdateActiveStarringNames = onUpdateAssignmentCharacters,
                            onUpdateAllAssignments = onUpdateAllAssignments
                        )
                        2 -> LocationCodexSection(
                            locations = bible.locations,
                            activeLocationsInScript = activeLocationsInScript,
                            onUpdateLocations = { updatedList ->
                                updateAndPersist(bible.copy(locations = updatedList))
                            },
                            isCompactScreen = isCompactScreen
                        )
                        3 -> BeatsOutlineSection(
                            beats = bible.beats,
                            onUpdateBeats = { updatedList ->
                                updateAndPersist(bible.copy(beats = updatedList))
                            },
                            isCompactScreen = isCompactScreen
                        )
                        4 -> SeriesHubSection(
                            descriptor = hubDescriptor,
                            tvConfig = bible.tvConfig,
                            onUpdateTvConfig = { updatedTv ->
                                updateAndPersist(bible.copy(tvConfig = updatedTv))
                            },
                            characterCount = bible.characters.size,
                            locationCount = bible.locations.size,
                            beatCount = bible.beats.size,
                            tvSeriesProject = tvSeriesProject,
                            blendedUniverseProject = blendedUniverseProject,
                            onSelectBlendedAssignment = onSelectBlendedAssignment,
                            onAddBlendedAssignment = onAddBlendedAssignment?.let { fn ->
                                { title, fmt, sType -> fn(title, fmt, sType, BranchRole.MAIN_SPINE, null) }
                            },
                            onSelectTvEpisode = onSelectTvEpisode,
                            onAddTvEpisode = onAddTvEpisode,
                            firstDraftState = firstDraftState,
                            isCompactScreen = isCompactScreen
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// REUSABLE GLASS UI COMPONENTS
// ==========================================
@Composable
private fun GlassCardItem(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val isDark = LocalSeshatDarkTheme.current
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    Box(
        modifier = modifier
            .hoverable(interactionSource = interactionSource)
            .shadow(
                elevation = if (isHovered) 16.dp else 10.dp,
                shape = RoundedCornerShape(0.dp),
                ambientColor = Color.Black.copy(alpha = if (isDark) 0.65f else 0.18f),
                spotColor = if (isDark) (if (isHovered) ScribeStarNeonRed else Color.Black.copy(alpha = 0.78f)) else Color(0x330F172A)
            )
            .neonBloom(
                color = if (isHovered) ScribeStarNeonRed else (if (isDark) Color.White else Color(0xFF64748B)),
                cornerRadius = 0.dp,
                glowRadius = if (isHovered) 10.dp else 6.dp,
                strokeWidth = if (isHovered) 1.5.dp else 1.dp,
                outerAlpha = if (isHovered) (if (isDark) 0.25f else 0.15f) else 0.08f,
                midAlpha = if (isHovered) (if (isDark) 0.45f else 0.30f) else 0.15f,
                coreAlpha = if (isHovered) 0.90f else 0.40f
            )
            .clip(RoundedCornerShape(0.dp))
            .background(smokedGlassBrush())
            .border(
                prismaticGlassBorder(
                    width = if (isHovered) 1.5.dp else 1.dp,
                    isLit = isHovered,
                    isDark = isDark
                ),
                RoundedCornerShape(0.dp)
            )
    ) {
        content()
    }
}

@Composable
private fun GlassActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: @Composable (() -> Unit)? = null,
    isPrimary: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    val isDark = LocalSeshatDarkTheme.current
    val isLit = isPrimary || isHovered || isPressed
    val (autoIcon, cleanLabel) = remember(text) { parseStudioButtonLabel(text) }

    val contentColor = when {
        isPrimary -> Color.White
        isHovered || isPressed -> if (isDark) Color(0xFFF8FAFC) else Color(0xFF0F172A)
        else -> if (isDark) Color(0xFFCBD5E1) else Color(0xFF334155)
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .defaultMinSize(minHeight = 32.dp)
            .hoverable(interactionSource = interactionSource)
            .shadow(
                elevation = if (isLit) 8.dp else 4.dp,
                shape = RoundedCornerShape(0.dp),
                ambientColor = Color.Black.copy(alpha = if (isDark) 0.65f else 0.18f),
                spotColor = Color.Black.copy(alpha = if (isDark) 0.75f else 0.25f)
            )
            .neonBloom(
                color = if (isLit) ScribeStarNeonRed else (if (isDark) Color.White else Color(0xFF64748B)),
                cornerRadius = 0.dp,
                glowRadius = if (isLit) 8.dp else 4.dp,
                strokeWidth = 1.dp,
                outerAlpha = if (isLit) 0.22f else 0.08f,
                midAlpha = if (isLit) 0.42f else 0.16f,
                coreAlpha = if (isLit) 0.85f else 0.35f
            )
            .clip(RoundedCornerShape(0.dp))
            .background(opticalPillBrush(isLit = isLit, isPrimary = isPrimary, isDark = isDark))
            .border(
                prismaticGlassBorder(
                    width = 1.dp,
                    isLit = isLit,
                    isDark = isDark
                ),
                RoundedCornerShape(0.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (icon != null) {
                icon()
            } else if (autoIcon != StudioIconType.NONE) {
                StudioMonoIcon(
                    type = autoIcon,
                    tint = contentColor,
                    size = 13.5.dp
                )
            }
            Text(
                text = cleanLabel,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = MainAppFontFamily,
                    color = contentColor,
                    fontWeight = if (isPrimary) FontWeight.Bold else FontWeight.SemiBold,
                    fontSize = 11.5.sp
                ),
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

// ==========================================
// LORE TYPOGRAPHY & TYPE CONTROLS
// ==========================================
@Composable
private fun LoreTypographyControlsBar(
    fontIndex: Int,
    onFontIndexChange: (Int) -> Unit,
    fontSizePt: Int,
    onFontSizeChange: (Int) -> Unit,
    lineHeightMultiplier: Float,
    onLineHeightMultiplierChange: (Float) -> Unit,
    surfaceThemeIndex: Int,
    onSurfaceThemeIndexChange: (Int) -> Unit,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (isDark) ObsidianSurface else Color(0xFFF1F5F9),
        shape = RoundedCornerShape(0.dp),
        border = BorderStroke(1.dp, if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Font Family Selector
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "FONT:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = MainAppFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B),
                        fontSize = 10.sp
                    )
                )
                val fontLabels = listOf("Typewriter", "Sans", "Serif", "Mono")
                fontLabels.forEachIndexed { idx, label ->
                    val isSelected = fontIndex == idx
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(0.dp))
                            .background(
                                if (isSelected) (if (isDark) ElectrumGold.copy(alpha = 0.25f) else Color(0xFFE2E8F0))
                                else Color.Transparent
                            )
                            .border(
                                BorderStroke(
                                    1.dp,
                                    if (isSelected) (if (isDark) ElectrumGold else Color(0xFF475569))
                                    else Color.Transparent
                                ),
                                RoundedCornerShape(0.dp)
                            )
                            .clickable { onFontIndexChange(idx) }
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = when (idx) {
                                    0 -> ScreenplayCourierFontFamily
                                    1 -> MainAppFontFamily
                                    2 -> androidx.compose.ui.text.font.FontFamily.Serif
                                    else -> androidx.compose.ui.text.font.FontFamily.Monospace
                                },
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) (if (isDark) ElectrumGold else Color(0xFF0F172A))
                                        else (if (isDark) ScreenplayTextMuted else Color(0xFF475569)),
                                fontSize = 10.5.sp
                            )
                        )
                    }
                }
            }

            Box(modifier = Modifier.width(1.dp).height(16.dp).background(if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)))

            // Font Size Stepper
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "SIZE:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = MainAppFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B),
                        fontSize = 10.sp
                    )
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(22.dp)
                        .clip(RoundedCornerShape(0.dp))
                        .background(if (isDark) ObsidianBlack else Color.White)
                        .border(BorderStroke(1.dp, if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)), RoundedCornerShape(0.dp))
                        .clickable { onFontSizeChange((fontSizePt - 1).coerceAtLeast(11)) }
                ) {
                    Text("A-", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if (isDark) Color.White else Color(0xFF0F172A))
                }
                Text(
                    text = "${fontSizePt}pt",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = ScreenplayCourierFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) LightGold else Color(0xFF0F172A),
                        fontSize = 11.sp
                    ),
                    modifier = Modifier.padding(horizontal = 2.dp)
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(22.dp)
                        .clip(RoundedCornerShape(0.dp))
                        .background(if (isDark) ObsidianBlack else Color.White)
                        .border(BorderStroke(1.dp, if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)), RoundedCornerShape(0.dp))
                        .clickable { onFontSizeChange((fontSizePt + 1).coerceAtMost(24)) }
                ) {
                    Text("A+", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if (isDark) Color.White else Color(0xFF0F172A))
                }
            }

            Box(modifier = Modifier.width(1.dp).height(16.dp).background(if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)))

            // Line Spacing
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "LINE:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = MainAppFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B),
                        fontSize = 10.sp
                    )
                )
                val spacingOptions = listOf(1.3f to "1.3x", 1.6f to "1.6x", 2.0f to "2.0x")
                spacingOptions.forEach { (mul, label) ->
                    val isSelected = lineHeightMultiplier == mul
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(0.dp))
                            .background(
                                if (isSelected) (if (isDark) ScribeStarNeonRed.copy(alpha = 0.25f) else Color(0xFFE2E8F0))
                                else Color.Transparent
                            )
                            .border(
                                BorderStroke(
                                    1.dp,
                                    if (isSelected) (if (isDark) ScribeStarNeonRed else Color(0xFF475569))
                                    else Color.Transparent
                                ),
                                RoundedCornerShape(0.dp)
                            )
                            .clickable { onLineHeightMultiplierChange(mul) }
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) (if (isDark) ScribeStarNeonRed else Color(0xFF0F172A))
                                        else (if (isDark) ScreenplayTextMuted else Color(0xFF475569)),
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }

            Box(modifier = Modifier.width(1.dp).height(16.dp).background(if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)))

            // Reading Surface Themes (Paper, Parchment, Obsidian, Midnight)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "THEME:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = MainAppFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B),
                        fontSize = 10.sp
                    )
                )
                val surfaces = listOf(
                    "📄 Paper",
                    "📜 Parchment",
                    "🌑 Obsidian",
                    "🌌 Midnight"
                )
                surfaces.forEachIndexed { idx, label ->
                    val isSelected = surfaceThemeIndex == idx
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(0.dp))
                            .background(
                                if (isSelected) (if (isDark) Color(0xFF334155) else Color(0xFFCBD5E1))
                                else Color.Transparent
                            )
                            .border(
                                BorderStroke(
                                    1.dp,
                                    if (isSelected) (if (isDark) Color.White else Color(0xFF1E293B))
                                    else (if (isDark) ObsidianSurfaceVariant else Color(0xFFE2E8F0))
                                ),
                                RoundedCornerShape(0.dp)
                            )
                            .clickable { onSurfaceThemeIndexChange(idx) }
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) (if (isDark) Color.White else Color(0xFF0F172A))
                                        else (if (isDark) ScreenplayTextMuted else Color(0xFF64748B)),
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// TIMELINE ERAS & CHRONOLOGY EVENTS MANAGER
// ==========================================
private fun parseTextIntoTimelineEvents(
    rawText: String,
    availableEras: List<UniverseTimelineEra>,
    availableProjects: List<BlendedAssignment>,
    availableCharacters: List<CharacterDossier>
): List<UniverseTimelineEvent> {
    val results = mutableListOf<UniverseTimelineEvent>()
    val lines = rawText.lines().map { it.trim() }.filter { it.isNotBlank() }
    val defaultEra = availableEras.firstOrNull()?.name ?: "Era 1"

    for (line in lines) {
        val clean = line.removePrefix("-").removePrefix("•").removePrefix("*").trim()
        if (clean.isBlank()) continue
        val match = Regex("""^(?:\[?(\d{1,4}(?:\s*(?:BC|BCE|AD|CE))?|Year\s*\d+|Phase\s*\d+|Day\s*\d+|[A-Za-z]+\s*\d{4})\]?)\s*[:–-]\s*(.*)$""", RegexOption.IGNORE_CASE).find(clean)
        val (datePart, rest) = if (match != null) {
            match.groupValues[1].trim() to match.groupValues[2].trim()
        } else {
            "" to clean
        }

        val matchedChars = availableCharacters.filter { c ->
            c.name.isNotBlank() && rest.contains(c.name, ignoreCase = true)
        }.map { it.name }

        val matchedProj = availableProjects.find { p ->
            p.title.isNotBlank() && rest.contains(p.title, ignoreCase = true)
        }?.title ?: ""

        val title = if (rest.contains(":")) {
            rest.substringBefore(":").trim()
        } else if (rest.contains(".")) {
            rest.substringBefore(".").trim()
        } else {
            rest.take(50).trim()
        }

        results.add(
            UniverseTimelineEvent(
                title = title.ifBlank { "Timeline Event" },
                dateOrYear = datePart.ifBlank { "Canon Timeline" },
                eraTag = defaultEra,
                description = rest,
                characterNames = matchedChars,
                projectTitle = matchedProj
            )
        )
    }
    return results
}

@Composable
private fun ChronologyTimelineEventsManager(
    eras: List<UniverseTimelineEra>,
    events: List<UniverseTimelineEvent>,
    assignments: List<BlendedAssignment>,
    characters: List<CharacterDossier>,
    chronologyNotes: String,
    onUpdateEras: ((List<UniverseTimelineEra>) -> Unit)?,
    onUpdateEvents: ((List<UniverseTimelineEvent>) -> Unit)?,
    onUpdateChronologyNotes: ((String) -> Unit)?,
    onOpen3DTree: (() -> Unit)?,
    onAddBlendedAssignment: ((String, ProjectFormat, ScreenplayType, BranchRole, String?) -> Unit)? = null,
    isDark: Boolean
) {
    val goldAccent = if (isDark) ElectrumGold else Color(0xFFB45309)
    val cardBg = if (isDark) ObsidianSurface else Color(0xFFF8FAFC)
    val borderColor = if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)
    val primaryText = if (isDark) Color(0xFFF8FAFC) else Color(0xFF0F172A)
    val secondaryText = if (isDark) Color(0xFFCBD5E1) else Color(0xFF334155)
    val mutedText = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)

    var isAddingEvent by remember { mutableStateOf(false) }
    var editingEventId by remember { mutableStateOf<String?>(null) }
    var draftEventTitle by remember { mutableStateOf("") }
    var draftEventDate by remember { mutableStateOf("") }
    var draftEventEra by remember(eras) { mutableStateOf(eras.firstOrNull()?.name ?: "Era 1") }
    var draftEventProject by remember(assignments) { mutableStateOf(assignments.firstOrNull()?.title ?: "Universe Lore / Background") }
    var draftEventDescription by remember { mutableStateOf("") }
    var draftEventCharacters by remember { mutableStateOf<List<String>>(emptyList()) }

    var isAddingEra by remember { mutableStateOf(false) }
    var newEraName by remember { mutableStateOf("") }
    var newEraTimeSpan by remember { mutableStateOf("") }

    var showAddProjectDialog by remember { mutableStateOf(false) }
    var pendingEventDraftProjectSelection by remember { mutableStateOf(false) }

    var selectedEraFilter by remember { mutableStateOf("ALL") }
    var selectedProjectFilter by remember { mutableStateOf("ALL") }
    var selectedCharFilter by remember { mutableStateOf("ALL") }

    var showAiParserDialog by remember { mutableStateOf(false) }
    var aiParserInputText by remember(chronologyNotes) { mutableStateOf(chronologyNotes) }
    var isFreeformNotesOpen by remember { mutableStateOf(false) }

    val filteredEvents = remember(events, selectedEraFilter, selectedProjectFilter, selectedCharFilter) {
        events.filter { ev ->
            (selectedEraFilter == "ALL" || ev.eraTag == selectedEraFilter) &&
            (selectedProjectFilter == "ALL" || ev.projectTitle == selectedProjectFilter) &&
            (selectedCharFilter == "ALL" || ev.characterNames.contains(selectedCharFilter))
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // 1. Centerpiece Control Bar
        Surface(
            color = cardBg,
            shape = RoundedCornerShape(0.dp),
            border = BorderStroke(1.dp, borderColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("⏳", fontSize = 16.sp)
                            Text(
                                text = "CHRONOLOGY & TIMELINE EVENTS",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = MainAppFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    color = goldAccent,
                                    fontSize = 13.5.sp
                                )
                            )
                            Surface(
                                color = goldAccent.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(0.dp),
                                border = BorderStroke(1.dp, goldAccent)
                            ) {
                                Text(
                                    text = "${eras.size} ERAS • ${events.size} CANON EVENTS",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = ScreenplayCourierFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = goldAccent,
                                        fontSize = 10.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = if (onOpen3DTree != null) {
                                "Historical timeline events populate the trunk of your 3D Universe Tree by date, era, cast, and project."
                            } else {
                                "Historical timeline events organize your story canon by date, era, cast, and milestones."
                            },
                            style = MaterialTheme.typography.bodySmall.copy(color = mutedText, fontSize = 11.5.sp)
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (onOpen3DTree != null) {
                            Surface(
                                color = if (isDark) Color(0xFF1E1B4B) else Color(0xFFEEF2FF),
                                border = BorderStroke(1.dp, if (isDark) Color(0xFF818CF8) else Color(0xFF6366F1)),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(0.dp))
                                    .clickable(onClick = onOpen3DTree)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text("🪐", fontSize = 12.sp)
                                    Text(
                                        text = "3D Tree",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = MainAppFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFFA5B4FC) else Color(0xFF4338CA),
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                            }
                        }

                        Surface(
                            color = if (isDark) Color(0xFF311042) else Color(0xFFFDF4FF),
                            border = BorderStroke(1.dp, if (isDark) Color(0xFFA855F7) else Color(0xFF9333EA)),
                            shape = RoundedCornerShape(0.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(0.dp))
                                .clickable {
                                    aiParserInputText = chronologyNotes
                                    showAiParserDialog = true
                                }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text("🤖", fontSize = 12.sp)
                                Text(
                                    text = "AI Parse Events",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = MainAppFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDark) Color(0xFFD8B4FE) else Color(0xFF7E22CE),
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        if (onUpdateEras != null) {
                            Surface(
                                color = cardBg,
                                border = BorderStroke(1.dp, borderColor),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(0.dp))
                                    .clickable { isAddingEra = !isAddingEra }
                            ) {
                                Text(
                                    text = if (isAddingEra) "✕ Close Eras" else "+ Era",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = MainAppFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = secondaryText,
                                        fontSize = 11.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }

                        if (onAddBlendedAssignment != null) {
                            Surface(
                                color = if (isDark) Color(0xFF064E3B) else Color(0xFFECFDF5),
                                border = BorderStroke(1.dp, if (isDark) Color(0xFF10B981) else Color(0xFF059669)),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(0.dp))
                                    .clickable {
                                        pendingEventDraftProjectSelection = false
                                        showAddProjectDialog = true
                                    }
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text("🎬", fontSize = 12.sp)
                                    Text(
                                        text = "+ Add Project",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = MainAppFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isDark) Color(0xFF6EE7B7) else Color(0xFF047857),
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                            }
                        }

                        if (onUpdateEvents != null) {
                            Surface(
                                color = if (isAddingEvent && editingEventId == null) ObsidianSurfaceVariant else ElectrumGold,
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(0.dp))
                                    .clickable {
                                        if (isAddingEvent && editingEventId == null) {
                                            isAddingEvent = false
                                        } else {
                                            isAddingEvent = true
                                            editingEventId = null
                                            draftEventTitle = ""
                                            draftEventDate = ""
                                            draftEventEra = eras.firstOrNull()?.name ?: "Era 1"
                                            draftEventProject = assignments.firstOrNull()?.title ?: "Universe Lore / Background"
                                            draftEventDescription = ""
                                            draftEventCharacters = emptyList()
                                        }
                                    }
                            ) {
                                Text(
                                    text = if (isAddingEvent && editingEventId == null) "✕ Cancel" else "+ New Event",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = MainAppFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isAddingEvent && editingEventId == null) Color.White else Color.Black,
                                        fontSize = 11.5.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                // Inline Eras Management Tray (when isAddingEra is true)
                if (isAddingEra && onUpdateEras != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isDark) ObsidianBlack else Color(0xFFF1F5F9))
                            .border(1.dp, goldAccent.copy(alpha = 0.4f), RoundedCornerShape(0.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "TIMELINE ERAS & CANON PHASES (${eras.size}):",
                            style = MaterialTheme.typography.labelSmall.copy(color = goldAccent, fontWeight = FontWeight.Bold, fontSize = 10.5.sp)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OutlinedTextField(
                                value = newEraName,
                                onValueChange = { newEraName = it },
                                placeholder = { Text("e.g. Era ${eras.size + 1}: Golden Age", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                            )
                            OutlinedTextField(
                                value = newEraTimeSpan,
                                onValueChange = { newEraTimeSpan = it },
                                placeholder = { Text("Timeframe (e.g. Year 1 - 50)", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(0.7f),
                                textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                            )
                            Button(
                                onClick = {
                                    val rName = newEraName.trim().ifBlank { "Era ${eras.size + 1}" }
                                    val rSpan = newEraTimeSpan.trim().ifBlank { "Epoch ${eras.size + 1}" }
                                    onUpdateEras(eras + UniverseTimelineEra(name = rName, timeSpan = rSpan))
                                    newEraName = ""
                                    newEraTimeSpan = ""
                                },
                                shape = RoundedCornerShape(0.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = goldAccent)
                            ) {
                                Text("Add", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                        }

                        // Horizontal list of eras with quick delete
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            eras.forEachIndexed { idx, era ->
                                Surface(
                                    color = if (isDark) ObsidianSurface else Color.White,
                                    border = BorderStroke(1.dp, borderColor),
                                    shape = RoundedCornerShape(0.dp),
                                    modifier = Modifier.padding(vertical = 2.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text("⏳ ${era.name}", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = primaryText)
                                        if (era.timeSpan.isNotBlank()) {
                                            Text("(${era.timeSpan})", fontSize = 10.sp, color = mutedText)
                                        }
                                        if (eras.size > 1) {
                                            Text(
                                                text = "✕",
                                                color = Color(0xFFEF4444),
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 10.5.sp,
                                                modifier = Modifier.clickable {
                                                    onUpdateEras(eras.filterIndexed { i, _ -> i != idx })
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 2. New / Edit Event Form (When isAddingEvent is true)
        if (isAddingEvent && onUpdateEvents != null) {
            Surface(
                color = if (isDark) ObsidianBlack else Color.White,
                shape = RoundedCornerShape(0.dp),
                border = BorderStroke(1.5.dp, goldAccent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (editingEventId != null) "✎ EDIT TIMELINE EVENT" else "⚡ NEW CHRONOLOGICAL EVENT",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontFamily = MainAppFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = goldAccent,
                            fontSize = 12.5.sp
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = draftEventTitle,
                            onValueChange = { draftEventTitle = it },
                            label = { Text("Event Title *", fontSize = 11.sp) },
                            placeholder = { Text("e.g. Battle of New York", fontSize = 11.sp) },
                            singleLine = true,
                            modifier = Modifier.weight(1.2f),
                            textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        )
                        OutlinedTextField(
                            value = draftEventDate,
                            onValueChange = { draftEventDate = it },
                            label = { Text("Date / Timeframe *", fontSize = 11.sp) },
                            placeholder = { Text("e.g. May 2012 or Year 3042", fontSize = 11.sp) },
                            singleLine = true,
                            modifier = Modifier.weight(0.8f),
                            textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
                        )
                    }

                    // Era Selector
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("HISTORICAL ERA:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            eras.forEach { era ->
                                val isSel = draftEventEra == era.name
                                Surface(
                                    color = if (isSel) goldAccent.copy(alpha = 0.22f) else (if (isDark) ObsidianSurface else Color(0xFFF1F5F9)),
                                    border = BorderStroke(1.dp, if (isSel) goldAccent else borderColor),
                                    shape = RoundedCornerShape(0.dp),
                                    modifier = Modifier.clickable { draftEventEra = era.name }
                                ) {
                                    Text(
                                        text = "⏳ ${era.name}",
                                        fontSize = 10.5.sp,
                                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSel) goldAccent else primaryText,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Project Selector (Which project the event happens in)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("PROJECT WHERE EVENT OCCURS:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val projectOptions = listOf("Universe Lore / Background") + assignments.map { it.title }
                            projectOptions.forEach { pTitle ->
                                val isSel = draftEventProject == pTitle
                                Surface(
                                    color = if (isSel) Color(0xFF38BDF8).copy(alpha = 0.22f) else (if (isDark) ObsidianSurface else Color(0xFFF1F5F9)),
                                    border = BorderStroke(1.dp, if (isSel) Color(0xFF38BDF8) else borderColor),
                                    shape = RoundedCornerShape(0.dp),
                                    modifier = Modifier.clickable { draftEventProject = pTitle }
                                ) {
                                    Text(
                                        text = if (pTitle == "Universe Lore / Background") "🪐 Universe Lore" else "🎬 $pTitle",
                                        fontSize = 10.5.sp,
                                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSel) Color(0xFF38BDF8) else primaryText,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            if (onAddBlendedAssignment != null) {
                                Surface(
                                    color = if (isDark) Color(0xFF064E3B).copy(alpha = 0.5f) else Color(0xFFECFDF5),
                                    border = BorderStroke(1.dp, if (isDark) Color(0xFF10B981) else Color(0xFF059669)),
                                    shape = RoundedCornerShape(0.dp),
                                    modifier = Modifier.clickable {
                                        pendingEventDraftProjectSelection = true
                                        showAddProjectDialog = true
                                    }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text("+", fontSize = 10.sp, color = if (isDark) Color(0xFF6EE7B7) else Color(0xFF047857))
                                        Text(
                                            text = "New Project...",
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (isDark) Color(0xFF6EE7B7) else Color(0xFF047857)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Characters Involved (Cross-tracked with Character Creator)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("CHARACTERS INVOLVED (CLICK TO TOGGLE):", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                            Text("${draftEventCharacters.size} selected", fontSize = 10.sp, color = goldAccent)
                        }
                        if (characters.isEmpty()) {
                            Text("No characters created yet in the Character Creator.", fontSize = 11.sp, color = mutedText)
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                characters.filter { it.name.isNotBlank() }.forEach { c ->
                                    val isStar = draftEventCharacters.contains(c.name)
                                    Surface(
                                        color = if (isStar) goldAccent.copy(alpha = 0.25f) else (if (isDark) ObsidianSurface else Color(0xFFF1F5F9)),
                                        border = BorderStroke(1.dp, if (isStar) goldAccent else borderColor),
                                        shape = RoundedCornerShape(0.dp),
                                        modifier = Modifier.clickable {
                                            draftEventCharacters = if (isStar) {
                                                draftEventCharacters.filter { it != c.name }
                                            } else {
                                                draftEventCharacters + c.name
                                            }
                                        }
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Text(if (isStar) "✓" else "+", fontSize = 10.sp, color = if (isStar) goldAccent else mutedText)
                                            Text(
                                                text = "👤 ${c.name}",
                                                fontSize = 10.5.sp,
                                                fontWeight = if (isStar) FontWeight.Bold else FontWeight.Medium,
                                                color = if (isStar) goldAccent else primaryText
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Description / What happens
                    OutlinedTextField(
                        value = draftEventDescription,
                        onValueChange = { draftEventDescription = it },
                        label = { Text("What Happens / Event Description", fontSize = 11.sp) },
                        placeholder = { Text("Describe the dramatic turning point, battle, discovery, treaty, or incident...", fontSize = 11.sp) },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
                    )

                    // Action Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                isAddingEvent = false
                                editingEventId = null
                            },
                            shape = RoundedCornerShape(0.dp),
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Text("Cancel", color = secondaryText, fontSize = 11.5.sp)
                        }
                        Button(
                            onClick = {
                                val title = draftEventTitle.trim().ifBlank { "Untitled Event" }
                                val date = draftEventDate.trim().ifBlank { "Canon Timeline" }
                                val eventToSave = UniverseTimelineEvent(
                                    id = editingEventId ?: UUID.randomUUID().toString(),
                                    title = title,
                                    dateOrYear = date,
                                    eraTag = draftEventEra,
                                    description = draftEventDescription.trim(),
                                    characterNames = draftEventCharacters,
                                    projectTitle = draftEventProject
                                )
                                val updated = if (editingEventId != null) {
                                    events.map { if (it.id == editingEventId) eventToSave else it }
                                } else {
                                    events + eventToSave
                                }
                                onUpdateEvents(updated)
                                isAddingEvent = false
                                editingEventId = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = goldAccent),
                            shape = RoundedCornerShape(0.dp)
                        ) {
                            Text("Save Event", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.5.sp)
                        }
                    }
                }
            }
        }

        // 3. Filter Navigation Strip
        Surface(
            color = cardBg,
            shape = RoundedCornerShape(0.dp),
            border = BorderStroke(1.dp, borderColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Filter by Era
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("ERA:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                    val eraFilters = listOf("ALL") + eras.map { it.name }
                    eraFilters.forEach { eName ->
                        val isSel = selectedEraFilter == eName
                        Surface(
                            color = if (isSel) goldAccent.copy(alpha = 0.2f) else Color.Transparent,
                            border = BorderStroke(1.dp, if (isSel) goldAccent else borderColor),
                            shape = RoundedCornerShape(0.dp),
                            modifier = Modifier.clickable { selectedEraFilter = eName }
                        ) {
                            Text(
                                text = if (eName == "ALL") "ALL ERAS (${events.size})" else eName,
                                fontSize = 10.sp,
                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSel) goldAccent else secondaryText,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                // Filter by Project
                if (assignments.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("PROJECT:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                        val projFilters = listOf("ALL") + assignments.map { it.title }
                        projFilters.forEach { pName ->
                            val isSel = selectedProjectFilter == pName
                            Surface(
                                color = if (isSel) Color(0xFF38BDF8).copy(alpha = 0.2f) else Color.Transparent,
                                border = BorderStroke(1.dp, if (isSel) Color(0xFF38BDF8) else borderColor),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier.clickable { selectedProjectFilter = pName }
                            ) {
                                Text(
                                    text = if (pName == "ALL") "ALL PROJECTS" else pName,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSel) Color(0xFF38BDF8) else secondaryText,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                // Filter by Character
                if (characters.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("CAST:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                        val charFilters = listOf("ALL") + characters.map { it.name }.filter { it.isNotBlank() }
                        charFilters.forEach { cName ->
                            val isSel = selectedCharFilter == cName
                            Surface(
                                color = if (isSel) Color(0xFFA855F7).copy(alpha = 0.2f) else Color.Transparent,
                                border = BorderStroke(1.dp, if (isSel) Color(0xFFA855F7) else borderColor),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier.clickable { selectedCharFilter = cName }
                            ) {
                                Text(
                                    text = if (cName == "ALL") "ALL CHARACTERS" else cName,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSel) Color(0xFFA855F7) else secondaryText,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 4. Timeline Events Rail & Cards
        if (filteredEvents.isEmpty()) {
            Surface(
                color = cardBg,
                shape = RoundedCornerShape(0.dp),
                border = BorderStroke(1.dp, borderColor),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("⚡", fontSize = 28.sp)
                    Text(
                        text = if (events.isEmpty()) "NO TIMELINE EVENTS RECORDED YET" else "NO EVENTS MATCH THIS FILTER",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = primaryText)
                    )
                    Text(
                        text = "Click '+ New Event' or '🤖 AI Parse Events' to populate chronological events along your universe trunk.",
                        style = MaterialTheme.typography.bodySmall.copy(color = mutedText),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                filteredEvents.forEachIndexed { idx, ev ->
                    Surface(
                        color = cardBg,
                        shape = RoundedCornerShape(0.dp),
                        border = BorderStroke(1.dp, borderColor),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    // Date Badge
                                    Surface(
                                        color = Color(0xFFFBBF24).copy(alpha = 0.2f),
                                        shape = RoundedCornerShape(0.dp),
                                        border = BorderStroke(1.dp, Color(0xFFFBBF24))
                                    ) {
                                        Text(
                                            text = "📅 ${ev.dateOrYear}",
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFFFBBF24),
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }

                                    // Era Badge
                                    if (ev.eraTag.isNotBlank()) {
                                        Surface(
                                            color = Color(0xFF38BDF8).copy(alpha = 0.15f),
                                            shape = RoundedCornerShape(0.dp),
                                            border = BorderStroke(1.dp, Color(0xFF38BDF8))
                                        ) {
                                            Text(
                                                text = "⏳ ${ev.eraTag}",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF38BDF8),
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }

                                    // Project Badge
                                    if (ev.projectTitle.isNotBlank()) {
                                        Surface(
                                            color = Color(0xFFA855F7).copy(alpha = 0.15f),
                                            shape = RoundedCornerShape(0.dp),
                                            border = BorderStroke(1.dp, Color(0xFFA855F7))
                                        ) {
                                            Text(
                                                text = "🎬 ${ev.projectTitle}",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFFA855F7),
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                // Edit & Delete Actions
                                if (onUpdateEvents != null) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Surface(
                                            color = Color.Transparent,
                                            modifier = Modifier.clickable {
                                                editingEventId = ev.id
                                                draftEventTitle = ev.title
                                                draftEventDate = ev.dateOrYear
                                                draftEventEra = ev.eraTag
                                                draftEventProject = ev.projectTitle
                                                draftEventDescription = ev.description
                                                draftEventCharacters = ev.characterNames
                                                isAddingEvent = true
                                            }
                                        ) {
                                            Text("✎ Edit", fontSize = 11.sp, color = goldAccent, fontWeight = FontWeight.SemiBold)
                                        }
                                        Surface(
                                            color = Color.Transparent,
                                            modifier = Modifier.clickable {
                                                onUpdateEvents(events.filter { it.id != ev.id })
                                            }
                                        ) {
                                            Text("🗑 Delete", fontSize = 11.sp, color = Color(0xFFEF4444), fontWeight = FontWeight.SemiBold)
                                        }
                                    }
                                }
                            }

                            // Event Title
                            Text(
                                text = ev.title,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = primaryText,
                                    fontSize = 13.5.sp
                                )
                            )

                            // Description
                            if (ev.description.isNotBlank()) {
                                Text(
                                    text = ev.description,
                                    style = MaterialTheme.typography.bodySmall.copy(color = secondaryText, fontSize = 12.sp)
                                )
                            }

                            // Characters Involved
                            if (ev.characterNames.isNotEmpty()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text("Cast:", fontSize = 10.sp, color = mutedText, fontWeight = FontWeight.Bold)
                                    ev.characterNames.forEach { cName ->
                                        Surface(
                                            color = if (isDark) ObsidianBlack else Color(0xFFE2E8F0),
                                            shape = RoundedCornerShape(0.dp)
                                        ) {
                                            Text(
                                                text = "👤 $cName",
                                                fontSize = 10.sp,
                                                color = secondaryText,
                                                fontWeight = FontWeight.Medium,
                                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 5. Expandable Freeform Chronology Notes Accordion
        Surface(
            color = cardBg,
            shape = RoundedCornerShape(0.dp),
            border = BorderStroke(1.dp, borderColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { isFreeformNotesOpen = !isFreeformNotesOpen },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(if (isFreeformNotesOpen) "▼" else "▶", fontSize = 11.sp, color = goldAccent)
                        Text(
                            text = "📝 FREEFORM CHRONOLOGY & SCRATCHPAD NOTES",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = goldAccent,
                                fontSize = 11.sp
                            )
                        )
                    }
                    Text(
                        text = if (isFreeformNotesOpen) "Hide" else "Show Unstructured Notes (${chronologyNotes.length} chars)",
                        fontSize = 10.5.sp,
                        color = mutedText
                    )
                }

                if (isFreeformNotesOpen) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = chronologyNotes,
                        onValueChange = { onUpdateChronologyNotes?.invoke(it) },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 6,
                        placeholder = { Text("Write raw timeline notes, ancient backstory, or paste canon chronologies here...", fontSize = 12.sp) },
                        textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, color = primaryText)
                    )
                }
            }
        }
    }

    // 6. AI Chronology Parser Modal Dialog
    if (showAiParserDialog) {
        Dialog(onDismissRequest = { showAiParserDialog = false }) {
            Surface(
                color = if (isDark) ObsidianSurface else Color.White,
                shape = RoundedCornerShape(0.dp),
                border = BorderStroke(1.5.dp, goldAccent),
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "🤖 AI CHRONOLOGY PARSER",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = goldAccent,
                                fontSize = 13.sp
                            )
                        )
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            modifier = Modifier.size(16.dp).clickable { showAiParserDialog = false }
                        )
                    }
                    Text(
                        text = "Paste narrative timeline notes, script outlines, or milestone lists below. Seshat will automatically extract dates, eras, event titles, cast, and matching projects into structured timeline events.",
                        style = MaterialTheme.typography.bodySmall.copy(color = secondaryText, fontSize = 11.5.sp)
                    )

                    OutlinedTextField(
                        value = aiParserInputText,
                        onValueChange = { aiParserInputText = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 7,
                        placeholder = {
                            Text(
                                "Example:\n• 1994: Tony Stark meets James Rhodes at MIT.\n• 2008: Tony builds Mark I armor in Afghan cave.\n• 2012: Battle of New York unites the Avengers against Loki.",
                                fontSize = 11.5.sp
                            )
                        },
                        textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { showAiParserDialog = false },
                            shape = RoundedCornerShape(0.dp),
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Text("Cancel", fontSize = 11.5.sp)
                        }
                        Button(
                            onClick = {
                                val parsed = parseTextIntoTimelineEvents(
                                    rawText = aiParserInputText,
                                    availableEras = eras,
                                    availableProjects = assignments,
                                    availableCharacters = characters
                                )
                                if (parsed.isNotEmpty() && onUpdateEvents != null) {
                                    onUpdateEvents(events + parsed)
                                }
                                showAiParserDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = goldAccent),
                            shape = RoundedCornerShape(0.dp)
                        ) {
                            Text("⚡ Parse & Populate Trunk", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.5.sp)
                        }
                    }
                }
            }
        }
    }

    if (showAddProjectDialog && onAddBlendedAssignment != null) {
        TimelineAddProjectDialog(
            eras = eras,
            isDark = isDark,
            onDismiss = { showAddProjectDialog = false },
            onConfirm = { title, format, role, eraTag ->
                val sType = if (format == ProjectFormat.TV_SERIES) ScreenplayType.TV_HOUR_DRAMA else ScreenplayType.FEATURE
                onAddBlendedAssignment(title, format, sType, role, eraTag)
                if (pendingEventDraftProjectSelection) {
                    draftEventProject = title
                    pendingEventDraftProjectSelection = false
                }
                showAddProjectDialog = false
            }
        )
    }
}

@Composable
private fun TimelineAddProjectDialog(
    eras: List<UniverseTimelineEra>,
    isDark: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (title: String, format: ProjectFormat, role: BranchRole, eraTag: String?) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var selectedFormat by remember { mutableStateOf(ProjectFormat.SCREENPLAY) }
    var selectedRole by remember { mutableStateOf(BranchRole.MAIN_SPINE) }
    var selectedEra by remember(eras) { mutableStateOf(eras.firstOrNull()?.name) }

    val goldAccent = if (isDark) ElectrumGold else Color(0xFFB45309)
    val cardBg = if (isDark) ObsidianSurface else Color.White
    val borderColor = if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)
    val primaryText = if (isDark) Color(0xFFF8FAFC) else Color(0xFF0F172A)
    val secondaryText = if (isDark) Color(0xFFCBD5E1) else Color(0xFF334155)
    val mutedText = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            color = cardBg,
            shape = RoundedCornerShape(0.dp),
            border = BorderStroke(1.5.dp, goldAccent),
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("🎬", fontSize = 16.sp)
                        Text(
                            text = "ADD PROJECT TO TIMELINE",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = goldAccent,
                                fontSize = 13.sp
                            )
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        modifier = Modifier.size(16.dp).clickable(onClick = onDismiss),
                        tint = mutedText
                    )
                }

                Text(
                    text = "Introduce a new storytelling installment into your universe canon. You can specify its title, medium format, narrative role, and timeline era placement.",
                    style = MaterialTheme.typography.bodySmall.copy(color = secondaryText, fontSize = 11.5.sp)
                )

                val placeholderText = when (selectedFormat) {
                    ProjectFormat.SCREENPLAY -> "e.g. Iron Man or The King's Gambit"
                    ProjectFormat.TV_SERIES -> "e.g. Pilot: Winter is Coming or Scribes of Thebes"
                    ProjectFormat.NOVEL -> "e.g. Book 1: The Fellowship of the Ring"
                    ProjectFormat.COMIC_BOOK -> "e.g. Issue #1: Dawn of the Scribe"
                    ProjectFormat.STAGE_PLAY -> "e.g. Act I: The Court of Alexandria"
                    else -> "e.g. New Installment"
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Project Title *", fontSize = 11.sp) },
                    placeholder = { Text(placeholderText, fontSize = 11.sp) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                )

                // Medium / Format Selector
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("STORYTELLING MEDIUM / FORMAT:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(
                            Triple(ProjectFormat.SCREENPLAY, "🎬 Film / Screenplay", Color(0xFF38BDF8)),
                            Triple(ProjectFormat.TV_SERIES, "📺 TV Series", Color(0xFFA855F7)),
                            Triple(ProjectFormat.NOVEL, "📖 Novel", Color(0xFFF59E0B)),
                            Triple(ProjectFormat.COMIC_BOOK, "💬 Comic Book", Color(0xFF10B981)),
                            Triple(ProjectFormat.STAGE_PLAY, "🎭 Stage Play", Color(0xFFEC4899))
                        ).forEach { (fmt, label, chipColor) ->
                            val isSel = selectedFormat == fmt
                            Surface(
                                color = if (isSel) chipColor.copy(alpha = 0.22f) else (if (isDark) ObsidianSurfaceVariant else Color(0xFFF1F5F9)),
                                border = BorderStroke(1.dp, if (isSel) chipColor else borderColor),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier.clickable { selectedFormat = fmt }
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 10.5.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSel) chipColor else primaryText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                // Branch Role Selector
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("UNIVERSE NARRATIVE ROLE:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        BranchRole.entries.forEach { role ->
                            val isSel = selectedRole == role
                            Surface(
                                color = if (isSel) goldAccent.copy(alpha = 0.22f) else (if (isDark) ObsidianSurfaceVariant else Color(0xFFF1F5F9)),
                                border = BorderStroke(1.dp, if (isSel) goldAccent else borderColor),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier.clickable { selectedRole = role }
                            ) {
                                Text(
                                    text = "${role.icon} ${role.label}",
                                    fontSize = 10.5.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSel) goldAccent else primaryText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                // Era Placement Selector
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("TIMELINE ERA PLACEMENT:", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = mutedText)
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val eraChoices = listOf<Pair<String?, String>>(null to "🪐 Universal / Unbound") + eras.map { it.name to "⏳ ${it.name}" }
                        eraChoices.forEach { (eTag, label) ->
                            val isSel = selectedEra == eTag
                            Surface(
                                color = if (isSel) goldAccent.copy(alpha = 0.22f) else (if (isDark) ObsidianSurfaceVariant else Color(0xFFF1F5F9)),
                                border = BorderStroke(1.dp, if (isSel) goldAccent else borderColor),
                                shape = RoundedCornerShape(0.dp),
                                modifier = Modifier.clickable { selectedEra = eTag }
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 10.5.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSel) goldAccent else primaryText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(0.dp),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Text("Cancel", fontSize = 11.5.sp)
                    }
                    Button(
                        onClick = {
                            val resolvedTitle = title.trim().ifBlank {
                                "New ${selectedFormat.displayName} Project"
                            }
                            onConfirm(resolvedTitle, selectedFormat, selectedRole, selectedEra)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = goldAccent),
                        shape = RoundedCornerShape(0.dp)
                    ) {
                        Text("✓ Add to Universe", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 11.5.sp)
                    }
                }
            }
        }
    }
}

// ==========================================
// UNIVERSE CHARACTER STARRING ROW
// ==========================================
@Composable
private fun CharacterStarringUniverseRow(
    characterName: String,
    activeAssignment: BlendedAssignment?,
    allAssignments: List<BlendedAssignment>,
    activeStarringNames: List<String>,
    onUpdateActiveStarringNames: ((List<String>) -> Unit)?,
    onUpdateAllAssignments: ((List<BlendedAssignment>) -> Unit)?,
    isDark: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(0.dp))
            .background(if (isDark) ObsidianSurface else Color(0xFFF1F5F9))
            .border(BorderStroke(1.dp, if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)), RoundedCornerShape(0.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Active Assignment Star Toggle
            if (activeAssignment != null && onUpdateActiveStarringNames != null) {
                val isStarring = activeStarringNames.contains(characterName)
                Surface(
                    color = if (isStarring) (if (isDark) Color(0xFF1E3A8A).copy(alpha = 0.5f) else Color(0xFFDBEAFE)) else Color.Transparent,
                    border = BorderStroke(1.dp, if (isStarring) (if (isDark) Color(0xFF60A5FA) else Color(0xFF2563EB)) else (if (isDark) ObsidianSurfaceVariant else Color(0xFF94A3B8))),
                    shape = RoundedCornerShape(0.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(0.dp))
                        .clickable {
                            val updated = if (isStarring) {
                                activeStarringNames.filter { it != characterName }
                            } else {
                                (activeStarringNames + characterName).distinct()
                            }
                            onUpdateActiveStarringNames(updated)
                        }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(if (isStarring) "⭐" else "☆", fontSize = 11.sp)
                        Text(
                            text = if (isStarring) "Starring in ${activeAssignment.title}" else "Add to ${activeAssignment.title} Cast",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = if (isStarring) FontWeight.Bold else FontWeight.Medium,
                                color = if (isStarring) (if (isDark) Color(0xFF93C5FD) else Color(0xFF1D4ED8)) else (if (isDark) ScreenplayTextMuted else Color(0xFF475569)),
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }

            Text(
                text = "UNIVERSE CASTING",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = ScreenplayCourierFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) LightGold else Color(0xFF991B1B),
                    fontSize = 9.5.sp
                )
            )
        }

        // Horizontal Project Pills across all Universe projects
        if (allAssignments.size > 1 && onUpdateAllAssignments != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Stars in Projects:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = MainAppFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B),
                        fontSize = 10.sp
                    )
                )
                allAssignments.forEach { assignment ->
                    val isStar = assignment.starringCharacterNames.contains(characterName)
                    val accent = when (assignment.format) {
                        ProjectFormat.SCREENPLAY -> Color(0xFFEF4444)
                        ProjectFormat.TV_SERIES -> Color(0xFF3B82F6)
                        ProjectFormat.NOVEL -> Color(0xFF10B981)
                        ProjectFormat.STAGE_PLAY -> Color(0xFFF59E0B)
                        else -> Color(0xFF8B5CF6)
                    }
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(0.dp))
                            .background(if (isStar) accent.copy(alpha = 0.20f) else Color.Transparent)
                            .border(
                                BorderStroke(
                                    1.dp,
                                    if (isStar) accent else (if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1))
                                ),
                                RoundedCornerShape(0.dp)
                            )
                            .clickable {
                                val updated = allAssignments.map { a ->
                                    if (a.id == assignment.id) {
                                        val newNames = if (isStar) {
                                            a.starringCharacterNames.filter { it != characterName }
                                        } else {
                                            (a.starringCharacterNames + characterName).distinct()
                                        }
                                        a.copy(starringCharacterNames = newNames, lastModified = System.currentTimeMillis())
                                    } else a
                                }
                                onUpdateAllAssignments(updated)
                            }
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = if (isStar) "✓ ${assignment.title}" else "+ ${assignment.title}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = if (isStar) FontWeight.Bold else FontWeight.Normal,
                                color = if (isStar) (if (isDark) Color.White else Color(0xFF0F172A)) else (if (isDark) ScreenplayTextMuted else Color(0xFF64748B)),
                                fontSize = 10.5.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// 1. LORE PILLARS SECTION (4 PILLARS)
// ==========================================
@Composable
private fun LorePillarsSection(
    lore: LoreDocument,
    subTab: Int,
    onSubTabChange: (Int) -> Unit,
    onUpdateLore: (LoreDocument) -> Unit,
    firstDraftState: FirstDraftState = FirstDraftState(isFirstDraftMode = false, stage = FirstDraftStage.STUDIO_UNLOCKED),
    isCompactScreen: Boolean = false,
    blendedUniverseProject: BlendedUniverseProject? = null,
    activeAssignment: BlendedAssignment? = null,
    characters: List<CharacterDossier> = emptyList(),
    onUpdateAssignmentNotes: ((String) -> Unit)? = null,
    onUpdateUniverseEras: ((List<UniverseTimelineEra>) -> Unit)? = null,
    onUpdateUniverseTimelineEvents: ((List<UniverseTimelineEvent>) -> Unit)? = null,
    onOpen3DTree: (() -> Unit)? = null,
    onAddBlendedAssignment: ((String, ProjectFormat, ScreenplayType, BranchRole, String?) -> Unit)? = null,
    fontIndex: Int = 0,
    onFontIndexChange: (Int) -> Unit = {},
    fontSizePt: Int = 14,
    onFontSizeChange: (Int) -> Unit = {},
    lineHeightMultiplier: Float = 1.6f,
    onLineHeightMultiplierChange: (Float) -> Unit = {},
    surfaceThemeIndex: Int = 0,
    onSurfaceThemeIndexChange: (Int) -> Unit = {}
) {
    val isDark = LocalSeshatDarkTheme.current
    Column(modifier = Modifier.fillMaxSize()) {
        // Floating Pillar Selector Subtabs (4 Pristine Worldbuilding Pillars - Centered)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val pillars = remember(lore, blendedUniverseProject) {
                    listOf(
                        "✨ Cosmology" to lore.cosmology.isNotBlank(),
                        "🏛️ Anthropology" to lore.anthropology.isNotBlank(),
                        "⚡ Technology" to lore.technology.isNotBlank(),
                        "⏳ Chronology" to (lore.chronology.isNotBlank() || (blendedUniverseProject?.eras?.isNotEmpty() == true) || (blendedUniverseProject?.timelineEvents?.isNotEmpty() == true))
                    )
                }
                pillars.forEachIndexed { index, (label, isFilled) ->
                    val isSelected = subTab == index
                    val subInteraction = remember { MutableInteractionSource() }
                    val isHovered by subInteraction.collectIsHoveredAsState()
                    val isPressed by subInteraction.collectIsPressedAsState()
                    val isLit = isSelected || isHovered || isPressed

                    val pillarScale by animateFloatAsState(
                        targetValue = if (isPressed) 0.95f else if (isHovered) 1.04f else 1.0f,
                        animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing),
                        label = "PillarScale_$index"
                    )
                    val pillarGlow by animateDpAsState(
                        targetValue = if (isSelected) 8.dp else if (isHovered) 5.dp else 0.dp,
                        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                        label = "PillarGlow_$index"
                    )
                    val pillarStroke by animateDpAsState(
                        targetValue = if (isLit) 1.8.dp else 1.2.dp,
                        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                        label = "PillarStroke_$index"
                    )

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .graphicsLayer {
                                scaleX = pillarScale
                                scaleY = pillarScale
                            }
                            .defaultMinSize(minHeight = 42.dp, minWidth = 54.dp)
                            .shadow(
                                elevation = if (isSelected || isLit) 6.dp else 2.dp,
                                shape = RoundedCornerShape(0.dp),
                                spotColor = if (isSelected || isLit) ScribeStarNeonRed else if (isDark) Color.Black else Color(0x3064748B)
                            )
                            .then(
                                if (isLit) {
                                    Modifier.neonBloom(
                                        color = ScribeStarNeonRed,
                                        cornerRadius = 0.dp,
                                        glowRadius = pillarGlow,
                                        strokeWidth = pillarStroke,
                                        outerAlpha = if (isSelected) 0.40f else 0.25f,
                                        midAlpha = if (isSelected) 0.70f else 0.45f
                                    )
                                } else Modifier
                            )
                            .clip(RoundedCornerShape(0.dp))
                            .background(
                                if (isSelected) SolidColor(ScribeStarNeonRed)
                                else opticalPillBrush(isLit = isLit, isPrimary = isSelected, isDark = isDark)
                            )
                            .border(
                                if (isSelected) BorderStroke(pillarStroke, Color.Transparent)
                                else prismaticGlassBorder(
                                    width = pillarStroke,
                                    isLit = isLit,
                                    isDark = isDark
                                ),
                                RoundedCornerShape(0.dp)
                            )
                            .clickable(
                                interactionSource = subInteraction,
                                indication = null
                            ) { onSubTabChange(index) }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = label,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = MainAppFontFamily,
                                    color = if (isDark) Color.White else (if (isSelected || isLit) Color.White else Color(0xFF0F172A)),
                                    fontWeight = if (isSelected || isLit) FontWeight.SemiBold else FontWeight.Bold,
                                    fontSize = 12.5.sp
                                )
                            )
                            if (isFilled) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "✓",
                                    color = if (isSelected || isLit) Color.White else (if (isDark) Color(0xFF4CAF50) else Color(0xFF15803D)),
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Active Pillar Content: Chronology Events Manager for SubTab 3, Lore Editor for SubTabs 0-2
        if (subTab == 3) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                ChronologyTimelineEventsManager(
                    eras = blendedUniverseProject?.eras ?: emptyList(),
                    events = blendedUniverseProject?.timelineEvents ?: emptyList(),
                    assignments = blendedUniverseProject?.assignments ?: emptyList(),
                    characters = characters,
                    chronologyNotes = lore.chronology,
                    onUpdateEras = onUpdateUniverseEras,
                    onUpdateEvents = onUpdateUniverseTimelineEvents,
                    onUpdateChronologyNotes = { text -> onUpdateLore(lore.copy(chronology = text)) },
                    onOpen3DTree = onOpen3DTree,
                    onAddBlendedAssignment = onAddBlendedAssignment,
                    isDark = isDark
                )
            }
        } else {
            val (pillarTitle, pillarPrompt, pillarContent, updatePillar) = when (subTab) {
                0 -> Quad(
                    "✨ COSMOLOGY & METAPHYSICAL LAWS",
                    "Define the universe's origin, metaphysical rules, magic limits, physical constants, atmospheric conditions, geography, and celestial entities.",
                    lore.cosmology
                ) { text: String -> onUpdateLore(lore.copy(cosmology = text)) }
                1 -> Quad(
                    "🏛️ ANTHROPOLOGY, FACTIONS & SOCIAL CUSTOMS",
                    "Detail cultural factions, tribes, social classes, linguistic dialects, etiquette, taboos, religious rituals, and caste hierarchies.",
                    lore.anthropology
                ) { text: String -> onUpdateLore(lore.copy(anthropology = text)) }
                else -> Quad(
                    "⚡ TECHNOLOGY LEVEL & INVENTIONS",
                    "Specify scientific paradigm, transport, weapon lethality, energy sources, communication limits, and unique inventions.",
                    lore.technology
                ) { text: String -> onUpdateLore(lore.copy(technology = text)) }
            }

            val maxPillarWords = firstDraftState.maxWordsPerLorePillar()
            val maxTotalWords = firstDraftState.maxTotalLoreWords()
            val currentPillarWords = FirstDraftTextMetrics.countWords(pillarContent)
            val totalLoreWords = lore.wordCount()

            val cappedUpdatePillar: (String) -> Unit = { newText ->
                val clipped = if (firstDraftState.isArcadeLocked) {
                    FirstDraftTextMetrics.clipToWordLimit(newText, maxPillarWords)
                } else newText
                val deltaWords = FirstDraftTextMetrics.countWords(clipped) - currentPillarWords
                if (firstDraftState.isArcadeLocked && totalLoreWords + deltaWords > maxTotalWords && deltaWords > 0) {
                    val allowedForThisPillar = (maxTotalWords - (totalLoreWords - currentPillarWords)).coerceAtLeast(0)
                    updatePillar(FirstDraftTextMetrics.clipToWordLimit(clipped, allowedForThisPillar))
                } else {
                    updatePillar(clipped)
                }
            }

            val docFontFamily = when (fontIndex) {
                0 -> ScreenplayCourierFontFamily
                1 -> MainAppFontFamily
                2 -> androidx.compose.ui.text.font.FontFamily.Serif
                else -> androidx.compose.ui.text.font.FontFamily.Monospace
            }
            val (surfaceBg, surfaceTextColor) = when (surfaceThemeIndex) {
                0 -> Pair(Color.White, Color(0xFF111111))
                1 -> Pair(Color(0xFFFDF6E2), Color(0xFF2C1810))
                2 -> Pair(Color(0xFF181820), Color(0xFFEDEDED))
                else -> Pair(Color(0xFF0B132B), Color(0xFFE0F2FE))
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = pillarTitle,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = if (isDark) LightGold else Color(0xFF991B1B)
                        )
                    )
                    if (firstDraftState.isArcadeLocked) {
                        Text(
                            text = "$currentPillarWords / $maxPillarWords words",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = if (currentPillarWords >= maxPillarWords) ScribeStarNeonRed else ElectrumGold
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = pillarPrompt,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF334155),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.5.sp
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))

                // Typography & Reading Surface Controls Bar
                LoreTypographyControlsBar(
                    fontIndex = fontIndex,
                    onFontIndexChange = onFontIndexChange,
                    fontSizePt = fontSizePt,
                    onFontSizeChange = onFontSizeChange,
                    lineHeightMultiplier = lineHeightMultiplier,
                    onLineHeightMultiplierChange = onLineHeightMultiplierChange,
                    surfaceThemeIndex = surfaceThemeIndex,
                    onSurfaceThemeIndexChange = onSurfaceThemeIndexChange,
                    isDark = isDark
                )
                Spacer(modifier = Modifier.height(6.dp))

                // Lore Document Writing Surface with live typography and paper styling
                Card(
                    colors = CardDefaults.cardColors(containerColor = surfaceBg),
                    shape = RoundedCornerShape(0.dp),
                    border = BorderStroke(1.dp, if (surfaceThemeIndex == 0) Color(0xFFCBD5E1) else surfaceBg.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .shadow(elevation = 6.dp, shape = RoundedCornerShape(0.dp))
                ) {
                    OutlinedTextField(
                        value = pillarContent,
                        onValueChange = cappedUpdatePillar,
                        readOnly = !firstDraftState.canEditBible(),
                        modifier = Modifier.fillMaxSize(),
                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                            color = surfaceTextColor,
                            fontFamily = docFontFamily,
                            fontSize = fontSizePt.sp,
                            lineHeight = (fontSizePt * lineHeightMultiplier).toInt().sp
                        ),
                        placeholder = {
                            Text(
                                text = "Enter world-building details here...\n\nExample entries:\n• Core rules & limitations\n• Taboos and sacred covenants\n• Technological/magical limits\n• Historical context known to characters",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = surfaceTextColor.copy(alpha = 0.5f),
                                    fontFamily = docFontFamily,
                                    fontSize = fontSizePt.sp
                                )
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            focusedContainerColor = surfaceBg,
                            unfocusedContainerColor = surfaceBg,
                            cursorColor = ScribeStarNeonRed,
                            focusedTextColor = surfaceTextColor,
                            unfocusedTextColor = surfaceTextColor
                        )
                    )
                }
            }
        }
    }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

// ==========================================
// 2. CHARACTER DOSSIERS SECTION
// ==========================================
@Composable
private fun CharacterDossiersSection(
    characters: List<CharacterDossier>,
    activeCharactersInScript: List<String>,
    onUpdateCharacters: (List<CharacterDossier>) -> Unit,
    firstDraftState: FirstDraftState = FirstDraftState(isFirstDraftMode = false, stage = FirstDraftStage.STUDIO_UNLOCKED),
    isCompactScreen: Boolean = false,
    blendedUniverseProject: BlendedUniverseProject? = null,
    activeAssignment: BlendedAssignment? = null,
    onUpdateActiveStarringNames: ((List<String>) -> Unit)? = null,
    onUpdateAllAssignments: ((List<BlendedAssignment>) -> Unit)? = null
) {
    val context = LocalContext.current
    val isDark = LocalSeshatDarkTheme.current
    val maxSlots = firstDraftState.maxCharacterDossierSlots()
    val maxWordsPerDossier = firstDraftState.maxWordsPerCharacterDossier()
    val canAddSlot = characters.size < maxSlots

    var filterMode by remember { mutableIntStateOf(0) } // 0: All, 1: Starring in Project, 2: Other Universe
    val activeStarringNames = activeAssignment?.starringCharacterNames ?: emptyList()
    val displayedCharacters = remember(characters, filterMode, activeStarringNames) {
        when (filterMode) {
            1 -> characters.filter { activeStarringNames.contains(it.name) }
            2 -> characters.filter { !activeStarringNames.contains(it.name) }
            else -> characters
        }
    }

    fun tryAddCharacter() {
        if (!canAddSlot) {
            Toast.makeText(
                context,
                "🔒 First Draft Mode caps Character Dossiers at $maxSlots slots (unlock more via Draft milestone loot drops!).",
                Toast.LENGTH_LONG
            ).show()
            return
        }
        val newChar = CharacterDossier(name = "NEW CHARACTER")
        onUpdateCharacters(characters + newChar)
        if (activeAssignment != null && onUpdateActiveStarringNames != null) {
            onUpdateActiveStarringNames((activeStarringNames + newChar.name).distinct())
            Toast.makeText(context, "✨ Added to Master Story Bible & starring in ${activeAssignment.title}", Toast.LENGTH_SHORT).show()
        }
    }

    fun clipDossierIfNeeded(updated: CharacterDossier): CharacterDossier {
        if (!firstDraftState.isArcadeLocked) return updated
        // Enforce total words across dossier fields <= maxWordsPerDossier
        val combinedWords = FirstDraftTextMetrics.countWords(
            "${updated.physicalDescription} ${updated.arcAndNeed} ${updated.goalAndStakes} ${updated.voiceCadence} ${updated.secretsAndLore}"
        )
        if (combinedWords <= maxWordsPerDossier) return updated
        val perFieldCap = (maxWordsPerDossier / 3).coerceAtLeast(35)
        return updated.copy(
            physicalDescription = FirstDraftTextMetrics.clipToWordLimit(updated.physicalDescription, perFieldCap),
            arcAndNeed = FirstDraftTextMetrics.clipToWordLimit(updated.arcAndNeed, perFieldCap),
            goalAndStakes = FirstDraftTextMetrics.clipToWordLimit(updated.goalAndStakes, perFieldCap),
            voiceCadence = FirstDraftTextMetrics.clipToWordLimit(updated.voiceCadence, perFieldCap),
            secretsAndLore = FirstDraftTextMetrics.clipToWordLimit(updated.secretsAndLore, perFieldCap)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        // Controls Row
        if (isCompactScreen) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = if (firstDraftState.isArcadeLocked) "CHARACTER PROFILES (${characters.size} / $maxSlots SLOTS • MAX ${maxWordsPerDossier}w)" else "CHARACTER PROFILES (${characters.size})",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = if (isDark) LightGold else Color(0xFF991B1B),
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (activeCharactersInScript.isNotEmpty() && !firstDraftState.isArcadeLocked) {
                        GlassActionButton(
                            text = "⚡ Import (${activeCharactersInScript.size})",
                            onClick = {
                                val existingNames = characters.map { it.name.trim().uppercase() }.toSet()
                                val newOnes = activeCharactersInScript
                                    .filter { it.isNotBlank() && !existingNames.contains(it.trim().uppercase()) }
                                    .map { CharacterDossier(name = it.trim().uppercase()) }
                                onUpdateCharacters((characters + newOnes).take(maxSlots))
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    GlassActionButton(
                        text = if (canAddSlot) "Add Character (${characters.size}/$maxSlots)" else "🔒 Max $maxSlots Slots",
                        icon = { Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(15.dp)) },
                        onClick = { tryAddCharacter() },
                        isPrimary = canAddSlot,
                        modifier = if (activeCharactersInScript.isNotEmpty() && !firstDraftState.isArcadeLocked) Modifier.weight(1f) else Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (firstDraftState.isArcadeLocked) "CHARACTER PROFILES (${characters.size} / $maxSlots SLOTS • MAX ${maxWordsPerDossier}w EACH)" else "CHARACTER PROFILES & FACTION ALLEGIANCES",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = if (isDark) LightGold else Color(0xFF991B1B),
                        fontWeight = FontWeight.SemiBold
                    )
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (activeCharactersInScript.isNotEmpty() && !firstDraftState.isArcadeLocked) {
                        GlassActionButton(
                            text = "⚡ Import Script Cast (${activeCharactersInScript.size})",
                            onClick = {
                                val existingNames = characters.map { it.name.trim().uppercase() }.toSet()
                                val newOnes = activeCharactersInScript
                                    .filter { it.isNotBlank() && !existingNames.contains(it.trim().uppercase()) }
                                    .map { CharacterDossier(name = it.trim().uppercase()) }
                                onUpdateCharacters((characters + newOnes).take(maxSlots))
                            }
                        )
                    }

                    GlassActionButton(
                        text = if (firstDraftState.isArcadeLocked) {
                            if (canAddSlot) "Add Character (${characters.size}/$maxSlots)" else "🔒 Max $maxSlots Slots"
                        } else "Add Character",
                        icon = { Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(15.dp)) },
                        onClick = { tryAddCharacter() },
                        isPrimary = canAddSlot
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Universe Cast Filter Tabs
        if (activeAssignment != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val starringCount = characters.count { activeStarringNames.contains(it.name) }
                val otherCount = characters.count { !activeStarringNames.contains(it.name) }
                val filterTabs = listOf(
                    "All Characters (${characters.size})",
                    "⭐ Starring in ${activeAssignment.title} ($starringCount)",
                    "Other Universe Characters ($otherCount)"
                )
                filterTabs.forEachIndexed { fIdx, fLabel ->
                    val isSel = filterMode == fIdx
                    Surface(
                        color = if (isSel) (if (isDark) ScribeStarNeonRed.copy(alpha = 0.22f) else Color(0xFFFEE2E2)) else Color.Transparent,
                        border = BorderStroke(1.dp, if (isSel) ScribeStarNeonRed else (if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1))),
                        shape = RoundedCornerShape(0.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(0.dp))
                            .clickable { filterMode = fIdx }
                    ) {
                        Text(
                            text = fLabel,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSel) (if (isDark) Color.White else Color(0xFF991B1B)) else (if (isDark) ScreenplayTextMuted else Color(0xFF475569)),
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (displayedCharacters.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = if (characters.isEmpty()) "No character dossiers yet. Click 'Add Character' or import names from your script."
                           else "No characters match the selected filter.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF334155),
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(displayedCharacters, key = { it.id }) { char ->
                    CharacterCardItem(
                        character = char,
                        onUpdate = { updated ->
                            val clipped = clipDossierIfNeeded(updated)
                            onUpdateCharacters(characters.map { if (it.id == clipped.id) clipped else it })
                        },
                        onDelete = {
                            onUpdateCharacters(characters.filter { it.id != char.id })
                        },
                        canUseAiPortrait = firstDraftState.canUseAiCharacterPortraits(),
                        isCompactScreen = isCompactScreen,
                        activeAssignment = activeAssignment,
                        allAssignments = blendedUniverseProject?.assignments ?: emptyList(),
                        activeStarringNames = activeStarringNames,
                        onUpdateActiveStarringNames = onUpdateActiveStarringNames,
                        onUpdateAllAssignments = onUpdateAllAssignments
                    )
                }
            }
        }
    }
}

@Composable
private fun CharacterPortraitSection(
    character: CharacterDossier,
    onUpdate: (CharacterDossier) -> Unit,
    isDark: Boolean,
    canUseAiPortrait: Boolean = true,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isGenerating by remember { mutableStateOf(false) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                try {
                    val portraitsDir = File(context.filesDir, "character_portraits")
                    if (!portraitsDir.exists()) portraitsDir.mkdirs()
                    val file = File(portraitsDir, "char_${character.id}_${System.currentTimeMillis()}.jpg")
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        FileOutputStream(file).use { output ->
                            input.copyTo(output)
                        }
                    }
                    onUpdate(character.copy(imageUrl = file.absolutePath))
                    Toast.makeText(context, "Portrait updated", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(context, "Failed to import image: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val portraitBitmap = remember(character.imageUrl) {
        runCatching {
            if (character.imageUrl.isNotBlank()) {
                val f = File(character.imageUrl)
                if (f.exists()) BitmapFactory.decodeFile(f.absolutePath)?.asImageBitmap() else null
            } else null
        }.getOrNull()
    }

    fun generateAiPortrait() {
        val config = AiPreferences.load(context)
        if (config.apiKey.isBlank()) {
            Toast.makeText(context, "Please configure AI in Settings first", Toast.LENGTH_LONG).show()
            return
        }
        if (character.name.isBlank() && character.physicalDescription.isBlank()) {
            Toast.makeText(context, "Please enter a name or physical description", Toast.LENGTH_LONG).show()
            return
        }
        isGenerating = true
        scope.launch {
            val portraitsDir = File(context.filesDir, "character_portraits")
            if (!portraitsDir.exists()) portraitsDir.mkdirs()
            val outputFile = File(portraitsDir, "char_${character.id}_ai_${System.currentTimeMillis()}.jpg")
            val result = withContext(Dispatchers.IO) {
                AiClient.generateCharacterPortraitWithAi(
                    config = config,
                    characterName = character.name.ifBlank { "Character" },
                    role = character.role,
                    physicalDescription = character.physicalDescription,
                    outputFile = outputFile
                )
            }
            isGenerating = false
            result.onSuccess { file ->
                onUpdate(character.copy(imageUrl = file.absolutePath))
                Toast.makeText(context, "AI Portrait generated!", Toast.LENGTH_SHORT).show()
            }.onFailure { err ->
                Toast.makeText(context, "Generation failed: ${err.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(width = 76.dp, height = 96.dp)
                .clip(RoundedCornerShape(0.dp))
                .background(if (isDark) ObsidianBlack else Color(0xFFF1F5F9))
                .border(
                    1.dp,
                    if (isDark) ScribeStarNeonRed.copy(alpha = 0.5f) else Color(0xFF991B1B).copy(alpha = 0.4f),
                    RoundedCornerShape(0.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (portraitBitmap != null) {
                Image(
                    bitmap = portraitBitmap,
                    contentDescription = "Portrait of ${character.name}",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(3.dp)
                        .size(22.dp)
                        .clip(RoundedCornerShape(0.dp))
                        .background(Color.Black.copy(alpha = 0.65f))
                        .clickable { onUpdate(character.copy(imageUrl = "")) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Remove Portrait",
                        tint = Color.White,
                        modifier = Modifier.size(13.dp)
                    )
                }
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = if (isDark) ScreenplayTextMuted else Color(0xFF94A3B8),
                        modifier = Modifier.size(30.dp)
                    )
                    Text(
                        text = "No Portrait",
                        fontSize = 9.sp,
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)
                    )
                }
            }
            if (isGenerating) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.65f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = ScribeStarNeonRed,
                        strokeWidth = 2.dp
                    )
                }
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (canUseAiPortrait) {
                    GlassActionButton(
                        text = if (isGenerating) "Generating..." else "✨ AI Portrait",
                        onClick = { if (!isGenerating) generateAiPortrait() },
                        modifier = Modifier.weight(1f),
                        isPrimary = true
                    )
                } else {
                    GlassActionButton(
                        text = "🔒 AI Portrait (Loot Drop)",
                        onClick = {
                            Toast.makeText(
                                context,
                                "🔒 AI Character Portraits unlock as a Draft Milestone Loot Drop!",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier.weight(1f),
                        isPrimary = false
                    )
                }
                GlassActionButton(
                    text = "🖼️ Upload",
                    onClick = { if (!isGenerating) imagePickerLauncher.launch("image/*") }
                )
            }
            Text(
                text = "AI uses Name, Role & Physical Description to generate portrait.",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 10.sp,
                    color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)
                ),
                lineHeight = 13.sp
            )
        }
    }
}

@Composable
private fun CharacterCardCompact(
    character: CharacterDossier,
    onUpdate: (CharacterDossier) -> Unit,
    onDelete: () -> Unit,
    isDark: Boolean,
    canUseAiPortrait: Boolean = true,
    activeAssignment: BlendedAssignment? = null,
    allAssignments: List<BlendedAssignment> = emptyList(),
    activeStarringNames: List<String> = emptyList(),
    onUpdateActiveStarringNames: ((List<String>) -> Unit)? = null,
    onUpdateAllAssignments: ((List<BlendedAssignment>) -> Unit)? = null
) {
    Column(modifier = Modifier.padding(10.dp)) {
        // Name + Delete
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedTextField(
                value = character.name,
                onValueChange = { newRaw ->
                    val oldName = character.name
                    val updatedName = newRaw.uppercase()
                    onUpdate(character.copy(name = updatedName))
                    if (oldName != updatedName && oldName.isNotBlank() && updatedName.isNotBlank()) {
                        if (activeStarringNames.contains(oldName) && onUpdateActiveStarringNames != null) {
                            val updatedStarring = activeStarringNames.map { if (it == oldName) updatedName else it }
                            onUpdateActiveStarringNames(updatedStarring)
                        }
                        if (allAssignments.isNotEmpty() && onUpdateAllAssignments != null) {
                            val updatedList = allAssignments.map { a ->
                                if (a.starringCharacterNames.contains(oldName)) {
                                    a.copy(
                                        starringCharacterNames = a.starringCharacterNames.map { if (it == oldName) updatedName else it },
                                        lastModified = System.currentTimeMillis()
                                    )
                                } else a
                            }
                            onUpdateAllAssignments(updatedList)
                        }
                    }
                },
                modifier = Modifier.weight(1f),
                textStyle = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) ElectrumGold else Color(0xFF991B1B),
                    fontFamily = ScreenplayCourierFontFamily
                ),
                singleLine = true,
                placeholder = { Text("CHARACTER NAME", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)) },
                label = { Text("Character Name", color = if (isDark) ElectrumGold else Color(0xFF991B1B), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
            )
            IconButton(onClick = onDelete) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFEF5350))
            }
        }

        if (activeAssignment != null || allAssignments.isNotEmpty()) {
            Spacer(modifier = Modifier.height(6.dp))
            CharacterStarringUniverseRow(
                characterName = character.name,
                activeAssignment = activeAssignment,
                allAssignments = allAssignments,
                activeStarringNames = activeStarringNames,
                onUpdateActiveStarringNames = onUpdateActiveStarringNames,
                onUpdateAllAssignments = onUpdateAllAssignments,
                isDark = isDark
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Role and Faction (side-by-side with weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = character.role,
                onValueChange = { onUpdate(character.copy(role = it)) },
                modifier = Modifier.weight(1f),
                textStyle = MaterialTheme.typography.bodySmall.copy(
                    color = if (isDark) LightGold else Color(0xFF991B1B),
                    fontWeight = FontWeight.Bold
                ),
                singleLine = true,
                placeholder = { Text("Protagonist", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                label = { Text("Role", color = if (isDark) LightGold else Color(0xFF991B1B), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
            )
            OutlinedTextField(
                value = character.factionOrCaste,
                onValueChange = { onUpdate(character.copy(factionOrCaste = it)) },
                modifier = Modifier.weight(1f),
                textStyle = MaterialTheme.typography.bodySmall.copy(
                    color = ScreenplayTextDark,
                    fontWeight = FontWeight.SemiBold
                ),
                singleLine = true,
                placeholder = { Text("Faction / Caste", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                label = { Text("Faction", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Age & Gender (side-by-side)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = character.age,
                onValueChange = { onUpdate(character.copy(age = it)) },
                modifier = Modifier.weight(0.42f),
                textStyle = MaterialTheme.typography.bodySmall.copy(
                    color = ScreenplayTextDark,
                    fontWeight = FontWeight.SemiBold
                ),
                singleLine = true,
                placeholder = { Text("e.g. 34", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                label = { Text("Age", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
            )
            OutlinedTextField(
                value = character.gender,
                onValueChange = { onUpdate(character.copy(gender = it)) },
                modifier = Modifier.weight(0.58f),
                textStyle = MaterialTheme.typography.bodySmall.copy(
                    color = ScreenplayTextDark,
                    fontWeight = FontWeight.SemiBold
                ),
                singleLine = true,
                placeholder = { Text("e.g. Female / Non-binary", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                label = { Text("Gender", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // AI Portrait Generation & Upload Section
        CharacterPortraitSection(
            character = character,
            onUpdate = onUpdate,
            isDark = isDark,
            canUseAiPortrait = canUseAiPortrait,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Physical Description & Visual Appearance
        OutlinedTextField(
            value = character.physicalDescription,
            onValueChange = { onUpdate(character.copy(physicalDescription = it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Physical Description & Appearance (e.g. Tall, piercing grey eyes, scar across left cheek)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
            label = { Text("Physical Description & Visual Appearance", color = if (isDark) ElectrumGold else Color(0xFF991B1B), fontSize = 10.sp, fontWeight = FontWeight.Bold) },
            textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
            maxLines = 3
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = character.wants.ifBlank { character.goalAndStakes },
            onValueChange = { onUpdate(character.copy(wants = it, goalAndStakes = it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Wants — External Goal (e.g. Clear her brother's name before dawn)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
            label = { Text("Wants (External Goal)", color = if (isDark) LightGold else Color(0xFF991B1B), fontSize = 10.sp, fontWeight = FontWeight.Bold) },
            textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
            maxLines = 3
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = character.needs.ifBlank { character.arcAndNeed },
            onValueChange = { onUpdate(character.copy(needs = it, arcAndNeed = it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Needs — Internal Truth (e.g. Learn to trust allies & forgive herself)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
            label = { Text("Needs (Internal Growth)", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) },
            textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
            maxLines = 3
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = character.shardOfGlass,
            onValueChange = { onUpdate(character.copy(shardOfGlass = it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Shard of Glass — Core Wound / Unhealed Flaw (e.g. Believes closeness always ends in betrayal)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
            label = { Text("Shard of Glass (Core Wound)", color = ScribeStarNeonRed, fontSize = 10.sp, fontWeight = FontWeight.Bold) },
            textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
            maxLines = 3
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Character Stellarium (Archetype Constellation Builder)
        CharacterStellariumSummaryCard(
            character = character,
            onUpdate = onUpdate,
            isDark = isDark
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = character.voiceCadence,
            onValueChange = { onUpdate(character.copy(voiceCadence = it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Vocal Cadence (e.g. Clipped, rhythmic, naval slang)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
            label = { Text("Vocal Cadence", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) },
            textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
            maxLines = 3
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = character.secretsAndLore,
            onValueChange = { onUpdate(character.copy(secretsAndLore = it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Lore Secrets (e.g. Belongs to forbidden Sun Order)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
            label = { Text("Lore Secrets", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) },
            textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
            maxLines = 3
        )
    }
}

@Composable
private fun CharacterCardDesktop(
    character: CharacterDossier,
    onUpdate: (CharacterDossier) -> Unit,
    onDelete: () -> Unit,
    isDark: Boolean,
    canUseAiPortrait: Boolean = true,
    activeAssignment: BlendedAssignment? = null,
    allAssignments: List<BlendedAssignment> = emptyList(),
    activeStarringNames: List<String> = emptyList(),
    onUpdateActiveStarringNames: ((List<String>) -> Unit)? = null,
    onUpdateAllAssignments: ((List<BlendedAssignment>) -> Unit)? = null
) {
    Column(modifier = Modifier.padding(14.dp)) {
        if (activeAssignment != null || allAssignments.isNotEmpty()) {
            CharacterStarringUniverseRow(
                characterName = character.name,
                activeAssignment = activeAssignment,
                allAssignments = allAssignments,
                activeStarringNames = activeStarringNames,
                onUpdateActiveStarringNames = onUpdateActiveStarringNames,
                onUpdateAllAssignments = onUpdateAllAssignments,
                isDark = isDark
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                OutlinedTextField(
                    value = character.name,
                    onValueChange = { newRaw ->
                        val oldName = character.name
                        val updatedName = newRaw.uppercase()
                        onUpdate(character.copy(name = updatedName))
                        if (oldName != updatedName && oldName.isNotBlank() && updatedName.isNotBlank()) {
                            if (activeStarringNames.contains(oldName) && onUpdateActiveStarringNames != null) {
                                val updatedStarring = activeStarringNames.map { if (it == oldName) updatedName else it }
                                onUpdateActiveStarringNames(updatedStarring)
                            }
                            if (allAssignments.isNotEmpty() && onUpdateAllAssignments != null) {
                                val updatedList = allAssignments.map { a ->
                                    if (a.starringCharacterNames.contains(oldName)) {
                                        a.copy(
                                            starringCharacterNames = a.starringCharacterNames.map { if (it == oldName) updatedName else it },
                                            lastModified = System.currentTimeMillis()
                                        )
                                    } else a
                                }
                                onUpdateAllAssignments(updatedList)
                            }
                        }
                    },
                    modifier = Modifier.weight(0.35f),
                    textStyle = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ElectrumGold else Color(0xFF991B1B),
                        fontFamily = ScreenplayCourierFontFamily
                    ),
                    singleLine = true,
                    placeholder = { Text("NAME", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)) }
                )
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedTextField(
                    value = character.role,
                    onValueChange = { onUpdate(character.copy(role = it)) },
                    modifier = Modifier.weight(0.3f),
                    textStyle = MaterialTheme.typography.bodySmall.copy(
                        color = if (isDark) LightGold else Color(0xFF991B1B),
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                    placeholder = { Text("Role (Protagonist)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)) }
                )
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedTextField(
                    value = character.factionOrCaste,
                    onValueChange = { onUpdate(character.copy(factionOrCaste = it)) },
                    modifier = Modifier.weight(0.35f),
                    textStyle = MaterialTheme.typography.bodySmall.copy(
                        color = ScreenplayTextDark,
                        fontWeight = FontWeight.SemiBold
                    ),
                    singleLine = true,
                    placeholder = { Text("Faction / Caste", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)) }
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(onClick = onDelete) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFEF5350))
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Age & Gender Row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = character.age,
                onValueChange = { onUpdate(character.copy(age = it)) },
                modifier = Modifier.weight(0.35f),
                singleLine = true,
                placeholder = { Text("e.g. 34", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                label = { Text("Age", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.SemiBold)
            )
            OutlinedTextField(
                value = character.gender,
                onValueChange = { onUpdate(character.copy(gender = it)) },
                modifier = Modifier.weight(0.65f),
                singleLine = true,
                placeholder = { Text("e.g. Female / Male / Non-binary", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                label = { Text("Gender", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.SemiBold)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Portrait section & Physical description side-by-side
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CharacterPortraitSection(
                character = character,
                onUpdate = onUpdate,
                isDark = isDark,
                canUseAiPortrait = canUseAiPortrait,
                modifier = Modifier.weight(0.48f)
            )
            OutlinedTextField(
                value = character.physicalDescription,
                onValueChange = { onUpdate(character.copy(physicalDescription = it)) },
                modifier = Modifier.weight(0.52f),
                placeholder = { Text("Physical Description & Appearance (e.g. Silver hair, scar on cheek, weathered cloak)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                label = { Text("Physical Description & Visual Appearance", color = if (isDark) ElectrumGold else Color(0xFF991B1B), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
                maxLines = 3
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Wants, Needs & Shard of Glass
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = character.wants.ifBlank { character.goalAndStakes },
                onValueChange = { onUpdate(character.copy(wants = it, goalAndStakes = it)) },
                modifier = Modifier.weight(1f),
                label = { Text("Wants (External Goal)", color = if (isDark) LightGold else Color(0xFF991B1B), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                placeholder = { Text("What they chase visibly (e.g. Retrieve the archive before dawn)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium)
            )
            OutlinedTextField(
                value = character.needs.ifBlank { character.arcAndNeed },
                onValueChange = { onUpdate(character.copy(needs = it, arcAndNeed = it)) },
                modifier = Modifier.weight(1f),
                label = { Text("Needs (Internal Truth)", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                placeholder = { Text("What they truly need (e.g. Overcome cynical distrust)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = character.shardOfGlass,
            onValueChange = { onUpdate(character.copy(shardOfGlass = it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Shard of Glass (Core Wound / Driving Flaw)", color = ScribeStarNeonRed, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
            placeholder = { Text("The unhealed wound that cuts them from within (e.g. Believes anyone she loves will abandon her)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
            textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium),
            maxLines = 2
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Character Stellarium (Archetype Constellation Builder)
        CharacterStellariumSummaryCard(
            character = character,
            onUpdate = onUpdate,
            isDark = isDark
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = character.voiceCadence,
                onValueChange = { onUpdate(character.copy(voiceCadence = it)) },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Vocal Cadence (e.g. Clipped, rhythmic, uses naval slang)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium)
            )
            OutlinedTextField(
                value = character.secretsAndLore,
                onValueChange = { onUpdate(character.copy(secretsAndLore = it)) },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Lore Secrets (e.g. Secretly belongs to the forbidden Sun Order)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                textStyle = MaterialTheme.typography.bodySmall.copy(color = ScreenplayTextDark, fontWeight = FontWeight.Medium)
            )
        }
    }
}

@Composable
private fun CharacterCardItem(
    character: CharacterDossier,
    onUpdate: (CharacterDossier) -> Unit,
    onDelete: () -> Unit,
    canUseAiPortrait: Boolean = true,
    isCompactScreen: Boolean = false,
    activeAssignment: BlendedAssignment? = null,
    allAssignments: List<BlendedAssignment> = emptyList(),
    activeStarringNames: List<String> = emptyList(),
    onUpdateActiveStarringNames: ((List<String>) -> Unit)? = null,
    onUpdateAllAssignments: ((List<BlendedAssignment>) -> Unit)? = null
) {
    val isDark = LocalSeshatDarkTheme.current
    GlassCardItem(
        modifier = Modifier.fillMaxWidth()
    ) {
        if (isCompactScreen) {
            CharacterCardCompact(
                character = character,
                onUpdate = onUpdate,
                onDelete = onDelete,
                isDark = isDark,
                canUseAiPortrait = canUseAiPortrait,
                activeAssignment = activeAssignment,
                allAssignments = allAssignments,
                activeStarringNames = activeStarringNames,
                onUpdateActiveStarringNames = onUpdateActiveStarringNames,
                onUpdateAllAssignments = onUpdateAllAssignments
            )
        } else {
            CharacterCardDesktop(
                character = character,
                onUpdate = onUpdate,
                onDelete = onDelete,
                isDark = isDark,
                canUseAiPortrait = canUseAiPortrait,
                activeAssignment = activeAssignment,
                allAssignments = allAssignments,
                activeStarringNames = activeStarringNames,
                onUpdateActiveStarringNames = onUpdateActiveStarringNames,
                onUpdateAllAssignments = onUpdateAllAssignments
            )
        }
    }
}

// ==========================================
// 3. LOCATION CODEX SECTION
// ==========================================
@Composable
private fun LocationCodexSection(
    locations: List<LocationCodex>,
    activeLocationsInScript: List<String>,
    onUpdateLocations: (List<LocationCodex>) -> Unit,
    isCompactScreen: Boolean = false
) {
    val isDark = LocalSeshatDarkTheme.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        if (isCompactScreen) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "LOCATION CODEX (${locations.size})",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = if (isDark) LightGold else Color(0xFF991B1B),
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (activeLocationsInScript.isNotEmpty()) {
                        GlassActionButton(
                            text = "⚡ Import (${activeLocationsInScript.size})",
                            onClick = {
                                val existing = locations.map { it.name.trim().uppercase() }.toSet()
                                val newOnes = activeLocationsInScript
                                    .filter { it.isNotBlank() && !existing.contains(it.trim().uppercase()) }
                                    .map { LocationCodex(name = it.trim().uppercase()) }
                                onUpdateLocations(locations + newOnes)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    GlassActionButton(
                        text = "Add Location",
                        icon = { Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(15.dp)) },
                        onClick = {
                            onUpdateLocations(locations + LocationCodex(name = "NEW LOCATION"))
                        },
                        isPrimary = true,
                        modifier = if (activeLocationsInScript.isNotEmpty()) Modifier.weight(1f) else Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "LOCATION CODEX & ATMOSPHERIC PROFILES",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = if (isDark) LightGold else Color(0xFF991B1B),
                        fontWeight = FontWeight.SemiBold
                    )
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (activeLocationsInScript.isNotEmpty()) {
                        GlassActionButton(
                            text = "⚡ Import Script Locations (${activeLocationsInScript.size})",
                            onClick = {
                                val existing = locations.map { it.name.trim().uppercase() }.toSet()
                                val newOnes = activeLocationsInScript
                                    .filter { it.isNotBlank() && !existing.contains(it.trim().uppercase()) }
                                    .map { LocationCodex(name = it.trim().uppercase()) }
                                onUpdateLocations(locations + newOnes)
                            }
                        )
                    }

                    GlassActionButton(
                        text = "Add Location",
                        icon = { Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(15.dp)) },
                        onClick = {
                            onUpdateLocations(locations + LocationCodex(name = "NEW LOCATION"))
                        },
                        isPrimary = true
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (locations.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "No locations in codex. Add key settings or import from scene sluglines.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF334155),
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(locations, key = { it.id }) { loc ->
                    GlassCardItem(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (isCompactScreen) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedTextField(
                                        value = loc.sluglinePrefix,
                                        onValueChange = { newPrefix -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(sluglinePrefix = newPrefix) else it }) },
                                        modifier = Modifier.width(80.dp),
                                        singleLine = true,
                                        textStyle = MaterialTheme.typography.bodySmall.copy(
                                            color = if (isDark) LightGold else Color(0xFF991B1B),
                                            fontWeight = FontWeight.Bold
                                        ),
                                        label = { Text("Prefix", fontSize = 10.sp, color = if (isDark) LightGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    OutlinedTextField(
                                        value = loc.name,
                                        onValueChange = { newName -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(name = newName.uppercase()) else it }) },
                                        modifier = Modifier.weight(1f),
                                        singleLine = true,
                                        textStyle = MaterialTheme.typography.titleSmall.copy(
                                            color = if (isDark) ElectrumGold else Color(0xFF991B1B),
                                            fontWeight = FontWeight.Bold
                                        ),
                                        label = { Text("Location Name", fontSize = 10.sp, color = if (isDark) ElectrumGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                    )
                                    IconButton(onClick = { onUpdateLocations(locations.filter { it.id != loc.id }) }) {
                                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFEF5350))
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = loc.visualAtmosphere,
                                    onValueChange = { newAtmo -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(visualAtmosphere = newAtmo) else it }) },
                                    modifier = Modifier.fillMaxWidth(),
                                    textStyle = MaterialTheme.typography.bodySmall.copy(
                                        color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                        fontWeight = FontWeight.Medium
                                    ),
                                    placeholder = { Text("Visual Atmosphere & Sensory Details", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                                    label = { Text("Visual Atmosphere", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                                    maxLines = 3
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = loc.loreAndHazards,
                                    onValueChange = { newHazards -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(loreAndHazards = newHazards) else it }) },
                                    modifier = Modifier.fillMaxWidth(),
                                    textStyle = MaterialTheme.typography.bodySmall.copy(
                                        color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                        fontWeight = FontWeight.Medium
                                    ),
                                    placeholder = { Text("Lore, Faction Control & Physical Hazards", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                                    label = { Text("Lore & Hazards", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                                    maxLines = 3
                                )
                            }
                        } else {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        OutlinedTextField(
                                            value = loc.sluglinePrefix,
                                            onValueChange = { newPrefix -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(sluglinePrefix = newPrefix) else it }) },
                                            modifier = Modifier.width(90.dp),
                                            singleLine = true,
                                            textStyle = MaterialTheme.typography.bodySmall.copy(
                                                color = if (isDark) LightGold else Color(0xFF991B1B),
                                                fontWeight = FontWeight.Bold
                                            ),
                                            label = { Text("Prefix", fontSize = 10.sp, color = if (isDark) LightGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        OutlinedTextField(
                                            value = loc.name,
                                            onValueChange = { newName -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(name = newName.uppercase()) else it }) },
                                            modifier = Modifier.weight(1f),
                                            singleLine = true,
                                            textStyle = MaterialTheme.typography.titleSmall.copy(
                                                color = if (isDark) ElectrumGold else Color(0xFF991B1B),
                                                fontWeight = FontWeight.Bold
                                            ),
                                            label = { Text("Location Name", fontSize = 10.sp, color = if (isDark) ElectrumGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    IconButton(onClick = { onUpdateLocations(locations.filter { it.id != loc.id }) }) {
                                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFEF5350))
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    OutlinedTextField(
                                        value = loc.visualAtmosphere,
                                        onValueChange = { newAtmo -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(visualAtmosphere = newAtmo) else it }) },
                                        modifier = Modifier.weight(1f),
                                        textStyle = MaterialTheme.typography.bodySmall.copy(
                                            color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                            fontWeight = FontWeight.Medium
                                        ),
                                        placeholder = { Text("Visual Atmosphere & Sensory Details", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                                        label = { Text("Visual Atmosphere", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
                                    )
                                    OutlinedTextField(
                                        value = loc.loreAndHazards,
                                        onValueChange = { newHazards -> onUpdateLocations(locations.map { if (it.id == loc.id) loc.copy(loreAndHazards = newHazards) else it }) },
                                        modifier = Modifier.weight(1f),
                                        textStyle = MaterialTheme.typography.bodySmall.copy(
                                            color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                            fontWeight = FontWeight.Medium
                                        ),
                                        placeholder = { Text("Lore, Faction Control & Physical Hazards", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                                        label = { Text("Lore & Hazards", color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 4. BEATS & OUTLINE SECTION
// ==========================================
@Composable
private fun BeatsOutlineSection(
    beats: List<StoryBeat>,
    onUpdateBeats: (List<StoryBeat>) -> Unit,
    isCompactScreen: Boolean = false
) {
    val isDark = LocalSeshatDarkTheme.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isCompactScreen) "STORY BEATS (${beats.size})" else "INTERACTIVE STORY BEATS & SEQUENCE OUTLINE",
                style = MaterialTheme.typography.labelMedium.copy(
                    color = if (isDark) LightGold else Color(0xFF991B1B),
                    fontWeight = FontWeight.SemiBold
                )
            )

            GlassActionButton(
                text = "Add Beat",
                icon = { Icon(imageVector = Icons.Default.Add, contentDescription = "Add Beat", tint = Color.White, modifier = Modifier.size(15.dp)) },
                onClick = {
                    val defaultAct = if (beats.isEmpty()) "Act I" else beats.last().act
                    onUpdateBeats(beats + StoryBeat(act = defaultAct, title = "New Story Beat"))
                },
                isPrimary = true
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (beats.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "No beats yet. Click 'Add Beat' to outline key sequence moments.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = if (isDark) ScreenplayTextMuted else Color(0xFF334155),
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(beats, key = { it.id }) { beat ->
                    GlassCardItem(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (isCompactScreen) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedTextField(
                                        value = beat.act,
                                        onValueChange = { newAct -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(act = newAct) else it }) },
                                        modifier = Modifier.width(80.dp),
                                        singleLine = true,
                                        textStyle = MaterialTheme.typography.labelSmall.copy(
                                            color = if (isDark) LightGold else Color(0xFF991B1B),
                                            fontWeight = FontWeight.Bold
                                        ),
                                        label = { Text("Act", fontSize = 10.sp, color = if (isDark) LightGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    OutlinedTextField(
                                        value = beat.title,
                                        onValueChange = { newTitle -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(title = newTitle) else it }) },
                                        modifier = Modifier.weight(1f),
                                        singleLine = true,
                                        textStyle = MaterialTheme.typography.titleSmall.copy(
                                            color = if (isDark) ElectrumGold else Color(0xFF991B1B),
                                            fontWeight = FontWeight.Bold
                                        ),
                                        label = { Text("Beat Title", fontSize = 10.sp, color = if (isDark) ElectrumGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                    )
                                    IconButton(onClick = { onUpdateBeats(beats.filter { it.id != beat.id }) }) {
                                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete Beat", tint = Color(0xFFEF5350))
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = beat.dramaticShift,
                                    onValueChange = { newShift -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(dramaticShift = newShift) else it }) },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    placeholder = { Text("Dramatic Shift (e.g. + / -, Climax, Reversal)", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                                    label = { Text("Dramatic Shift / Polarity", fontSize = 10.sp, color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontWeight = FontWeight.Bold) }
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = beat.summary,
                                    onValueChange = { newSummary -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(summary = newSummary) else it }) },
                                    modifier = Modifier.fillMaxWidth(),
                                    textStyle = MaterialTheme.typography.bodySmall.copy(
                                        color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                        fontWeight = FontWeight.Medium
                                    ),
                                    placeholder = { Text("Beat Summary: What happens, who turns the scene, conflict escalation...", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) },
                                    label = { Text("Beat Summary", fontSize = 10.sp, color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontWeight = FontWeight.Bold) },
                                    maxLines = 3
                                )
                            }
                        } else {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        OutlinedTextField(
                                            value = beat.act,
                                            onValueChange = { newAct -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(act = newAct) else it }) },
                                            modifier = Modifier.width(100.dp),
                                            singleLine = true,
                                            textStyle = MaterialTheme.typography.labelSmall.copy(
                                                color = if (isDark) LightGold else Color(0xFF991B1B),
                                                fontWeight = FontWeight.Bold
                                            ),
                                            label = { Text("Act", fontSize = 10.sp, color = if (isDark) LightGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        OutlinedTextField(
                                            value = beat.title,
                                            onValueChange = { newTitle -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(title = newTitle) else it }) },
                                            modifier = Modifier.weight(1f),
                                            singleLine = true,
                                            textStyle = MaterialTheme.typography.titleSmall.copy(
                                                color = if (isDark) ElectrumGold else Color(0xFF991B1B),
                                                fontWeight = FontWeight.Bold
                                            ),
                                            label = { Text("Beat Title", fontSize = 10.sp, color = if (isDark) ElectrumGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) }
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        OutlinedTextField(
                                            value = beat.dramaticShift,
                                            onValueChange = { newShift -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(dramaticShift = newShift) else it }) },
                                            modifier = Modifier.width(120.dp),
                                            singleLine = true,
                                            textStyle = MaterialTheme.typography.labelSmall.copy(
                                                color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                                fontWeight = FontWeight.SemiBold
                                            ),
                                            label = { Text("Shift", fontSize = 10.sp, color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontWeight = FontWeight.Bold) },
                                            placeholder = { Text("Shift", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 11.sp) }
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    IconButton(onClick = { onUpdateBeats(beats.filter { it.id != beat.id }) }) {
                                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete Beat", tint = Color(0xFFEF5350))
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                OutlinedTextField(
                                    value = beat.summary,
                                    onValueChange = { newSummary -> onUpdateBeats(beats.map { if (it.id == beat.id) beat.copy(summary = newSummary) else it }) },
                                    modifier = Modifier.fillMaxWidth(),
                                    textStyle = MaterialTheme.typography.bodySmall.copy(
                                        color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                                        fontWeight = FontWeight.Medium
                                    ),
                                    placeholder = { Text("Beat Summary: What happens, who turns the scene, and how does conflict escalate?", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B), fontSize = 12.sp) },
                                    label = { Text("Beat Summary", fontSize = 10.sp, color = if (isDark) ScreenplayTextMuted else Color(0xFF334155), fontWeight = FontWeight.Bold) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SeriesHubFormatDropdown(
    currentFormat: String,
    options: List<String>,
    label: String,
    onSelectFormat: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val isDark = LocalSeshatDarkTheme.current

    Box(modifier = modifier) {
        OutlinedTextField(
            value = currentFormat,
            onValueChange = { onSelectFormat(it) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(label, color = if (isDark) LightGold else Color(0xFF991B1B), fontWeight = FontWeight.Bold) },
            placeholder = { Text("Select or type format...", color = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)) },
            singleLine = true,
            trailingIcon = {
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Select Format",
                        tint = if (expanded) ScribeStarNeonRed else (if (isDark) LightGold else Color(0xFF991B1B))
                    )
                }
            },
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                color = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A),
                fontWeight = FontWeight.Bold
            )
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(if (isDark) ObsidianSurface else Color(0xFFFFFFFF))
                .border(
                    1.dp,
                    if (isDark) ScribeStarNeonRed.copy(alpha = 0.5f) else Color(0xFFCBD5E1),
                    RoundedCornerShape(0.dp)
                )
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = if (option == currentFormat) FontWeight.Bold else FontWeight.Normal,
                                color = if (option == currentFormat) {
                                    ScribeStarNeonRed
                                } else if (isDark) {
                                    Color(0xFFF1F5F9)
                                } else {
                                    Color(0xFF0F172A)
                                }
                            )
                        )
                    },
                    onClick = {
                        expanded = false
                        if (option != "Custom / Other...") {
                            onSelectFormat(option)
                        }
                    }
                )
            }
        }
    }
}

// ==========================================
// 5. SERIES & UNIVERSE HUB SECTION
// ==========================================
@Composable
private fun SeriesHubSection(
    descriptor: SeriesHubDescriptor,
    tvConfig: TvSeriesBibleConfig,
    onUpdateTvConfig: (TvSeriesBibleConfig) -> Unit,
    characterCount: Int = 0,
    locationCount: Int = 0,
    beatCount: Int = 0,
    tvSeriesProject: com.seshat.writer.tv.TvSeriesProject? = null,
    blendedUniverseProject: com.seshat.writer.universe.BlendedUniverseProject? = null,
    onSelectBlendedAssignment: ((Int) -> Unit)? = null,
    onAddBlendedAssignment: ((String, ProjectFormat, ScreenplayType) -> Unit)? = null,
    onSelectTvEpisode: ((Int) -> Unit)? = null,
    onAddTvEpisode: ((String, String) -> Unit)? = null,
    firstDraftState: FirstDraftState = FirstDraftState(isFirstDraftMode = false, stage = FirstDraftStage.STUDIO_UNLOCKED),
    isCompactScreen: Boolean = false
) {
    val isDark = LocalSeshatDarkTheme.current
    val scroll = rememberScrollState()
    val maxArcWords = firstDraftState.maxWordsTvSeasonArc()
    var newBranchTitle by remember { mutableStateOf("") }
    var newBranchFormat by remember { mutableStateOf(ProjectFormat.SCREENPLAY) }
    var showAddBranchRow by remember { mutableStateOf(false) }
    var selectedInstallmentIndex by remember { mutableStateOf(0) }

    val goldAccent = if (isDark) ElectrumGold else Color(0xFF991B1B)
    val subGoldAccent = if (isDark) LightGold else Color(0xFF991B1B)
    val cardInsetBg = if (isDark) ObsidianBlack else Color(0xFFF8FAFC)
    val cardInsetBorder = if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)
    val primaryTextColor = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A)
    val mutedTextColor = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        // 1. Header Callout + Unified Master Lore Strip
        GlassCardItem(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (blendedUniverseProject != null) "🪐 BLENDED UNIVERSE & PROJECT TREE" else "${descriptor.icon} ${descriptor.headerTitle}",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontFamily = MainAppFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = goldAccent
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(color = ScribeStarNeonRed, shape = RoundedCornerShape(0.dp)) {
                            Text(
                                text = "UNIVERSE TREE",
                                style = MaterialTheme.typography.labelSmall.copy(color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold),
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = if (blendedUniverseProject != null) {
                        "Unified Master Lore Document branching into Film, TV, Novel, Comic Book, and Stage Play assignments."
                    } else {
                        descriptor.description
                    },
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = if (isDark) Color(0xFFCBD5E1) else Color(0xFF334155),
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Medium
                    )
                )

                // Unified Master Lore Inheritance Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(cardInsetBg, RoundedCornerShape(0.dp))
                        .border(1.dp, goldAccent.copy(alpha = 0.35f), RoundedCornerShape(0.dp))
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.horizontalScroll(rememberScrollState()).weight(1f)
                    ) {
                        Text(
                            text = "MASTER LORE:",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = goldAccent,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                        MasterLoreChip("🎭 Characters: $characterCount", isDark)
                        MasterLoreChip("🔍 Locations: $locationCount", isDark)
                        MasterLoreChip("📖 Lore Pillars: 4", isDark)
                        MasterLoreChip("📌 Beats: $beatCount", isDark)
                    }
                    if (!isCompactScreen) {
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Edit Lore once → Every branch stays in continuity",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = mutedTextColor,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 2. Interactive Universe / Series Project Branch Tree
        GlassCardItem(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val rootTitle = blendedUniverseProject?.title
                        ?: tvSeriesProject?.title
                        ?: tvConfig.seriesTitle.ifBlank { "MASTER STORY UNIVERSE" }
                    Text(
                        text = "🌳 ROOT: ${rootTitle.uppercase()}",
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = goldAccent,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Surface(
                        color = if (showAddBranchRow) ObsidianSurfaceVariant else ElectrumGold,
                        shape = RoundedCornerShape(0.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(0.dp))
                            .clickable { showAddBranchRow = !showAddBranchRow }
                    ) {
                        Text(
                            text = if (showAddBranchRow) "Cancel" else "+ Add Branch",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (showAddBranchRow) Color.White else Color.Black,
                                fontWeight = FontWeight.Bold
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                if (showAddBranchRow) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(cardInsetBg, RoundedCornerShape(0.dp))
                            .border(1.dp, ElectrumGold.copy(alpha = 0.5f), RoundedCornerShape(0.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (blendedUniverseProject != null) {
                            Row(
                                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf(
                                    "🎬 Film" to ProjectFormat.SCREENPLAY,
                                    "📺 TV" to ProjectFormat.TV_SERIES,
                                    "📖 Novel" to ProjectFormat.NOVEL,
                                    "💥 Comic" to ProjectFormat.COMIC_BOOK,
                                    "🎭 Stage" to ProjectFormat.STAGE_PLAY
                                ).forEach { (label, fmt) ->
                                    val selected = newBranchFormat == fmt
                                    Surface(
                                        color = if (selected) ElectrumGold.copy(alpha = 0.2f) else ObsidianSurface,
                                        shape = RoundedCornerShape(0.dp),
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(0.dp))
                                            .clickable { newBranchFormat = fmt }
                                            .border(1.dp, if (selected) ElectrumGold else ObsidianSurfaceVariant, RoundedCornerShape(0.dp))
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = if (selected) ElectrumGold else ScreenplayTextMuted,
                                                fontWeight = FontWeight.Bold
                                            ),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = newBranchTitle,
                                onValueChange = { newBranchTitle = it },
                                placeholder = { Text("New branch / installment title...", color = mutedTextColor, fontSize = 11.sp) },
                                singleLine = true,
                                textStyle = MaterialTheme.typography.bodySmall.copy(color = primaryTextColor),
                                modifier = Modifier.weight(1f)
                            )
                            Button(
                                onClick = {
                                    val titleToAdd = newBranchTitle.trim().ifBlank { "New Branch" }
                                    when {
                                        blendedUniverseProject != null && onAddBlendedAssignment != null -> {
                                            val sType = if (newBranchFormat == ProjectFormat.TV_SERIES) ScreenplayType.TV_HOUR_DRAMA else ScreenplayType.FEATURE
                                            onAddBlendedAssignment(titleToAdd, newBranchFormat, sType)
                                        }
                                        tvSeriesProject != null && onAddTvEpisode != null -> {
                                            val nextNum = "${100 + tvSeriesProject.episodes.size + 1}"
                                            onAddTvEpisode(nextNum, titleToAdd)
                                        }
                                        else -> {
                                            val nextNum = tvConfig.episodes.size + 1
                                            onUpdateTvConfig(
                                                tvConfig.copy(
                                                    isTvSeries = true,
                                                    episodes = tvConfig.episodes + TvEpisodeOutline(episodeNumber = nextNum, title = titleToAdd)
                                                )
                                            )
                                            selectedInstallmentIndex = nextNum - 1
                                        }
                                    }
                                    newBranchTitle = ""
                                    showAddBranchRow = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = ElectrumGold, contentColor = Color.Black),
                                shape = RoundedCornerShape(0.dp)
                            ) {
                                Text("Create", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Render Connected Tree Nodes
                val branchRows: List<Triple<String, String, Boolean>> = when {
                    blendedUniverseProject != null -> blendedUniverseProject.assignments.mapIndexed { idx, a ->
                        Triple(
                            "${a.mediumBadge()} • ${a.title}",
                            if (a.format == ProjectFormat.NOVEL) "${a.novelManuscript.chapters.size} chapters" else "${a.blocks.size} blocks",
                            idx == blendedUniverseProject.activeAssignmentIndex
                        )
                    }
                    tvSeriesProject != null -> tvSeriesProject.episodes.mapIndexed { idx, ep ->
                        Triple(
                            "📺 EP ${ep.episodeNumber}: ${ep.title}",
                            "${ep.sceneCount} scenes • ${ep.pageCount} pp",
                            idx == tvSeriesProject.activeEpisodeIndex
                        )
                    }
                    else -> tvConfig.episodes.mapIndexed { idx, ep ->
                        Triple(
                            "${descriptor.icon} ${descriptor.itemPrefix} ${ep.episodeNumber}: ${ep.title.ifBlank { "Untitled" }}",
                            ep.status,
                            idx == selectedInstallmentIndex.coerceIn(0, (tvConfig.episodes.size - 1).coerceAtLeast(0))
                        )
                    }
                }

                if (branchRows.isEmpty()) {
                    Text(
                        text = "No branches yet — click '+ Add Branch' to add a Film, Episode, Book, or Spin-off under this Universe.",
                        style = MaterialTheme.typography.bodySmall.copy(color = mutedTextColor)
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                        branchRows.forEachIndexed { idx, (branchTitle, branchMeta, isActiveBranch) ->
                            val isLast = idx == branchRows.lastIndex
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Min),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Continuous Tree Trunk + Horizontal Arm Connector
                                Box(
                                    modifier = Modifier
                                        .width(26.dp)
                                        .fillMaxHeight()
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(start = 8.dp)
                                            .width(1.5.dp)
                                            .fillMaxHeight(if (isLast) 0.5f else 1f)
                                            .align(Alignment.TopStart)
                                            .background(ElectrumGold.copy(alpha = 0.6f))
                                    )
                                    Box(
                                        modifier = Modifier
                                            .padding(start = 8.dp)
                                            .fillMaxWidth()
                                            .height(1.5.dp)
                                            .align(Alignment.CenterStart)
                                            .background(ElectrumGold.copy(alpha = 0.6f))
                                    )
                                }

                                Surface(
                                    color = if (isActiveBranch) ElectrumGold.copy(alpha = 0.14f) else cardInsetBg,
                                    shape = RoundedCornerShape(0.dp),
                                    border = BorderStroke(
                                        width = if (isActiveBranch) 1.5.dp else 1.dp,
                                        color = if (isActiveBranch) ElectrumGold else cardInsetBorder
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(vertical = 3.dp)
                                        .clickable {
                                            when {
                                                blendedUniverseProject != null && onSelectBlendedAssignment != null -> onSelectBlendedAssignment(idx)
                                                tvSeriesProject != null && onSelectTvEpisode != null -> onSelectTvEpisode(idx)
                                                else -> selectedInstallmentIndex = idx
                                            }
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = branchTitle,
                                                style = MaterialTheme.typography.labelMedium.copy(
                                                    color = if (isActiveBranch) goldAccent else primaryTextColor,
                                                    fontWeight = FontWeight.Bold
                                                ),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f, fill = false)
                                            )
                                            if (branchMeta.isNotBlank()) {
                                                Text(
                                                    text = "• $branchMeta",
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        color = mutedTextColor,
                                                        fontSize = 10.sp
                                                    ),
                                                    maxLines = 1
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.width(8.dp))

                                        val actionText = when {
                                            isActiveBranch -> "Active ✓"
                                            blendedUniverseProject != null || tvSeriesProject != null -> "Open →"
                                            else -> "Focus →"
                                        }
                                        Surface(
                                            color = if (isActiveBranch) ElectrumGold else ObsidianSurface,
                                            shape = RoundedCornerShape(0.dp),
                                            border = BorderStroke(1.dp, if (isActiveBranch) ElectrumGold else cardInsetBorder)
                                        ) {
                                            Text(
                                                text = actionText,
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    color = if (isActiveBranch) Color.Black else primaryTextColor,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 10.sp
                                                ),
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 3. Series Metadata & Cinematic Universe Arc (2-Column Glass Card on Desktop)
        GlassCardItem(modifier = Modifier.fillMaxWidth()) {
            if (isCompactScreen) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = tvConfig.seriesTitle,
                        onValueChange = { onUpdateTvConfig(tvConfig.copy(seriesTitle = it, isTvSeries = true)) },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(descriptor.seriesTitleLabel, color = subGoldAccent, fontWeight = FontWeight.Bold) },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                            color = goldAccent,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    SeriesHubFormatDropdown(
                        currentFormat = tvConfig.format,
                        options = descriptor.formatOptions,
                        label = descriptor.formatLabel,
                        onSelectFormat = { onUpdateTvConfig(tvConfig.copy(format = it)) },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = tvConfig.seasonalArcSummary,
                        onValueChange = {
                            val clipped = if (firstDraftState.isArcadeLocked) {
                                FirstDraftTextMetrics.clipToWordLimit(it, maxArcWords)
                            } else it
                            onUpdateTvConfig(tvConfig.copy(seasonalArcSummary = clipped))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            val arcWords = FirstDraftTextMetrics.countWords(tvConfig.seasonalArcSummary)
                            val suffix = if (firstDraftState.isArcadeLocked) " ($arcWords/$maxArcWords words)" else ""
                            Text(descriptor.arcLabel + suffix, color = subGoldAccent, fontWeight = FontWeight.Bold)
                        },
                        placeholder = { Text(descriptor.arcPlaceholder, color = mutedTextColor) },
                        minLines = 3,
                        textStyle = MaterialTheme.typography.bodySmall.copy(
                            color = primaryTextColor,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(0.45f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = tvConfig.seriesTitle,
                            onValueChange = { onUpdateTvConfig(tvConfig.copy(seriesTitle = it, isTvSeries = true)) },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text(descriptor.seriesTitleLabel, color = subGoldAccent, fontWeight = FontWeight.Bold) },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(
                                color = goldAccent,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        SeriesHubFormatDropdown(
                            currentFormat = tvConfig.format,
                            options = descriptor.formatOptions,
                            label = descriptor.formatLabel,
                            onSelectFormat = { onUpdateTvConfig(tvConfig.copy(format = it)) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    OutlinedTextField(
                        value = tvConfig.seasonalArcSummary,
                        onValueChange = {
                            val clipped = if (firstDraftState.isArcadeLocked) {
                                FirstDraftTextMetrics.clipToWordLimit(it, maxArcWords)
                            } else it
                            onUpdateTvConfig(tvConfig.copy(seasonalArcSummary = clipped))
                        },
                        modifier = Modifier.weight(0.55f),
                        label = {
                            val arcWords = FirstDraftTextMetrics.countWords(tvConfig.seasonalArcSummary)
                            val suffix = if (firstDraftState.isArcadeLocked) " ($arcWords/$maxArcWords words)" else ""
                            Text(descriptor.arcLabel + suffix, color = subGoldAccent, fontWeight = FontWeight.Bold)
                        },
                        placeholder = { Text(descriptor.arcPlaceholder, color = mutedTextColor) },
                        minLines = 4,
                        textStyle = MaterialTheme.typography.bodySmall.copy(
                            color = primaryTextColor,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 4. Films & Installments Beat Board
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${descriptor.itemsSectionTitle} (${tvConfig.episodes.size})",
                style = MaterialTheme.typography.titleSmall.copy(
                    color = goldAccent,
                    fontWeight = FontWeight.Bold
                )
            )

            GlassActionButton(
                text = "+ ${descriptor.addItemButtonLabel}",
                icon = { Icon(imageVector = Icons.Default.Add, contentDescription = descriptor.addItemButtonLabel, tint = Color.White, modifier = Modifier.size(15.dp)) },
                onClick = {
                    val nextNum = tvConfig.episodes.size + 1
                    val newTitle = when {
                        descriptor.itemPrefix == "VOL." -> "Volume $nextNum"
                        descriptor.itemPrefix == "FILM" -> "Part $nextNum"
                        descriptor.itemPrefix == "ACT" -> "Act $nextNum"
                        descriptor.itemPrefix == "ISSUE" -> "Issue #$nextNum"
                        else -> "Episode $nextNum"
                    }
                    val newEp = TvEpisodeOutline(episodeNumber = nextNum, title = newTitle)
                    onUpdateTvConfig(tvConfig.copy(episodes = tvConfig.episodes + newEp))
                },
                isPrimary = true
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        val statusCycle = listOf("Outline", "Drafting", "In Production", "Locked")

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            tvConfig.episodes.forEachIndexed { index, ep ->
                val isFocused = index == selectedInstallmentIndex
                GlassCardItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (isFocused && blendedUniverseProject == null && tvSeriesProject == null) {
                                Modifier.border(1.dp, ElectrumGold.copy(alpha = 0.7f), RoundedCornerShape(0.dp))
                            } else Modifier
                        )
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        // Clean Card Header: FILM N: [Inline Editable Title] [Status Pill] [Delete]
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "${descriptor.itemPrefix} ${ep.episodeNumber}:",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        color = goldAccent,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                BasicTextField(
                                    value = ep.title,
                                    onValueChange = { newTitle ->
                                        val updated = tvConfig.episodes.toMutableList()
                                        updated[index] = ep.copy(title = newTitle)
                                        onUpdateTvConfig(tvConfig.copy(episodes = updated))
                                    },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.titleSmall.copy(
                                        color = primaryTextColor,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    cursorBrush = SolidColor(goldAccent),
                                    modifier = Modifier.weight(1f),
                                    decorationBox = { inner ->
                                        if (ep.title.isEmpty()) {
                                            Text(
                                                text = descriptor.itemTitleLabel,
                                                style = MaterialTheme.typography.titleSmall.copy(color = mutedTextColor)
                                            )
                                        }
                                        inner()
                                    }
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            // Clickable Status Pill (cycles Outline -> Drafting -> In Production -> Locked)
                            Surface(
                                color = if (ep.status.equals("Locked", ignoreCase = true)) ElectrumGold.copy(alpha = 0.2f) else cardInsetBg,
                                shape = RoundedCornerShape(0.dp),
                                border = BorderStroke(1.dp, if (ep.status.equals("Locked", ignoreCase = true)) ElectrumGold else cardInsetBorder),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(0.dp))
                                    .clickable {
                                        val nextIdx = (statusCycle.indexOfFirst { it.equals(ep.status, ignoreCase = true) } + 1) % statusCycle.size
                                        val updated = tvConfig.episodes.toMutableList()
                                        updated[index] = ep.copy(status = statusCycle[nextIdx])
                                        onUpdateTvConfig(tvConfig.copy(episodes = updated))
                                    }
                            ) {
                                Text(
                                    text = ep.status.ifBlank { "Outline" },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (ep.status.equals("Locked", ignoreCase = true)) goldAccent else primaryTextColor,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            if (tvConfig.episodes.size > 1) {
                                IconButton(
                                    onClick = {
                                        val updated = tvConfig.episodes.filterIndexed { i, _ -> i != index }
                                        onUpdateTvConfig(tvConfig.copy(episodes = updated))
                                    },
                                    modifier = Modifier.size(30.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFEF5350), modifier = Modifier.size(16.dp))
                                }
                            }
                        }

                        // Dual Inset Plot & Franchise Thread Boxes
                        if (isCompactScreen) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                InsetPlotEditor(
                                    label = descriptor.itemStoryALabel,
                                    value = ep.aStory,
                                    placeholder = "Primary narrative focus...",
                                    onValueChange = { newA ->
                                        val updated = tvConfig.episodes.toMutableList()
                                        updated[index] = ep.copy(aStory = newA)
                                        onUpdateTvConfig(tvConfig.copy(episodes = updated))
                                    },
                                    isDark = isDark
                                )
                                InsetPlotEditor(
                                    label = descriptor.itemStoryBLabel,
                                    value = ep.bStory,
                                    placeholder = "Connective tissue, post-credits, or franchise thread...",
                                    onValueChange = { newB ->
                                        val updated = tvConfig.episodes.toMutableList()
                                        updated[index] = ep.copy(bStory = newB)
                                        onUpdateTvConfig(tvConfig.copy(episodes = updated))
                                    },
                                    isDark = isDark
                                )
                            }
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                InsetPlotEditor(
                                    label = descriptor.itemStoryALabel,
                                    value = ep.aStory,
                                    placeholder = "Primary narrative focus...",
                                    onValueChange = { newA ->
                                        val updated = tvConfig.episodes.toMutableList()
                                        updated[index] = ep.copy(aStory = newA)
                                        onUpdateTvConfig(tvConfig.copy(episodes = updated))
                                    },
                                    isDark = isDark,
                                    modifier = Modifier.weight(1f).fillMaxHeight()
                                )
                                InsetPlotEditor(
                                    label = descriptor.itemStoryBLabel,
                                    value = ep.bStory,
                                    placeholder = "Connective tissue, post-credits, or franchise thread...",
                                    onValueChange = { newB ->
                                        val updated = tvConfig.episodes.toMutableList()
                                        updated[index] = ep.copy(bStory = newB)
                                        onUpdateTvConfig(tvConfig.copy(episodes = updated))
                                    },
                                    isDark = isDark,
                                    modifier = Modifier.weight(1f).fillMaxHeight()
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MasterLoreChip(label: String, isDark: Boolean) {
    Surface(
        color = if (isDark) ObsidianSurface else Color.White,
        shape = RoundedCornerShape(0.dp),
        border = BorderStroke(1.dp, if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1E293B),
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun InsetPlotEditor(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    val bg = if (isDark) ObsidianBlack else Color(0xFFF8FAFC)
    val border = if (isDark) ObsidianSurfaceVariant else Color(0xFFCBD5E1)
    val textColor = if (isDark) Color(0xFFE2E8F0) else Color(0xFF0F172A)
    val mutedColor = if (isDark) ScreenplayTextMuted else Color(0xFF64748B)
    val labelColor = if (isDark) Color(0xFFF8FAFC) else Color(0xFF991B1B)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(bg, RoundedCornerShape(0.dp))
            .border(1.dp, border, RoundedCornerShape(0.dp))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = labelColor,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp
            )
        )
        var tfv by remember { mutableStateOf(TextFieldValue(text = value, selection = TextRange(value.length))) }
        var layoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }
        LaunchedEffect(value) {
            if (tfv.text != value) {
                tfv = tfv.copy(text = value, selection = TextRange(value.length))
            }
        }
        BasicTextField(
            value = tfv,
            onValueChange = { updated ->
                tfv = updated
                if (updated.text != value) onValueChange(updated.text)
            },
            onTextLayout = { layoutResult = it },
            textStyle = MaterialTheme.typography.bodySmall.copy(
                color = textColor,
                fontWeight = FontWeight.Normal,
                lineHeight = 16.sp
            ),
            cursorBrush = SolidColor(if (isDark) ElectrumGold else Color(0xFF991B1B)),
            modifier = Modifier
                .fillMaxWidth()
                .doubleClickWordSelect(
                    key = label,
                    getText = { tfv.text },
                    getTextLayoutResult = { layoutResult },
                    onSelectRange = { range -> tfv = tfv.copy(selection = range) }
                ),
            decorationBox = { inner ->
                if (tfv.text.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodySmall.copy(color = mutedColor, fontSize = 11.sp)
                    )
                }
                inner()
            }
        )
    }
}
