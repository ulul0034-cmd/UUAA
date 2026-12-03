package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.GlassNeumorphicCard
import com.example.ui.components.SportyTogglePill
import com.example.ui.components.formatRupiah
import com.example.ui.theme.ElectricCyanGlow
import com.example.ui.theme.ElectricPulseBlue
import com.example.ui.theme.GlassCardElevated
import com.example.ui.theme.GlassHighlightBorder
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.Sdg3Emerald
import com.example.ui.theme.SoftCreamText
import com.example.ui.theme.VitalityAmber
import com.example.ui.viewmodel.WorkoutPhase
import com.example.ui.viewmodel.WorkoutPlayerUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WorkoutPlayerScreen(
    uiState: WorkoutPlayerUiState,
    onTogglePlayPause: () -> Unit,
    onPreviousStep: () -> Unit,
    onSkipNext: () -> Unit,
    onToggleLowImpact: () -> Unit,
    onCompleteEarly: () -> Unit,
    onSelectMood: (String) -> Unit,
    onSaveAndExit: () -> Unit,
    onExitWithoutSaving: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showExitConfirm by remember { mutableStateOf(false) }

    BackHandler {
        if (uiState.phase == WorkoutPhase.COMPLETED) {
            onExitWithoutSaving()
        } else {
            showExitConfirm = true
        }
    }

    val program = uiState.program
    if (program == null) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Memuat sesi latihan...", color = SoftCreamText)
        }
        return
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = {
                        if (uiState.phase == WorkoutPhase.COMPLETED) onExitWithoutSaving()
                        else showExitConfirm = true
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .size(48.dp)
                        .testTag("player_back_button"),
                    shape = CircleShape,
                    color = GlassCardElevated,
                    border = BorderStroke(1.dp, GlassHighlightBorder),
                    shadowElevation = 0.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(id = R.string.cd_back),
                            tint = SoftCreamText
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = program.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftCreamText
                    )
                    Text(
                        text = "Gerakan ${uiState.currentStepIndex + 1} dari ${program.steps.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedSlateText
                    )
                }

                TextButton(
                    onClick = onCompleteEarly,
                    enabled = uiState.phase != WorkoutPhase.COMPLETED,
                    modifier = Modifier.testTag("player_finish_early_button")
                ) {
                    Text(
                        text = "Selesai",
                        color = if (uiState.phase == WorkoutPhase.COMPLETED) MutedSlateText else ElectricCyanGlow
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Step Progress Indicators
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                program.steps.forEachIndexed { index, _ ->
                    val active = index <= uiState.currentStepIndex
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(5.dp)
                            .background(
                                color = if (active) ElectricPulseBlue else Color.White.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(50)
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            if (uiState.phase == WorkoutPhase.COMPLETED) {
                GlassNeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    elevated = true,
                    accentGlow = Sdg3Emerald
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = Color(0xFF7BE667),
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Latihan Selesai!",
                            style = MaterialTheme.typography.headlineLarge,
                            color = SoftCreamText
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Anda telah menyelesaikan ${program.title} tanpa alat dan Rp0 biaya.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MutedSlateText,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            SummaryStatBox(
                                label = "Estimasi Kalori",
                                value = "${program.estimatedCalories} kkal",
                                modifier = Modifier.weight(1f)
                            )
                            SummaryStatBox(
                                label = "Biaya Dihemat",
                                value = formatRupiah(program.estimatedGymCostSavedIdr),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = "Bagaimana perasaan tubuh Anda sekarang?",
                            style = MaterialTheme.typography.titleMedium,
                            color = SoftCreamText
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        val moods = remember { listOf("Segar", "Berenergi", "Rileks", "Puas") }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            moods.forEach { mood ->
                                SportyTogglePill(
                                    label = mood,
                                    selected = uiState.selectedMood == mood,
                                    onClick = { onSelectMood(mood) },
                                    accentColor = Sdg3Emerald,
                                    modifier = Modifier.testTag("mood_pill_${mood.lowercase()}")
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = onSaveAndExit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("save_workout_log_button"),
                            shape = RoundedCornerShape(28.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricPulseBlue)
                        ) {
                            Text(
                                text = "Simpan Progres ke Riwayat",
                                style = MaterialTheme.typography.titleMedium,
                                color = SoftCreamText,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            } else {
                val step = uiState.currentStep
                val isRest = uiState.phase == WorkoutPhase.REST
                val progressFraction = if (uiState.totalPhaseSeconds > 0) {
                    uiState.remainingSeconds.toFloat() / uiState.totalPhaseSeconds.toFloat()
                } else 0f
                val animatedSweep by animateFloatAsState(
                    targetValue = progressFraction.coerceIn(0f, 1f),
                    animationSpec = tween(durationMillis = 350),
                    label = "timerRingSweep"
                )
                val ringColor = if (isRest) VitalityAmber else ElectricPulseBlue

                Surface(
                    shape = RoundedCornerShape(50),
                    color = ringColor.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, ringColor.copy(alpha = 0.65f))
                ) {
                    Text(
                        text = if (isRest) "ISTIRAHAT SEJENAK (REST)" else "FASE AKTIF",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isRest) VitalityAmber else ElectricCyanGlow,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier.size(220.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .drawWithCache {
                                val strokePx = 15.dp.toPx()
                                val inset = strokePx / 2f + 4.dp.toPx()
                                val arcSize = Size(size.width - inset * 2f, size.height - inset * 2f)
                                val topLeft = Offset(inset, inset)
                                val trackColor = Color.White.copy(alpha = 0.08f)
                                val trackStroke = Stroke(width = strokePx)
                                val activeStroke = Stroke(width = strokePx, cap = StrokeCap.Round)
                                val activeBrush = Brush.sweepGradient(
                                    listOf(ringColor, ElectricCyanGlow, ringColor)
                                )
                                onDrawBehind {
                                    drawArc(
                                        color = trackColor,
                                        startAngle = -90f,
                                        sweepAngle = 360f,
                                        useCenter = false,
                                        topLeft = topLeft,
                                        size = arcSize,
                                        style = trackStroke
                                    )
                                    drawArc(
                                        brush = activeBrush,
                                        startAngle = -90f,
                                        sweepAngle = 360f * animatedSweep,
                                        useCenter = false,
                                        topLeft = topLeft,
                                        size = arcSize,
                                        style = activeStroke
                                    )
                                }
                            }
                    )

                    Surface(
                        modifier = Modifier.size(152.dp),
                        shape = CircleShape,
                        color = GlassCardElevated,
                        border = BorderStroke(1.dp, GlassHighlightBorder),
                        shadowElevation = 0.dp
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "${uiState.remainingSeconds}",
                                style = MaterialTheme.typography.displayLarge,
                                color = SoftCreamText,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "detik",
                                style = MaterialTheme.typography.labelMedium,
                                color = MutedSlateText
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                if (step != null) {
                    GlassNeumorphicCard(
                        modifier = Modifier.fillMaxWidth(),
                        elevated = true,
                        accentGlow = if (uiState.lowImpactMode) Sdg3Emerald else null
                    ) {
                        Text(
                            text = if (isRest) {
                                val nextStep = program.steps.getOrNull(uiState.currentStepIndex + 1)
                                "Berikutnya: ${nextStep?.nameEn ?: "-"}"
                            } else {
                                step.nameEn
                            },
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftCreamText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isRest) "Atur napas perlahan dan siapkan posisi tubuh." else step.subtitleId,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedSlateText
                        )

                        if (!isRest) {
                            Spacer(modifier = Modifier.height(10.dp))
                            step.instructionsId.forEachIndexed { idx, line ->
                                Text(
                                    text = "${idx + 1}. $line",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SoftCreamText,
                                    modifier = Modifier.padding(bottom = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Tips Napas: ${step.breathingCue}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricCyanGlow
                            )
                            if (uiState.lowImpactMode) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Sdg3Emerald.copy(alpha = 0.22f),
                                    border = BorderStroke(1.dp, Sdg3Emerald.copy(alpha = 0.6f))
                                ) {
                                    Text(
                                        text = "Mode Low-Impact Aktif: ${step.lowImpactMod}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFFA6F093),
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                SportyTogglePill(
                    label = if (uiState.lowImpactMode) "Mode Low-Impact: Aktif" else "Aktifkan Mode Low-Impact",
                    selected = uiState.lowImpactMode,
                    onClick = onToggleLowImpact,
                    leadingIcon = Icons.Default.AccessibilityNew,
                    accentColor = Sdg3Emerald,
                    modifier = Modifier.testTag("player_low_impact_toggle")
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        onClick = onPreviousStep,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(56.dp)
                            .testTag("player_prev_button"),
                        shape = CircleShape,
                        color = GlassCardElevated,
                        border = BorderStroke(1.dp, GlassHighlightBorder),
                        shadowElevation = 0.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.SkipPrevious,
                                contentDescription = stringResource(id = R.string.cd_prev_exercise),
                                tint = SoftCreamText,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    Surface(
                        onClick = onTogglePlayPause,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(76.dp)
                            .testTag("player_play_pause_button"),
                        shape = CircleShape,
                        color = ElectricPulseBlue,
                        border = BorderStroke(1.5.dp, ElectricCyanGlow),
                        shadowElevation = 0.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (uiState.isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = stringResource(id = R.string.cd_play_pause),
                                tint = SoftCreamText,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                    }

                    Surface(
                        onClick = onSkipNext,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(56.dp)
                            .testTag("player_next_button"),
                        shape = CircleShape,
                        color = GlassCardElevated,
                        border = BorderStroke(1.dp, GlassHighlightBorder),
                        shadowElevation = 0.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.SkipNext,
                                contentDescription = stringResource(id = R.string.cd_next_exercise),
                                tint = SoftCreamText,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            containerColor = GlassCardElevated,
            titleContentColor = SoftCreamText,
            textContentColor = MutedSlateText,
            title = { Text("Keluar dari Sesi Latihan?") },
            text = { Text("Sesi yang belum selesai tidak akan dicatat, kecuali Anda memilih Selesai.") },
            confirmButton = {
                Button(
                    onClick = {
                        showExitConfirm = false
                        onExitWithoutSaving()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = VitalityAmber)
                ) {
                    Text("Keluar", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) {
                    Text("Lanjut Latihan", color = ElectricCyanGlow)
                }
            }
        )
    }
}

@Composable
private fun SummaryStatBox(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = Color.White.copy(alpha = 0.06f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = SoftCreamText,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
