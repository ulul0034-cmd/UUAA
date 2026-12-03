package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.FilterCriteria
import com.example.data.model.FitnessLevel
import com.example.data.model.RecommendedProgram
import com.example.data.model.SpaceCategory
import com.example.ui.components.CircularSportGoalDial
import com.example.ui.components.GlassNeumorphicCard
import com.example.ui.components.NeumorphicStepperButton
import com.example.ui.components.SportyTogglePill
import com.example.ui.components.formatRupiah
import com.example.ui.theme.ElectricCyanGlow
import com.example.ui.theme.ElectricPulseBlue
import com.example.ui.theme.GlassCardElevated
import com.example.ui.theme.GlassCardSurface
import com.example.ui.theme.GlassHighlightBorder
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.Sdg1Crimson
import com.example.ui.theme.Sdg3Emerald
import com.example.ui.theme.SoftCreamText
import com.example.ui.theme.VitalityAmber
import com.example.ui.viewmodel.RekreAktifUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    uiState: RekreAktifUiState,
    filterCriteria: FilterCriteria,
    recommendations: List<RecommendedProgram>,
    onSelectSpace: (SpaceCategory?) -> Unit,
    onSelectLevel: (FitnessLevel?) -> Unit,
    onSelectMaxDuration: (Int?) -> Unit,
    onToggleLowImpactOnly: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onClearFilters: () -> Unit,
    onAdjustDailyTarget: (Int) -> Unit,
    onUpdateDisplayName: (String) -> Unit,
    onOpenProgram: (String) -> Unit,
    onQuickStartExpress: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showNameDialog by remember { mutableStateOf(false) }
    val heroScrimBrush = remember {
        Brush.horizontalGradient(
            colors = listOf(
                ObsidianCanvas.copy(alpha = 0.94f),
                ObsidianCanvas.copy(alpha = 0.72f),
                ObsidianCanvas.copy(alpha = 0.35f)
            )
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Greeting Header
            item(key = "header", contentType = "header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Halo, ${uiState.userGoal.userDisplayName}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = SoftCreamText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            IconButton(
                                onClick = { showNameDialog = true },
                                modifier = Modifier.testTag("edit_name_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Ubah nama panggilan",
                                    tint = MutedSlateText,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Text(
                            text = "Olahraga Rekreasi Inklusif • SDG 1 & SDG 3",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedSlateText
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Sdg1Crimson.copy(alpha = 0.22f),
                        border = BorderStroke(1.dp, Sdg1Crimson.copy(alpha = 0.65f))
                    ) {
                        Text(
                            text = "Rp0 Tanpa Alat",
                            style = MaterialTheme.typography.labelLarge,
                            color = SoftCreamText,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Hero Sport Banner with Optimized Pre-scaled Artwork
            item(key = "hero_banner", contentType = "hero") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(186.dp),
                    shape = RoundedCornerShape(26.dp),
                    border = BorderStroke(1.dp, GlassHighlightBorder),
                    shadowElevation = 0.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_sport_1796295480842),
                            contentDescription = stringResource(id = R.string.cd_app_hero),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(heroScrimBrush)
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = ElectricPulseBlue.copy(alpha = 0.25f),
                                border = BorderStroke(1.dp, ElectricCyanGlow.copy(alpha = 0.6f))
                            ) {
                                Text(
                                    text = "100% OFFLINE • HEMAT KUOTA",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricCyanGlow,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            Column {
                                Text(
                                    text = "Gerak Sehat untuk Semua Kalangan",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = SoftCreamText
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Program aktivitas fisik sederhana di kamar, teras, atau taman kota.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MutedSlateText,
                                    maxLines = 2
                                )
                            }

                            Button(
                                onClick = onQuickStartExpress,
                                modifier = Modifier.testTag("quick_start_express_button"),
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ElectricPulseBlue,
                                    contentColor = SoftCreamText
                                ),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Bolt,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Mulai Cepat 5 Menit",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            // Bento Dashboard Row
            item(key = "bento_dashboard", contentType = "bento") {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val isWide = maxWidth >= 520.dp
                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            DailyGoalDialCard(
                                completedMinutes = uiState.todayActiveMinutes,
                                targetMinutes = uiState.userGoal.dailyTargetMinutes,
                                onAdjustTarget = onAdjustDailyTarget,
                                modifier = Modifier.weight(1.15f)
                            )
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                SavingsMiniBentoCard(totalSavedIdr = uiState.totalCostSavedIdr)
                                StreakMiniBentoCard(
                                    streakDays = uiState.activeStreakDays,
                                    totalSessions = uiState.activityLogs.size
                                )
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            DailyGoalDialCard(
                                completedMinutes = uiState.todayActiveMinutes,
                                targetMinutes = uiState.userGoal.dailyTargetMinutes,
                                onAdjustTarget = onAdjustDailyTarget,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                SavingsMiniBentoCard(
                                    totalSavedIdr = uiState.totalCostSavedIdr,
                                    modifier = Modifier.weight(1f)
                                )
                                StreakMiniBentoCard(
                                    streakDays = uiState.activeStreakDays,
                                    totalSessions = uiState.activityLogs.size,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Smart Zero-Cost Recommender Controls
            item(key = "recommender_filters", contentType = "filters") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Rekomendasi Aktivitas Fisik",
                                style = MaterialTheme.typography.headlineMedium,
                                color = SoftCreamText
                            )
                            Text(
                                text = "Pilih ruang, intensitas, dan durasi yang sesuai kondisimu",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedSlateText
                            )
                        }
                        if (filterCriteria.selectedSpace != null ||
                            filterCriteria.selectedLevel != null ||
                            filterCriteria.lowImpactOnly ||
                            filterCriteria.maxDurationMinutes != null ||
                            filterCriteria.searchQuery.isNotEmpty()
                        ) {
                            TextButton(
                                onClick = onClearFilters,
                                modifier = Modifier.testTag("clear_filters_button")
                            ) {
                                Text("Reset", color = ElectricCyanGlow)
                            }
                        }
                    }

                    OutlinedTextField(
                        value = filterCriteria.searchQuery,
                        onValueChange = onSearchQueryChange,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_program_input"),
                        placeholder = {
                            Text(
                                "Cari gerakan (contoh: Squat, Wall Push-Up, Lansia)...",
                                color = MutedSlateText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Cari aktivitas",
                                tint = ElectricCyanGlow
                            )
                        },
                        trailingIcon = {
                            if (filterCriteria.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchQueryChange("") }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Hapus pencarian",
                                        tint = MutedSlateText
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = GlassCardElevated,
                            unfocusedContainerColor = GlassCardSurface,
                            focusedBorderColor = ElectricPulseBlue,
                            unfocusedBorderColor = GlassHighlightBorder,
                            focusedTextColor = SoftCreamText,
                            unfocusedTextColor = SoftCreamText
                        )
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item(key = "space_all") {
                            SportyTogglePill(
                                label = "Semua Ruang",
                                selected = filterCriteria.selectedSpace == null,
                                onClick = { onSelectSpace(null) },
                                modifier = Modifier.testTag("filter_space_all")
                            )
                        }
                        items(SpaceCategory.entries, key = { it.name }) { space ->
                            SportyTogglePill(
                                label = space.label,
                                selected = filterCriteria.selectedSpace == space,
                                onClick = { onSelectSpace(space) },
                                modifier = Modifier.testTag("filter_space_${space.name.lowercase()}")
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SportyTogglePill(
                            label = "Ramah Sendi (Low-Impact)",
                            selected = filterCriteria.lowImpactOnly,
                            onClick = onToggleLowImpactOnly,
                            leadingIcon = Icons.Default.AccessibilityNew,
                            accentColor = Sdg3Emerald,
                            modifier = Modifier.testTag("filter_low_impact")
                        )
                        SportyTogglePill(
                            label = "≤ 10 Menit",
                            selected = filterCriteria.maxDurationMinutes == 10,
                            onClick = { onSelectMaxDuration(10) },
                            leadingIcon = Icons.Default.Timer,
                            accentColor = VitalityAmber,
                            modifier = Modifier.testTag("filter_duration_10")
                        )
                        SportyTogglePill(
                            label = "Beginner",
                            selected = filterCriteria.selectedLevel == FitnessLevel.BEGINNER,
                            onClick = { onSelectLevel(FitnessLevel.BEGINNER) },
                            modifier = Modifier.testTag("filter_level_beginner")
                        )
                    }
                }
            }

            if (recommendations.isEmpty()) {
                item(key = "empty_recommendations", contentType = "empty") {
                    GlassNeumorphicCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.DirectionsRun,
                                contentDescription = null,
                                tint = ElectricCyanGlow,
                                modifier = Modifier.size(38.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Belum ada program yang pas dengan filter",
                                style = MaterialTheme.typography.titleMedium,
                                color = SoftCreamText
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Ketuk Reset Filter untuk melihat seluruh program olahraga gratis.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedSlateText
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            TextButton(onClick = onClearFilters) {
                                Text("Reset Filter", color = ElectricCyanGlow)
                            }
                        }
                    }
                }
            } else {
                items(
                    items = recommendations,
                    key = { it.program.id },
                    contentType = { "program_card" }
                ) { rec ->
                    val openClick = remember(rec.program.id) { { onOpenProgram(rec.program.id) } }
                    RecommendedProgramCard(
                        recommendation = rec,
                        onClick = openClick
                    )
                }
            }
        }
    }

    if (showNameDialog) {
        var draftName by remember { mutableStateOf(uiState.userGoal.userDisplayName) }
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            containerColor = GlassCardElevated,
            titleContentColor = SoftCreamText,
            textContentColor = MutedSlateText,
            title = { Text("Ubah Nama Panggilan") },
            text = {
                OutlinedTextField(
                    value = draftName,
                    onValueChange = { draftName = it },
                    singleLine = true,
                    label = { Text("Nama Anda") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricPulseBlue,
                        unfocusedBorderColor = GlassHighlightBorder,
                        focusedTextColor = SoftCreamText,
                        unfocusedTextColor = SoftCreamText
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateDisplayName(draftName)
                        showNameDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricPulseBlue)
                ) {
                    Text("Simpan", color = SoftCreamText)
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) {
                    Text("Batal", color = MutedSlateText)
                }
            }
        )
    }
}

@Composable
private fun DailyGoalDialCard(
    completedMinutes: Int,
    targetMinutes: Int,
    onAdjustTarget: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    GlassNeumorphicCard(
        modifier = modifier,
        elevated = true,
        accentGlow = ElectricPulseBlue
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Target Gerak Harian",
                    style = MaterialTheme.typography.titleMedium,
                    color = SoftCreamText
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Sdg3Emerald.copy(alpha = 0.22f)
                ) {
                    Text(
                        text = "SDG 3",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF8BE274),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NeumorphicStepperButton(
                    icon = Icons.Default.Remove,
                    contentDescription = "Kurangi target harian 5 menit",
                    onClick = { onAdjustTarget(-5) },
                    modifier = Modifier.testTag("decrease_target_button")
                )

                CircularSportGoalDial(
                    completedMinutes = completedMinutes,
                    targetMinutes = targetMinutes,
                    dialSize = 154.dp
                )

                NeumorphicStepperButton(
                    icon = Icons.Default.Add,
                    contentDescription = "Tambah target harian 5 menit",
                    onClick = { onAdjustTarget(5) },
                    modifier = Modifier.testTag("increase_target_button")
                )
            }
        }
    }
}

@Composable
private fun SavingsMiniBentoCard(
    totalSavedIdr: Int,
    modifier: Modifier = Modifier
) {
    GlassNeumorphicCard(
        modifier = modifier,
        contentPadding = PaddingValues(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Sdg1Crimson.copy(alpha = 0.22f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Savings,
                    contentDescription = null,
                    tint = Color(0xFFFF7A8A),
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Hemat Biaya",
                style = MaterialTheme.typography.labelMedium,
                color = MutedSlateText
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = formatRupiah(totalSavedIdr),
            style = MaterialTheme.typography.titleLarge,
            color = SoftCreamText,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "vs gym / alat berbayar",
            style = MaterialTheme.typography.labelSmall,
            color = MutedSlateText
        )
    }
}

@Composable
private fun StreakMiniBentoCard(
    streakDays: Int,
    totalSessions: Int,
    modifier: Modifier = Modifier
) {
    GlassNeumorphicCard(
        modifier = modifier,
        contentPadding = PaddingValues(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(VitalityAmber.copy(alpha = 0.22f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.LocalFireDepartment,
                    contentDescription = null,
                    tint = VitalityAmber,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Konsistensi",
                style = MaterialTheme.typography.labelMedium,
                color = MutedSlateText
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "$streakDays Hari Streak",
            style = MaterialTheme.typography.titleLarge,
            color = SoftCreamText,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Text(
            text = "$totalSessions sesi tersimpan lokal",
            style = MaterialTheme.typography.labelSmall,
            color = MutedSlateText
        )
    }
}

@Composable
private fun RecommendedProgramCard(
    recommendation: RecommendedProgram,
    onClick: () -> Unit
) {
    val program = recommendation.program
    GlassNeumorphicCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("program_card_${program.id}"),
        onClick = onClick,
        accentGlow = if (recommendation.matchScore >= 85) ElectricPulseBlue else null
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = ElectricPulseBlue.copy(alpha = 0.2f),
                border = BorderStroke(1.dp, ElectricCyanGlow.copy(alpha = 0.55f))
            ) {
                Text(
                    text = "${recommendation.matchScore}% Cocok • ${program.spaceCategory.label}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ElectricCyanGlow,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Text(
                text = "${program.durationMinutes} mnt • ${program.fitnessLevel.label}",
                style = MaterialTheme.typography.labelMedium,
                color = VitalityAmber
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = program.title,
            style = MaterialTheme.typography.titleLarge,
            color = SoftCreamText
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = program.tagline,
            style = MaterialTheme.typography.bodyMedium,
            color = MutedSlateText,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Single-row badge strip avoids multi-pass FlowRow measurement inside LazyColumn
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            program.inclusivityBadges.take(3).forEach { badge ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color.White.copy(alpha = 0.06f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = SoftCreamText.copy(alpha = 0.88f),
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${program.steps.size} gerakan • Est. ${program.estimatedCalories} kkal",
                style = MaterialTheme.typography.labelMedium,
                color = MutedSlateText
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Panduan & Timer",
                    style = MaterialTheme.typography.labelLarge,
                    color = ElectricCyanGlow
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(ElectricPulseBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = SoftCreamText,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}
