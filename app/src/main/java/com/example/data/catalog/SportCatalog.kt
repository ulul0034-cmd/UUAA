package com.example.data.catalog

import com.example.data.model.ExerciseStep
import com.example.data.model.FilterCriteria
import com.example.data.model.FitnessLevel
import com.example.data.model.RecommendedProgram
import com.example.data.model.SpaceCategory
import com.example.data.model.SportProgram

object SportCatalog {

    val programs: List<SportProgram> = listOf(
        SportProgram(
            id = "morning_mobility_flow",
            title = "Morning Mobility Flow",
            tagline = "Peregangan dinamis dan aktivasi sendi pagi hari di ruang 2x2m tanpa alat.",
            spaceCategory = SpaceCategory.NARROW_INDOOR,
            fitnessLevel = FitnessLevel.LOW_IMPACT,
            durationMinutes = 8,
            estimatedCalories = 48,
            estimatedGymCostSavedIdr = 30000,
            sdg1Note = "Dapat dilakukan di ruang kamar atau kos sempit tanpa matras atau biaya keanggotaan.",
            sdg3Note = "Mengurangi kekakuan otot pagi hari dan melancarkan sirkulasi darah sebelum bekerja atau kuliah.",
            inclusivityBadges = listOf("Rp0 Biaya", "Tanpa Alat", "Ramah Sendi", "Ruang 2x2m"),
            steps = listOf(
                ExerciseStep(
                    id = "mm_1",
                    nameEn = "Neck & Shoulder Roll",
                    subtitleId = "Relaksasi leher & bahu (Warm-Up)",
                    durationSeconds = 40,
                    restAfterSeconds = 10,
                    targetMuscles = "Leher, Bahu & Upper Back",
                    instructionsId = listOf(
                        "Berdiri tegak atau duduk nyaman di tepi kursi dengan bahu rileks.",
                        "Putar kedua bahu perlahan ke belakang membentuk lingkaran penuh.",
                        "Lanjutkan gerakan miringkan kepala lembut ke kanan dan kiri."
                    ),
                    lowImpactMod = "Dapat dilakukan sepenuhnya sambil duduk di kursi jika merasa pusing saat berdiri.",
                    breathingCue = "Tarik napas saat mengangkat bahu, hembuskan saat menurunkan bahu."
                ),
                ExerciseStep(
                    id = "mm_2",
                    nameEn = "Cat-Cow Standing Reach",
                    subtitleId = "Mobilitas tulang belakang posisi berdiri",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Spine, Core & Chest",
                    instructionsId = listOf(
                        "Tekuk lutut sedikit, letakkan kedua tangan di atas paha.",
                        "Lengkungkan punggung ke atas sambil menunduk (Cat pose).",
                        "Buka dada ke depan dan arahkan pandangan ke depan (Cow pose)."
                    ),
                    lowImpactMod = "Batasi rentang lengkungan punggung sesuai kenyamanan pinggang.",
                    breathingCue = "Hembuskan napas saat melengkung ke atas, tarik napas saat membuka dada."
                ),
                ExerciseStep(
                    id = "mm_3",
                    nameEn = "Torso Twist & Reach",
                    subtitleId = "Rotasi pinggang & peregangan sisi tubuh",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Obliques & Lower Back",
                    instructionsId = listOf(
                        "Buka kaki selebar bahu dengan lutut sedikit rileks.",
                        "Putar tubuh bagian atas bergantian ke kiri dan kanan sambil mengayunkan lengan.",
                        "Jaga pinggul tetap menghadap ke depan."
                    ),
                    lowImpactMod = "Kurangi kecepatan putaran untuk menjaga keseimbangan.",
                    breathingCue = "Napas ritmis dan stabil sepanjang gerakan."
                ),
                ExerciseStep(
                    id = "mm_4",
                    nameEn = "Calf Raise & Ankle Circle",
                    subtitleId = "Aktivasi betis & pergelangan kaki",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Calves & Ankles",
                    instructionsId = listOf(
                        "Berpegangan ringan pada dinding atau kursi jika perlu.",
                        "Angkat tumit hingga berjinjit selama 2 detik, lalu turunkan perlahan.",
                        "Putar pergelangan kaki kanan dan kiri secara bergantian."
                    ),
                    lowImpactMod = "Lakukan di samping dinding sebagai tumpuan stabilitas.",
                    breathingCue = "Tarik napas saat turun, hembuskan saat mendorong tumit naik."
                ),
                ExerciseStep(
                    id = "mm_5",
                    nameEn = "Deep Breath Cool-Down",
                    subtitleId = "Pendinginan & regulasi detak jantung",
                    durationSeconds = 40,
                    restAfterSeconds = 0,
                    targetMuscles = "Diaphragm & Full Body",
                    instructionsId = listOf(
                        "Angkat kedua tangan ke atas sambil menarik napas dalam lewat hidung.",
                        "Tahan 2 detik di puncak, lalu turunkan tangan perlahan lewat sisi tubuh.",
                        "Rasakan ketenangan sebelum memulai aktivitas harian."
                    ),
                    lowImpactMod = "Gerakan aman untuk semua usia dan kondisi fisik.",
                    breathingCue = "4 detik tarik napas, 2 detik tahan, 6 detik hembuskan perlahan."
                )
            )
        ),
        SportProgram(
            id = "zero_cost_cardio_circuit",
            title = "Zero-Cost Cardio Circuit",
            tagline = "Latihan kardio rekreasi pembakar energi tanpa perlengkapan gym & tanpa biaya.",
            spaceCategory = SpaceCategory.PORCH_YARD,
            fitnessLevel = FitnessLevel.MODERATE,
            durationMinutes = 12,
            estimatedCalories = 115,
            estimatedGymCostSavedIdr = 45000,
            sdg1Note = "Menggantikan kebutuhan kelas cardio berbayar dengan sirkuit berat badan di teras rumah.",
            sdg3Note = "Meningkatkan kapasitas jantung-paru (VO2 max) dan daya tahan tubuh secara bertahap.",
            inclusivityBadges = listOf("Rp0 Biaya", "Tanpa Alat", "Cardio Boost", "Teras Rumah"),
            steps = listOf(
                ExerciseStep(
                    id = "zc_1",
                    nameEn = "March in Place",
                    subtitleId = "Jalan di tempat ritmis (Warm-Up)",
                    durationSeconds = 45,
                    restAfterSeconds = 15,
                    targetMuscles = "Legs & Cardiovascular",
                    instructionsId = listOf(
                        "Angkat lutut setinggi pinggul secara bergantian dengan ayunan lengan alami.",
                        "Jaga postur tubuh tetap tegak dan pandangan ke depan.",
                        "Mulai dengan tempo sedang lalu tingkatkan sedikit di 15 detik terakhir."
                    ),
                    lowImpactMod = "Angkat lutut lebih rendah dan jaga langkah lembut di tumit-ujung kaki.",
                    breathingCue = "Napas teratur lewat hidung dan mulut."
                ),
                ExerciseStep(
                    id = "zc_2",
                    nameEn = "Jumping Jacks",
                    subtitleId = "Lompat buka-tutup untuk aktivasi kardio penuh",
                    durationSeconds = 40,
                    restAfterSeconds = 15,
                    targetMuscles = "Full Body & Shoulders",
                    instructionsId = listOf(
                        "Mulai dengan kaki rapat dan tangan di samping tubuh.",
                        "Lompat buka kaki selebar bahu bersamaan dengan mengangkat tangan di atas kepala.",
                        "Mendarat lembut dengan ujung kaki agar lutut tidak terhentak."
                    ),
                    lowImpactMod = "Ganti dengan Step-Out Jacks: langkahkan satu kaki ke samping bergantian tanpa melompat.",
                    breathingCue = "Hembuskan napas saat tangan terangkat ke atas."
                ),
                ExerciseStep(
                    id = "zc_3",
                    nameEn = "Bodyweight Squat",
                    subtitleId = "Penguatan otot paha, pinggul & postur",
                    durationSeconds = 45,
                    restAfterSeconds = 15,
                    targetMuscles = "Quads, Glutes & Hamstrings",
                    instructionsId = listOf(
                        "Buka kaki sedikit lebih lebar dari bahu dengan jari kaki agak mengarah keluar.",
                        "Dorong pinggul ke belakang seolah hendak duduk di kursi, dada tetap tegak.",
                        "Dorong kembali lewat tumit untuk berdiri tegak."
                    ),
                    lowImpactMod = "Lakukan Half Squat (turun setengah) atau gunakan kursi di belakang sebagai batas aman.",
                    breathingCue = "Tarik napas saat turun, hembuskan kuat saat berdiri."
                ),
                ExerciseStep(
                    id = "zc_4",
                    nameEn = "High Knees March",
                    subtitleId = "Angkat lutut cepat untuk daya tahan kardio",
                    durationSeconds = 40,
                    restAfterSeconds = 15,
                    targetMuscles = "Core, Hip Flexors & Cardio",
                    instructionsId = listOf(
                        "Angkat lutut kanan dan kiri bergantian secepat yang terasa nyaman.",
                        "Kencangkan otot perut agar punggung tidak melengkung ke belakang.",
                        "Ayunkan siku aktif di samping badan."
                    ),
                    lowImpactMod = "Turunkan tempo menjadi Fast March tanpa lompatan.",
                    breathingCue = "Pertahankan ritme napas pendek namun terkontrol."
                ),
                ExerciseStep(
                    id = "zc_5",
                    nameEn = "Standing Quad & Hamstring Stretch",
                    subtitleId = "Peregangan kaki & pendinginan (Cool-Down)",
                    durationSeconds = 50,
                    restAfterSeconds = 0,
                    targetMuscles = "Quads & Hamstrings",
                    instructionsId = listOf(
                        "Pegang dinding untuk keseimbangan, tarik punggung kaki ke arah pinggul (25 detik per sisi).",
                        "Luruskan satu kaki ke depan dengan tumit menapak dan bungkukkan badan lembut.",
                        "Biarkan detak jantung melambat secara alami."
                    ),
                    lowImpactMod = "Lakukan peregangan hamstring sambil duduk di tepi kursi.",
                    breathingCue = "Hembuskan napas panjang setiap kali memperdalam regangan."
                )
            )
        ),
        SportProgram(
            id = "chair_wall_joint_care",
            title = "Chair & Wall Joint Care",
            tagline = "Program Low-Impact ramah sendi untuk pemula, lansia, dan pemulihan aktif.",
            spaceCategory = SpaceCategory.NARROW_INDOOR,
            fitnessLevel = FitnessLevel.LOW_IMPACT,
            durationMinutes = 10,
            estimatedCalories = 55,
            estimatedGymCostSavedIdr = 40000,
            sdg1Note = "Hanya memanfaatkan dinding rumah atau kursi biasa—nol pembelian alat rehabilitasi.",
            sdg3Note = "Menjaga kekuatan otot penopang sendi lutut dan bahu untuk mobilitas jangka panjang.",
            inclusivityBadges = listOf("Rp0 Biaya", "Ramah Lansia", "Low-Impact", "Tanpa Lompatan"),
            steps = listOf(
                ExerciseStep(
                    id = "cw_1",
                    nameEn = "Seated Arm Circles",
                    subtitleId = "Pemanasan sendi bahu tanpa beban",
                    durationSeconds = 40,
                    restAfterSeconds = 10,
                    targetMuscles = "Shoulders & Upper Back",
                    instructionsId = listOf(
                        "Duduk tegak di kursi dengan telapak kaki menapak rata di lantai.",
                        "Rentangkan kedua tangan ke samping setinggi bahu.",
                        "Buat lingkaran kecil ke depan selama 20 detik, lalu ke belakang 20 detik."
                    ),
                    lowImpactMod = "Tekuk siku 90 derajat jika bahu terasa lelah.",
                    breathingCue = "Napas dalam dan santai."
                ),
                ExerciseStep(
                    id = "cw_2",
                    nameEn = "Wall Push-Up",
                    subtitleId = "Penguatan dada & lengan menggunakan dinding",
                    durationSeconds = 45,
                    restAfterSeconds = 15,
                    targetMuscles = "Chest, Triceps & Core",
                    instructionsId = listOf(
                        "Berdiri menghadap dinding sekitar satu lengan, tempelkan telapak tangan setinggi dada.",
                        "Tekuk siku perlahan membawa dada mendekati dinding sambil menjaga tubuh lurus.",
                        "Dorong kembali ke posisi awal secara terkontrol."
                    ),
                    lowImpactMod = "Berdiri lebih dekat ke dinding untuk mengurangi beban dorongan.",
                    breathingCue = "Tarik napas saat mendekat ke dinding, hembuskan saat mendorong."
                ),
                ExerciseStep(
                    id = "cw_3",
                    nameEn = "Chair Sit-to-Stand",
                    subtitleId = "Latihan bangkit dari kursi untuk kekuatan kaki",
                    durationSeconds = 45,
                    restAfterSeconds = 15,
                    targetMuscles = "Quads & Glutes",
                    instructionsId = listOf(
                        "Duduk di tepi depan kursi kokoh dengan kaki selebar bahu.",
                        "Condongkan badan sedikit ke depan dan berdiri tanpa menghentak.",
                        "Duduk kembali secara perlahan dan terkontrol."
                    ),
                    lowImpactMod = "Gunakan sandaran tangan kursi atau letakkan bantal tipis agar duduk tidak terlalu rendah.",
                    breathingCue = "Hembuskan napas saat berdiri."
                ),
                ExerciseStep(
                    id = "cw_4",
                    nameEn = "Seated Knee Lift",
                    subtitleId = "Penguatan otot perut bawah & fleksor pinggul",
                    durationSeconds = 40,
                    restAfterSeconds = 10,
                    targetMuscles = "Core & Hip Flexors",
                    instructionsId = listOf(
                        "Duduk tegak tanpa menyandar penuh ke kursi.",
                        "Angkat lutut kanan perlahan beberapa sentimeter dari kursi, tahan 1 detik, turunkan.",
                        "Ulangi bergantian dengan kaki kiri."
                    ),
                    lowImpactMod = "Pegang sisi kursi untuk stabilitas tambahan.",
                    breathingCue = "Hembuskan napas setiap kali mengangkat lutut."
                )
            )
        ),
        SportProgram(
            id = "compact_room_core_reset",
            title = "Compact Room Core Reset",
            tagline = "Latihan inti & postur untuk pekerja dan mahasiswa yang sering duduk lama.",
            spaceCategory = SpaceCategory.NARROW_INDOOR,
            fitnessLevel = FitnessLevel.BEGINNER,
            durationMinutes = 10,
            estimatedCalories = 75,
            estimatedGymCostSavedIdr = 35000,
            sdg1Note = "Cukup ruang lantai selebar satu tubuh di kamar tanpa perlu gym mat khusus.",
            sdg3Note = "Mencegah nyeri punggung bawah (low back pain) akibat kebiasaan duduk terlalu lama.",
            inclusivityBadges = listOf("Rp0 Biaya", "Anti Pegal", "Beginner", "Ruang Sempit"),
            steps = listOf(
                ExerciseStep(
                    id = "cr_1",
                    nameEn = "Standing Side Bend",
                    subtitleId = "Peregangan samping punggung & pinggang",
                    durationSeconds = 40,
                    restAfterSeconds = 10,
                    targetMuscles = "Obliques & Lats",
                    instructionsId = listOf(
                        "Berdiri tegak, angkat tangan kanan ke atas dan condongkan tubuh ke kiri.",
                        "Tahan 2 detik di regangan terjauh, lalu ganti sisi.",
                        "Jaga dada tetap terbuka menghadap depan."
                    ),
                    lowImpactMod = "Lakukan dalam posisi duduk jika ruang sangat terbatas.",
                    breathingCue = "Tarik napas saat di tengah, hembuskan saat menekuk ke samping."
                ),
                ExerciseStep(
                    id = "cr_2",
                    nameEn = "Standing Bird-Dog",
                    subtitleId = "Koordinasi keseimbangan & punggung",
                    durationSeconds = 45,
                    restAfterSeconds = 15,
                    targetMuscles = "Lower Back, Glutes & Core",
                    instructionsId = listOf(
                        "Berdiri menghadap meja atau kursi, pegang ringan untuk keseimbangan.",
                        "Luruskan kaki kanan ke belakang bersamaan dengan mengangkat lengan kiri ke depan.",
                        "Kembali ke posisi awal dan ganti sisi."
                    ),
                    lowImpactMod = "Angkat kaki cukup 10-15 cm dari lantai bila keseimbangan masih dilatih.",
                    breathingCue = "Hembuskan napas saat memanjangkan lengan dan kaki."
                ),
                ExerciseStep(
                    id = "cr_3",
                    nameEn = "Incline Plank Hold",
                    subtitleId = "Penguatan core tanpa menekan pergelangan tangan",
                    durationSeconds = 35,
                    restAfterSeconds = 15,
                    targetMuscles = "Core, Shoulders & Back",
                    instructionsId = listOf(
                        "Letakkan kedua tangan pada tepi meja kokoh atau dinding.",
                        "Mundurkan kaki hingga tubuh membentuk garis lurus miring dari kepala ke tumit.",
                        "Kencangkan perut dan tahan tanpa membuat pinggul turun."
                    ),
                    lowImpactMod = "Gunakan posisi lebih tegak (tangan di dinding) untuk mengurangi intensitas.",
                    breathingCue = "Jangan menahan napas; tarik dan hembuskan napas pendek stabil."
                ),
                ExerciseStep(
                    id = "cr_4",
                    nameEn = "Glute Bridge / Hip Hinge",
                    subtitleId = "Aktivasi pinggul & otot penopang pinggang",
                    durationSeconds = 45,
                    restAfterSeconds = 0,
                    targetMuscles = "Glutes & Hamstrings",
                    instructionsId = listOf(
                        "Berdiri selebar pinggul, tangan di pinggang, lutut sedikit ditekuk.",
                        "Dorong pinggul ke belakang sambil menjaga punggung rata hingga terasa regangan di paha belakang.",
                        "Dorong pinggul kembali ke depan untuk berdiri tegak."
                    ),
                    lowImpactMod = "Kurangi sudut condong tubuh agar punggung tetap nyaman.",
                    breathingCue = "Tarik napas saat mendorong pinggul ke belakang, hembuskan saat tegak."
                )
            )
        ),
        SportProgram(
            id = "park_brisk_stride",
            title = "Neighborhood Brisk & Stride",
            tagline = "Program jalan cepat interval dan koordinasi di taman atau jalan kompleks.",
            spaceCategory = SpaceCategory.PUBLIC_PARK,
            fitnessLevel = FitnessLevel.BEGINNER,
            durationMinutes = 15,
            estimatedCalories = 130,
            estimatedGymCostSavedIdr = 50000,
            sdg1Note = "Memanfaatkan ruang publik dan taman lingkungan gratis tanpa tiket masuk fasilitas olahraga.",
            sdg3Note = "Mendukung target WHO 150 menit aktivitas aerobik sedang per minggu dengan risiko cedera minimal.",
            inclusivityBadges = listOf("Rp0 Biaya", "Taman Publik", "Outdoor", "Ramah Pemula"),
            steps = listOf(
                ExerciseStep(
                    id = "pb_1",
                    nameEn = "Easy Stroll Warm-Up",
                    subtitleId = "Jalan santai pemanasan tubuh",
                    durationSeconds = 60,
                    restAfterSeconds = 10,
                    targetMuscles = "Full Body & Joints",
                    instructionsId = listOf(
                        "Mulai berjalan santai di lintasan taman dengan ayunan tangan rileks.",
                        "Fokus mendarat dari tumit bergulir ke ujung jari kaki.",
                        "Nikmati udara terbuka dan atur ritme napas."
                    ),
                    lowImpactMod = "Sesuaikan panjang langkah senyaman mungkin.",
                    breathingCue = "Napas hidung dalam dan teratur."
                ),
                ExerciseStep(
                    id = "pb_2",
                    nameEn = "Brisk Walking Interval",
                    subtitleId = "Jalan cepat bertempo untuk detak jantung sehat",
                    durationSeconds = 90,
                    restAfterSeconds = 20,
                    targetMuscles = "Heart, Legs & Calves",
                    instructionsId = listOf(
                        "Tingkatkan kecepatan langkah sehingga masih bisa berbicara singkat tetapi tidak bernyanyi.",
                        "Tekuk siku sekitar 90 derajat dan ayunkan aktif sejajar tubuh.",
                        "Pertahankan kecepatan konsisten hingga timer selesai."
                    ),
                    lowImpactMod = "Jika napas mulai terengah, turunkan kecepatan tanpa berhenti mendadak.",
                    breathingCue = "Tarik napas 2 langkah, hembuskan 2 langkah."
                ),
                ExerciseStep(
                    id = "pb_3",
                    nameEn = "Park Bench Step-Up",
                    subtitleId = "Naik-turun bangku taman atau anak tangga rendah",
                    durationSeconds = 45,
                    restAfterSeconds = 15,
                    targetMuscles = "Quads, Glutes & Balance",
                    instructionsId = listOf(
                        "Pilih anak tangga rendah atau trotoar taman yang stabil.",
                        "Naikkan kaki kanan lalu kiri, kemudian turun bergantian.",
                        "Ganti kaki pemimpin setiap 20 detik."
                    ),
                    lowImpactMod = "Gunakan langkah datar cepat (Side-to-Side Step) bila tidak ada pijakan rendah yang aman.",
                    breathingCue = "Hembuskan napas saat melangkah naik."
                ),
                ExerciseStep(
                    id = "pb_4",
                    nameEn = "Cool-Down Walk & Calf Stretch",
                    subtitleId = "Jalan lambat & peregangan betis akhir",
                    durationSeconds = 60,
                    restAfterSeconds = 0,
                    targetMuscles = "Calves & Cardiovascular Recovery",
                    instructionsId = listOf(
                        "Turunkan kecepatan jalan secara bertahap selama 30 detik.",
                        "Berhenti di dekat pohon atau bangku, dorong satu tumit ke belakang untuk meregangkan betis.",
                        "Tahan 15 detik di tiap sisi kaki."
                    ),
                    lowImpactMod = "Aman untuk semua kelompok usia.",
                    breathingCue = "Hembuskan napas perlahan untuk menurunkan detak jantung."
                )
            )
        ),
        SportProgram(
            id = "family_backyard_games",
            title = "Family Backyard Movement",
            tagline = "Gerak rekreasi ceria yang bisa diikuti anak, remaja, hingga orang tua bersama.",
            spaceCategory = SpaceCategory.PORCH_YARD,
            fitnessLevel = FitnessLevel.BEGINNER,
            durationMinutes = 12,
            estimatedCalories = 95,
            estimatedGymCostSavedIdr = 40000,
            sdg1Note = "Olahraga rekreasi keluarga tanpa biaya tiket wahana atau peralatan permainan mahal.",
            sdg3Note = "Membangun kebugaran fisik sekaligus kesehatan mental & ikatan sosial keluarga.",
            inclusivityBadges = listOf("Rp0 Biaya", "Semua Usia", "Rekreasi Keluarga", "Tanpa Alat"),
            steps = listOf(
                ExerciseStep(
                    id = "fb_1",
                    nameEn = "Side Step & Clap",
                    subtitleId = "Langkah samping ritmis bersama keluarga",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Coordination & Legs",
                    instructionsId = listOf(
                        "Melangkah ke kanan sambil tepuk tangan di depan dada, lalu melangkah ke kiri.",
                        "Jaga tempo ceria dan sinkron jika dilakukan beramai-ramai.",
                        "Tambahkan ayunan lutut ringan agar lebih seru."
                    ),
                    lowImpactMod = "Langkah kecil tanpa perlu menekuk lutut terlalu dalam.",
                    breathingCue = "Tersenyum dan bernapas bebas secara ritmis."
                ),
                ExerciseStep(
                    id = "fb_2",
                    nameEn = "Shadow Boxing Fun",
                    subtitleId = "Pukulan udara ringan untuk koordinasi & pelepas stres",
                    durationSeconds = 45,
                    restAfterSeconds = 15,
                    targetMuscles = "Arms, Shoulders & Core",
                    instructionsId = listOf(
                        "Buka kaki selebar bahu dengan satu kaki sedikit di depan.",
                        "Lontarkan pukulan lurus ringan bergantian ke udara dengan kontrol penuh.",
                        "Putar pinggul sedikit mengikuti arah pukulan."
                    ),
                    lowImpactMod = "Jaga siku tidak terkunci penuh saat meluruskan lengan.",
                    breathingCue = "Hembuskan napas pendek setiap melontarkan pukulan."
                ),
                ExerciseStep(
                    id = "fb_3",
                    nameEn = "Star Reach & Balance",
                    subtitleId = "Permainan keseimbangan satu kaki & jangkauan bintang",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Balance & Core Stability",
                    instructionsId = listOf(
                        "Angkat satu kaki sedikit dari tanah dan rentangkan kedua tangan seperti bintang.",
                        "Tahan keseimbangan selama 10 detik lalu ganti kaki.",
                        "Jadikan tantangan seru siapa paling stabil tanpa menurunkan kaki."
                    ),
                    lowImpactMod = "Sentuhkan ujung jari kaki ke lantai sebagai penyeimbang ringan.",
                    breathingCue = "Fokuskan pandangan pada satu titik di depan sambil bernapas tenang."
                ),
                ExerciseStep(
                    id = "fb_4",
                    nameEn = "Group Stretch Circle",
                    subtitleId = "Peregangan penutup melingkar",
                    durationSeconds = 45,
                    restAfterSeconds = 0,
                    targetMuscles = "Full Body Relaxation",
                    instructionsId = listOf(
                        "Berdiri melingkar atau sejajar, raihlah langit bersama-sama.",
                        "Condongkan tubuh perlahan ke kiri dan kanan untuk meregangkan bahu.",
                        "Akhiri dengan tepuk apresiasi untuk semua peserta."
                    ),
                    lowImpactMod = "Dapat diikuti dari posisi duduk oleh lansia.",
                    breathingCue = "Tarik napas panjang bersama-sama selama 4 detik."
                )
            )
        ),
        SportProgram(
            id = "express_5min_energy",
            title = "Express 5-Min Energy Boost",
            tagline = "Sesi super singkat di sela kerja/kuliah untuk mengusir kantuk tanpa keluar uang.",
            spaceCategory = SpaceCategory.NARROW_INDOOR,
            fitnessLevel = FitnessLevel.BEGINNER,
            durationMinutes = 5,
            estimatedCalories = 45,
            estimatedGymCostSavedIdr = 25000,
            sdg1Note = "Pengganti minuman energi berbayar dengan dorongan energi alami tanpa biaya.",
            sdg3Note = "Melancarkan aliran oksigen ke otak dan mengurangi kelelahan akibat layar gawai.",
            inclusivityBadges = listOf("Rp0 Biaya", "5 Menit", "Anti Ngantuk", "Ruang Sempit"),
            steps = listOf(
                ExerciseStep(
                    id = "ex_1",
                    nameEn = "Arm Swing & Heel Tap",
                    subtitleId = "Aktivasi cepat lengan & kaki",
                    durationSeconds = 40,
                    restAfterSeconds = 10,
                    targetMuscles = "Shoulders & Calves",
                    instructionsId = listOf(
                        "Ketukkan tumit ke depan bergantian sambil mengayunkan kedua lengan dari bawah ke depan.",
                        "Jaga tempo bersemangat namun terkontrol."
                    ),
                    lowImpactMod = "Gerakan alami tanpa hentakan.",
                    breathingCue = "Napas dalam dan menyegarkan."
                ),
                ExerciseStep(
                    id = "ex_2",
                    nameEn = "Step-Out Jacks",
                    subtitleId = "Kardio senyap tanpa suara untuk kamar/kos",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Full Body & Cardio",
                    instructionsId = listOf(
                        "Langkahkan kaki kanan ke samping sambil mengangkat tangan ke atas.",
                        "Kembali ke tengah, langsung ulangi ke sisi kiri.",
                        "Tanpa lompatan sehingga tidak bising."
                    ),
                    lowImpactMod = "Angkat tangan setinggi bahu jika bahu terasa kaku.",
                    breathingCue = "Hembuskan napas tiap kali kaki melangkah keluar."
                ),
                ExerciseStep(
                    id = "ex_3",
                    nameEn = "Standing Torso Crunch",
                    subtitleId = "Aktivasi otot inti posisi berdiri",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Core & Hip Flexors",
                    instructionsId = listOf(
                        "Letakkan jari di belakang telinga dengan siku terbuka.",
                        "Angkat lutut kanan menuju siku kiri secara menyilang (atau sejajar).",
                        "Ulangi bergantian dengan kontrol perut."
                    ),
                    lowImpactMod = "Angkat lutut cukup setinggi pinggang tanpa memaksakan sentuhan siku.",
                    breathingCue = "Hembuskan napas saat lutut dan siku bertemu."
                ),
                ExerciseStep(
                    id = "ex_4",
                    nameEn = "Chest Opener Cool-Down",
                    subtitleId = "Buka dada & relaksasi napas",
                    durationSeconds = 35,
                    restAfterSeconds = 0,
                    targetMuscles = "Chest & Posture",
                    instructionsId = listOf(
                        "Tautkan tangan di belakang punggung (atau raih sisi pinggang belakang).",
                        "Tarik bahu ke belakang dan buka dada selama 20 detik.",
                        "Lepaskan perlahan dengan napas panjang."
                    ),
                    lowImpactMod = "Pegang kedua siku di belakang bila jari sulit bertaut.",
                    breathingCue = "Tarik napas dalam memenuhi paru-paru."
                )
            )
        ),
        SportProgram(
            id = "evening_cooldown_stretch",
            title = "Evening Cool-Down Stretch",
            tagline = "Peregangan malam untuk meredakan ketegangan otot & meningkatkan kualitas tidur.",
            spaceCategory = SpaceCategory.NARROW_INDOOR,
            fitnessLevel = FitnessLevel.LOW_IMPACT,
            durationMinutes = 7,
            estimatedCalories = 32,
            estimatedGymCostSavedIdr = 25000,
            sdg1Note = "Pemulihan tubuh mandiri di rumah tanpa biaya terapi pijat atau kelas yoga berbayar.",
            sdg3Note = "Menurunkan hormon stres kortisol dan membantu kualitas istirahat malam (SDG 3).",
            inclusivityBadges = listOf("Rp0 Biaya", "Relaksasi", "Ramah Tidur", "Low-Impact"),
            steps = listOf(
                ExerciseStep(
                    id = "ec_1",
                    nameEn = "Slow Neck Release",
                    subtitleId = "Pelepasan ketegangan otot leher",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Neck & Trapezius",
                    instructionsId = listOf(
                        "Duduk atau berdiri rileks, miringkan kepala ke kanan perlahan.",
                        "Biarkan bahu kiri turun menjauh dari telinga, tahan 20 detik lalu ganti sisi."
                    ),
                    lowImpactMod = "Jangan menarik kepala terlalu keras dengan tangan.",
                    breathingCue = "Napas lambat dan dalam."
                ),
                ExerciseStep(
                    id = "ec_2",
                    nameEn = "Forward Fold Ragdoll",
                    subtitleId = "Peregangan punggung & paha belakang",
                    durationSeconds = 45,
                    restAfterSeconds = 10,
                    targetMuscles = "Hamstrings & Spine",
                    instructionsId = listOf(
                        "Berdiri selebar bahu dengan lutut ditekuk nyaman.",
                        "Bungkukkan tubuh ke depan perlahan, biarkan lengan menggantung rileks.",
                        "Bangkit perlahan ruas demi ruas agar tidak pusing."
                    ),
                    lowImpactMod = "Letakkan tangan di atas paha atau kursi jika punggung bawah sensitif.",
                    breathingCue = "Hembuskan napas panjang sambil merilekskan leher."
                ),
                ExerciseStep(
                    id = "ec_3",
                    nameEn = "Box Breathing Reset",
                    subtitleId = "Pernapasan kotak untuk ketenangan sistem saraf",
                    durationSeconds = 60,
                    restAfterSeconds = 0,
                    targetMuscles = "Mind & Nervous System",
                    instructionsId = listOf(
                        "Duduk nyaman dengan punggung tegak namun santai.",
                        "Tarik napas 4 detik, tahan 4 detik, hembuskan 4 detik, tahan kosong 4 detik.",
                        "Ulangi hingga tubuh terasa ringan dan siap beristirahat."
                    ),
                    lowImpactMod = "Kurangi hitungan menjadi 3 detik bila merasa sesak.",
                    breathingCue = "Fokus pada aliran udara yang masuk dan keluar secara tenang."
                )
            )
        )
    )

    fun recommendPrograms(criteria: FilterCriteria): List<RecommendedProgram> {
        val query = criteria.searchQuery.trim().lowercase()
        return programs
            .filter { program ->
                val matchesQuery = if (query.isEmpty()) true else {
                    program.title.lowercase().contains(query) ||
                        program.tagline.lowercase().contains(query) ||
                        program.inclusivityBadges.any { it.lowercase().contains(query) } ||
                        program.steps.any { it.nameEn.lowercase().contains(query) || it.subtitleId.lowercase().contains(query) }
                }
                val matchesLowImpact = if (criteria.lowImpactOnly) {
                    program.fitnessLevel == FitnessLevel.LOW_IMPACT || program.fitnessLevel == FitnessLevel.BEGINNER
                } else true
                val matchesDuration = criteria.maxDurationMinutes?.let { program.durationMinutes <= it } ?: true
                matchesQuery && matchesLowImpact && matchesDuration
            }
            .map { program ->
                var score = 70
                val reasons = mutableListOf<String>()

                if (criteria.selectedSpace == null || program.spaceCategory == criteria.selectedSpace) {
                    if (criteria.selectedSpace != null) {
                        score += 15
                        reasons.add("Cocok untuk ${program.spaceCategory.label}")
                    }
                } else {
                    score -= 20
                }

                if (criteria.selectedLevel == null || program.fitnessLevel == criteria.selectedLevel) {
                    if (criteria.selectedLevel != null) {
                        score += 12
                        reasons.add("Level ${program.fitnessLevel.label}")
                    }
                } else {
                    score -= 10
                }

                if (criteria.lowImpactOnly && program.fitnessLevel == FitnessLevel.LOW_IMPACT) {
                    score += 8
                    reasons.add("Ramah sendi")
                }

                if (reasons.isEmpty()) {
                    reasons.add("${program.durationMinutes} mnt • Rp0 tanpa alat")
                }

                RecommendedProgram(
                    program = program,
                    matchScore = score.coerceIn(50, 99),
                    matchReason = reasons.joinToString(" • ")
                )
            }
            .sortedByDescending { it.matchScore }
    }

    fun getProgramById(id: String): SportProgram {
        return programs.firstOrNull { it.id == id } ?: programs.first()
    }
}
