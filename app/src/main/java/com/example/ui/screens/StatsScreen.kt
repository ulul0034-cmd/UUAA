package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ActivityLogEntity
import com.example.ui.components.GlassNeumorphicCard
import com.example.ui.components.formatRupiah
import com.example.ui.theme.ElectricCyanGlow
import com.example.ui.theme.ElectricPulseBlue
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.Sdg1Crimson
import com.example.ui.theme.Sdg3Emerald
import com.example.ui.theme.SoftCreamText
import com.example.ui.theme.VitalityAmber
import com.example.ui.viewmodel.RekreAktifUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun StatsScreen(
    uiState: RekreAktifUiState,
    onDeleteLog: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val dateFormatter = remember { SimpleDateFormat("dd MMM, HH:mm", Locale.forLanguageTag("id-ID")) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "stats_header", contentType = "header") {
                Column {
                    Text(
                        text = "Pendataan & Statistik Sehat",
                        style = MaterialTheme.typography.headlineLarge,
                        color = SoftCreamText
                    )
                    Text(
                        text = "Monitoring aktivitas fisik & penghematan biaya secara offline",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSlateText
                    )
                }
            }

            item(key = "kpi_grid", contentType = "kpi") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatMetricCard(
                            icon = Icons.Default.FitnessCenter,
                            iconTint = ElectricCyanGlow,
                            label = "Total Sesi",
                            value = "${uiState.activityLogs.size} Sesi",
                            modifier = Modifier.weight(1f)
                        )
                        StatMetricCard(
                            icon = Icons.Default.Schedule,
                            iconTint = Color(0xFF8BE274),
                            label = "Menit Aktif",
                            value = "${uiState.totalMinutes} mnt",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatMetricCard(
                            icon = Icons.Default.LocalFireDepartment,
                            iconTint = VitalityAmber,
                            label = "Energi Terbakar",
                            value = "${uiState.totalCalories} kkal",
                            modifier = Modifier.weight(1f)
                        )
                        StatMetricCard(
                            icon = Icons.Default.Savings,
                            iconTint = Color(0xFFFF7A8A),
                            label = "Biaya Dihemat",
                            value = formatRupiah(uiState.totalCostSavedIdr),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            item(key = "weekly_chart", contentType = "chart") {
                GlassNeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    elevated = true
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Aktivitas 7 Hari Terakhir",
                                style = MaterialTheme.typography.titleLarge,
                                color = SoftCreamText
                            )
                            Text(
                                text = "Target WHO: 150 menit/minggu (SDG 3)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedSlateText
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Sdg3Emerald.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "${uiState.weeklyDayMinutes.sumOf { it.second }} mnt",
                                style = MaterialTheme.typography.labelLarge,
                                color = Color(0xFF8BE274),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    WeeklyBarChart(
                        data = uiState.weeklyDayMinutes,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(145.dp)
                    )
                }
            }

            item(key = "history_header", contentType = "header") {
                Text(
                    text = "Riwayat Sesi Tersimpan",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SoftCreamText
                )
            }

            if (uiState.activityLogs.isEmpty()) {
                item(key = "empty_logs", contentType = "empty") {
                    GlassNeumorphicCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.DirectionsRun,
                                contentDescription = null,
                                tint = ElectricCyanGlow,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Belum ada catatan latihan",
                                style = MaterialTheme.typography.titleMedium,
                                color = SoftCreamText
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Selesaikan satu sesi dari Beranda untuk mulai mencatat menit sehat dan penghematan biaya Anda.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedSlateText
                            )
                        }
                    }
                }
            } else {
                items(
                    items = uiState.activityLogs,
                    key = { it.id },
                    contentType = { "activity_log" }
                ) { log ->
                    val formattedDate = remember(log.completedAtMillis) {
                        dateFormatter.format(Date(log.completedAtMillis))
                    }
                    val deleteClick = remember(log.id) { { onDeleteLog(log.id) } }
                    ActivityLogCard(
                        log = log,
                        formattedDate = formattedDate,
                        onDelete = deleteClick
                    )
                }
            }
        }
    }
}

@Composable
private fun StatMetricCard(
    icon: ImageVector,
    iconTint: Color,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    GlassNeumorphicCard(
        modifier = modifier,
        contentPadding = PaddingValues(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(iconTint.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = MutedSlateText)
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = SoftCreamText,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun WeeklyBarChart(
    data: List<Pair<String, Int>>,
    modifier: Modifier = Modifier
) {
    val maxVal = (data.maxOfOrNull { it.second } ?: 0).coerceAtLeast(20)
    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .drawWithCache {
                    val trackColor = Color.White.copy(alpha = 0.07f)
                    val barBrush = Brush.verticalGradient(
                        listOf(ElectricCyanGlow, ElectricPulseBlue)
                    )
                    val cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                    val topPad = 4.dp.toPx()

                    onDrawBehind {
                        val count = data.size.coerceAtLeast(1)
                        val slotWidth = size.width / count
                        val barWidth = (slotWidth * 0.42f).coerceAtMost(28.dp.toPx())
                        val maxBarHeight = size.height - 12.dp.toPx()

                        data.forEachIndexed { index, (_, minutes) ->
                            val x = index * slotWidth + (slotWidth - barWidth) / 2f
                            drawRoundRect(
                                color = trackColor,
                                topLeft = Offset(x, topPad),
                                size = Size(barWidth, maxBarHeight),
                                cornerRadius = cornerRadius
                            )

                            if (minutes > 0) {
                                val ratio = (minutes.toFloat() / maxVal.toFloat()).coerceIn(0.08f, 1f)
                                val barHeight = maxBarHeight * ratio
                                val topY = topPad + (maxBarHeight - barHeight)
                                drawRoundRect(
                                    brush = barBrush,
                                    topLeft = Offset(x, topY),
                                    size = Size(barWidth, barHeight),
                                    cornerRadius = cornerRadius
                                )
                            }
                        }
                    }
                }
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            data.forEach { (day, mins) ->
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = day,
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedSlateText
                    )
                    if (mins > 0) {
                        Text(
                            text = "${mins}m",
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricCyanGlow
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ActivityLogCard(
    log: ActivityLogEntity,
    formattedDate: String,
    onDelete: () -> Unit
) {
    GlassNeumorphicCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("activity_log_card_${log.id}"),
        contentPadding = PaddingValues(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = log.programTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = SoftCreamText
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "$formattedDate • ${log.durationMinutes} mnt • ${log.estimatedCalories} kkal",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSlateText
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Sdg1Crimson.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "Hemat ${formatRupiah(log.costSavedIdr)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFF9CA8),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ElectricPulseBlue.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = log.moodAfter,
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricCyanGlow,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (log.lowImpactUsed) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Sdg3Emerald.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "Low-Impact",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF90E47A),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }

            IconButton(
                onClick = onDelete,
                modifier = Modifier.testTag("delete_log_${log.id}")
            ) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = "Hapus catatan sesi",
                    tint = MutedSlateText
                )
            }
        }
    }
}
