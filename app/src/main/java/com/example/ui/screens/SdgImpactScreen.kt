package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.TrialFeedbackEntity
import com.example.ui.components.GlassNeumorphicCard
import com.example.ui.components.SportyTogglePill
import com.example.ui.theme.ElectricCyanGlow
import com.example.ui.theme.ElectricPulseBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.GlassCardElevated
import com.example.ui.theme.GlassCardSurface
import com.example.ui.theme.GlassHighlightBorder
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.Sdg1Crimson
import com.example.ui.theme.Sdg3Emerald
import com.example.ui.theme.SoftCreamText
import com.example.ui.theme.VitalityAmber
import com.example.ui.viewmodel.RekreAktifUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SdgImpactScreen(
    uiState: RekreAktifUiState,
    onSubmitTrialFeedback: (name: String, background: String, rating: Int, note: String) -> Unit,
    onDeleteTrialFeedback: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var testerName by remember { mutableStateOf("") }
    var selectedBackground by remember { mutableStateOf("Mahasiswa") }
    var rating by remember { mutableIntStateOf(5) }
    var feedbackNote by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    val testerGroups = listOf("Mahasiswa", "Pekerja", "Ibu Rumah Tangga", "Lansia", "Pelajar")
    val testedCount = uiState.trialFeedbacks.size
    val targetTesters = 5
    val progress = (testedCount.toFloat() / targetTesters.toFloat()).coerceIn(0f, 1f)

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
            item {
                Column {
                    Text(
                        text = "Keterkaitan SDG 1 & SDG 3",
                        style = MaterialTheme.typography.headlineLarge,
                        color = SoftCreamText
                    )
                    Text(
                        text = "Kelompok 6 • Olahraga Rekreasi Inklusif bagi Masyarakat",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSlateText
                    )
                }
            }

            // SDG 1 Card
            item {
                GlassNeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    accentGlow = Sdg1Crimson
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Sdg1Crimson),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "1",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "SDG 1: No Poverty (Tanpa Kemiskinan)",
                                style = MaterialTheme.typography.titleLarge,
                                color = SoftCreamText
                            )
                            Text(
                                text = "Akses Olahraga Setara Tanpa Hambatan Ekonomi",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFFF9CA8)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "1. 100% Tanpa Biaya & Tanpa Alat: Seluruh program dirancang memakai berat badan (bodyweight), kursi, atau dinding rumah.\n" +
                            "2. Hemat Kuota Internet (Offline-First): Panduan dan pencatatan progres tersimpan lokal di perangkat tanpa perlu langganan atau kuota data.\n" +
                            "3. Kalkulator Penghematan: Menampilkan estimasi biaya gym/kelas yang berhasil dihemat oleh masyarakat.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftCreamText.copy(alpha = 0.9f)
                    )
                }
            }

            // SDG 3 Card
            item {
                GlassNeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    accentGlow = Sdg3Emerald
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Sdg3Emerald),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "3",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "SDG 3: Good Health & Well-Being",
                                style = MaterialTheme.typography.titleLarge,
                                color = SoftCreamText
                            )
                            Text(
                                text = "Kehidupan Sehat & Sejahtera bagi Semua Usia",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFF90E47A)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "1. Panduan Aman & Low-Impact: Setiap gerakan disertai instruksi postur, napas, serta opsi ramah sendi untuk lansia dan pemula.\n" +
                            "2. Monitoring Target Sehat: Circular Goal Dial & grafik 7 hari membantu menjaga konsistensi target aktif 150 menit/minggu.\n" +
                            "3. Kesejahteraan Mental: Check-in suasana hati pasca-latihan mendorong olahraga rekreasi yang menyenangkan.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftCreamText.copy(alpha = 0.9f)
                    )
                }
            }

            // PjBL 5-User Testing & Evaluation Module
            item {
                GlassNeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    elevated = true,
                    accentGlow = ElectricPulseBlue
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Groups,
                                contentDescription = null,
                                tint = ElectricCyanGlow
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Log Uji Coba Pengguna (PjBL)",
                                style = MaterialTheme.typography.titleLarge,
                                color = SoftCreamText
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (testedCount >= targetTesters) Sdg3Emerald.copy(alpha = 0.25f) else VitalityAmber.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "$testedCount / $targetTesters Penguji",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (testedCount >= targetTesters) Color(0xFF90E47A) else VitalityAmber,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50)),
                        color = if (testedCount >= targetTesters) Sdg3Emerald else ElectricPulseBlue,
                        trackColor = Color.White.copy(alpha = 0.1f)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (testedCount >= targetTesters) {
                            "Syarat minimal 5 pengguna uji coba telah terpenuhi!"
                        } else {
                            "Catat masukan dari minimal 5 responden berbeda untuk dokumentasi tugas Kelompok 6."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSlateText
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = testerName,
                        onValueChange = {
                            testerName = it
                            validationError = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("trial_name_input"),
                        label = { Text("Nama Penguji / Responden") },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = GlassCardElevated,
                            unfocusedContainerColor = GlassCardSurface,
                            focusedBorderColor = ElectricPulseBlue,
                            unfocusedBorderColor = GlassHighlightBorder,
                            focusedTextColor = SoftCreamText,
                            unfocusedTextColor = SoftCreamText
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Latar Belakang / Kelompok Usia",
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedSlateText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        testerGroups.forEach { group ->
                            SportyTogglePill(
                                label = group,
                                selected = selectedBackground == group,
                                onClick = { selectedBackground = group },
                                modifier = Modifier.testTag("trial_group_${group.lowercase().replace(" ", "_")}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Penilaian Kemudahan & Manfaat ($rating / 5)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedSlateText
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        (1..5).forEach { star ->
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(CircleShape)
                                    .clickable { rating = star }
                                    .padding(6.dp)
                                    .testTag("trial_star_$star"),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (star <= rating) Icons.Default.Star else Icons.Outlined.StarBorder,
                                    contentDescription = "Bintang $star",
                                    tint = if (star <= rating) VitalityAmber else MutedSlateText,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = feedbackNote,
                        onValueChange = {
                            feedbackNote = it
                            validationError = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("trial_note_input"),
                        label = { Text("Masukan / Kesan Penggunaan Aplikasi") },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = GlassCardElevated,
                            unfocusedContainerColor = GlassCardSurface,
                            focusedBorderColor = ElectricPulseBlue,
                            unfocusedBorderColor = GlassHighlightBorder,
                            focusedTextColor = SoftCreamText,
                            unfocusedTextColor = SoftCreamText
                        )
                    )

                    if (validationError != null) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = validationError!!,
                            style = MaterialTheme.typography.bodyMedium,
                            color = ErrorCoral
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            when {
                                testerName.trim().isEmpty() -> {
                                    validationError = "Mohon isi nama penguji terlebih dahulu."
                                }
                                feedbackNote.trim().isEmpty() -> {
                                    validationError = "Mohon isi masukan atau kesan penguji."
                                }
                                else -> {
                                    onSubmitTrialFeedback(
                                        testerName,
                                        selectedBackground,
                                        rating,
                                        feedbackNote
                                    )
                                    testerName = ""
                                    feedbackNote = ""
                                    rating = 5
                                    validationError = null
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("submit_trial_button"),
                        shape = RoundedCornerShape(25.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricPulseBlue)
                    ) {
                        Text(
                            text = "Simpan Data Uji Coba",
                            style = MaterialTheme.typography.labelLarge,
                            color = SoftCreamText,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (uiState.trialFeedbacks.isNotEmpty()) {
                item {
                    val avg = uiState.trialFeedbacks.map { it.rating }.average()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Hasil Masukan Responden",
                            style = MaterialTheme.typography.titleLarge,
                            color = SoftCreamText
                        )
                        Text(
                            text = "Rata-rata: ${"%.1f".format(avg)} / 5.0",
                            style = MaterialTheme.typography.labelLarge,
                            color = VitalityAmber
                        )
                    }
                }

                items(uiState.trialFeedbacks, key = { it.id }) { feedback ->
                    TrialFeedbackCard(
                        feedback = feedback,
                        onDelete = { onDeleteTrialFeedback(feedback.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TrialFeedbackCard(
    feedback: TrialFeedbackEntity,
    onDelete: () -> Unit
) {
    GlassNeumorphicCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("trial_card_${feedback.id}"),
        contentPadding = PaddingValues(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = feedback.testerName,
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftCreamText
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ElectricPulseBlue.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = feedback.testerBackground,
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricCyanGlow,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(feedback.rating) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = VitalityAmber,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = feedback.feedbackNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSlateText
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = "Hapus data penguji",
                    tint = MutedSlateText
                )
            }
        }
    }
}
