package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ExerciseStep
import com.example.data.model.SportProgram
import com.example.ui.components.GlassNeumorphicCard
import com.example.ui.components.formatRupiah
import com.example.ui.theme.ElectricCyanGlow
import com.example.ui.theme.ElectricPulseBlue
import com.example.ui.theme.GlassCardElevated
import com.example.ui.theme.GlassHighlightBorder
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.Sdg1Crimson
import com.example.ui.theme.Sdg3Emerald
import com.example.ui.theme.SoftCreamText
import com.example.ui.theme.VitalityAmber

@Composable
fun ProgramDetailScreen(
    program: SportProgram,
    onBack: () -> Unit,
    onStartWorkout: (lowImpactMode: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var lowImpactMode by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Card with artwork
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    border = BorderStroke(1.dp, GlassHighlightBorder),
                    shadowElevation = 0.dp
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_card_home_fit_1796295481724),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            ObsidianCanvas.copy(alpha = 0.65f),
                                            ObsidianCanvas.copy(alpha = 0.92f)
                                        )
                                    )
                                )
                        )

                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    onClick = onBack,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .size(48.dp)
                                        .testTag("detail_back_button"),
                                    shape = CircleShape,
                                    color = GlassCardElevated.copy(alpha = 0.85f),
                                    border = BorderStroke(1.dp, GlassHighlightBorder)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = stringResource(id = R.string.cd_back),
                                            tint = SoftCreamText
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Sdg1Crimson.copy(alpha = 0.25f),
                                    border = BorderStroke(1.dp, Sdg1Crimson.copy(alpha = 0.7f))
                                ) {
                                    Text(
                                        text = "Rp0 Biaya • ${program.spaceCategory.label}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SoftCreamText,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = program.title,
                                style = MaterialTheme.typography.headlineLarge,
                                color = SoftCreamText
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = program.tagline,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MutedSlateText
                            )

                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                MetricChip(
                                    label = "Durasi",
                                    value = "${program.durationMinutes} mnt",
                                    modifier = Modifier.weight(1f)
                                )
                                MetricChip(
                                    label = "Kalori",
                                    value = "~${program.estimatedCalories} kkal",
                                    modifier = Modifier.weight(1f)
                                )
                                MetricChip(
                                    label = "Hemat Gym",
                                    value = formatRupiah(program.estimatedGymCostSavedIdr),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // SDG 1 & SDG 3 Context Box
            item {
                GlassNeumorphicCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Kontribusi Program terhadap SDGs",
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftCreamText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "• SDG 1 (Tanpa Kemiskinan): ${program.sdg1Note}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFFF9CA8)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "• SDG 3 (Kehidupan Sehat): ${program.sdg3Note}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF90E47A)
                    )
                }
            }

            // Inclusive Low-Impact Toggle Switch
            item {
                GlassNeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    accentGlow = if (lowImpactMode) Sdg3Emerald else null
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Sdg3Emerald.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccessibilityNew,
                                    contentDescription = null,
                                    tint = Color(0xFF8BE274)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Mode Ramah Sendi (Low-Impact)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SoftCreamText
                                )
                                Text(
                                    text = "Tampilkan modifikasi tanpa lompatan untuk pemula & lansia",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MutedSlateText
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Switch(
                            checked = lowImpactMode,
                            onCheckedChange = { lowImpactMode = it },
                            modifier = Modifier.testTag("low_impact_mode_switch"),
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = SoftCreamText,
                                checkedTrackColor = Sdg3Emerald
                            )
                        )
                    }
                }
            }

            // Exercise Guide List Header
            item {
                Text(
                    text = "Panduan Gerakan (${program.steps.size} Tahap)",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SoftCreamText
                )
            }

            itemsIndexed(program.steps, key = { _, step -> step.id }) { index, step ->
                ExerciseGuideStepCard(
                    stepNumber = index + 1,
                    step = step,
                    lowImpactHighlighted = lowImpactMode
                )
            }
        }

        // Sticky Bottom Start Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .widthIn(max = 760.dp)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, ObsidianCanvas.copy(alpha = 0.96f))
                    )
                )
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Button(
                onClick = { onStartWorkout(lowImpactMode) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("start_workout_button"),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricPulseBlue,
                    contentColor = SoftCreamText
                )
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Mulai Latihan & Timer Interaktif",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun MetricChip(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = Color.White.copy(alpha = 0.07f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MutedSlateText
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = SoftCreamText,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ExerciseGuideStepCard(
    stepNumber: Int,
    step: ExerciseStep,
    lowImpactHighlighted: Boolean
) {
    var expanded by remember { mutableStateOf(stepNumber == 1) }

    GlassNeumorphicCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("exercise_step_card_$stepNumber"),
        onClick = { expanded = !expanded },
        accentGlow = if (lowImpactHighlighted) Sdg3Emerald else null
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(ElectricPulseBlue.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$stepNumber",
                        style = MaterialTheme.typography.labelLarge,
                        color = ElectricCyanGlow,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = step.nameEn,
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftCreamText
                    )
                    Text(
                        text = step.subtitleId,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSlateText
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = VitalityAmber.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = "${step.durationSeconds} dtk",
                        style = MaterialTheme.typography.labelMedium,
                        color = VitalityAmber,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (expanded) "Tutup panduan" else "Buka panduan",
                        tint = MutedSlateText
                    )
                }
            }
        }

        AnimatedVisibility(visible = expanded) {
            Column(modifier = Modifier.padding(top = 12.dp)) {
                Text(
                    text = "Target Otot: ${step.targetMuscles}",
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricCyanGlow
                )
                Spacer(modifier = Modifier.height(8.dp))
                step.instructionsId.forEachIndexed { idx, line ->
                    Text(
                        text = "${idx + 1}. $line",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftCreamText,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Air,
                        contentDescription = null,
                        tint = ElectricCyanGlow,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Napas: ${step.breathingCue}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSlateText
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Sdg3Emerald.copy(alpha = if (lowImpactHighlighted) 0.24f else 0.12f),
                    border = BorderStroke(
                        1.dp,
                        Sdg3Emerald.copy(alpha = if (lowImpactHighlighted) 0.7f else 0.35f)
                    )
                ) {
                    Text(
                        text = "Opsi Low-Impact: ${step.lowImpactMod}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFA6F093),
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}
