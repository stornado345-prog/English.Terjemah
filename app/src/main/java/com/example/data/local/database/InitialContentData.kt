package com.example.data.local.database

import com.example.data.local.database.entity.AchievementEntity
import com.example.data.local.database.entity.ConversationScenarioEntity
import com.example.data.local.database.entity.DailyLessonEntity
import com.example.data.local.database.entity.GrammarLessonEntity
import com.example.data.local.database.entity.QuizQuestionEntity
import com.example.data.local.database.entity.ReadingLessonEntity
import com.example.data.local.database.entity.UserProfileEntity
import com.example.data.local.database.entity.VocabularyEntity

object InitialContentData {

    fun getDefaultProfile(): UserProfileEntity {
        return UserProfileEntity(
            id = 1,
            name = "Siswa EnglishFlow",
            level = "A1",
            targetGoal = "Daily Conversation",
            dailyGoalMinutes = 15,
            dailyMinutesLearned = 8,
            xp = 250,
            streakDays = 3,
            isOnboarded = false,
            soundEnabled = true,
            ttsSpeed = 1.0f
        )
    }

    fun getInitialVocabularies(): List<VocabularyEntity> = listOf(
        // Daily Life
        VocabularyEntity(
            word = "Habit",
            indonesianTranslation = "Kebiasaan",
            ipa = "/ˈhæb.ɪt/",
            partOfSpeech = "Noun",
            exampleEn = "Drinking warm water in the morning is a healthy habit.",
            exampleId = "Minum air hangat di pagi hari adalah kebiasaan sehat.",
            category = "Daily Life",
            level = "A1"
        ),
        VocabularyEntity(
            word = "Schedule",
            indonesianTranslation = "Jadwal",
            ipa = "/ˈskedʒ.uːl/",
            partOfSpeech = "Noun",
            exampleEn = "I need to check my work schedule for tomorrow.",
            exampleId = "Saya perlu memeriksa jadwal kerja saya untuk besok.",
            category = "Daily Life",
            level = "A1"
        ),
        VocabularyEntity(
            word = "Wake up",
            indonesianTranslation = "Bangun tidur",
            ipa = "/weɪk ʌp/",
            partOfSpeech = "Verb",
            exampleEn = "I usually wake up at six o'clock every morning.",
            exampleId = "Saya biasanya bangun tidur pukul enam setiap pagi.",
            category = "Daily Life",
            level = "A1"
        ),
        VocabularyEntity(
            word = "Commute",
            indonesianTranslation = "Perjalanan pulang-pergi kerja",
            ipa = "/kəˈmjuːt/",
            partOfSpeech = "Noun / Verb",
            exampleEn = "Her daily commute takes forty-five minutes by train.",
            exampleId = "Perjalanan pulang-pergi kerjanya memakan waktu empat puluh lima menit dengan kereta.",
            category = "Daily Life",
            level = "B1"
        ),

        // Family
        VocabularyEntity(
            word = "Sibling",
            indonesianTranslation = "Saudara kandung",
            ipa = "/ˈsɪb.lɪŋ/",
            partOfSpeech = "Noun",
            exampleEn = "Do you have any brothers or sisters as siblings?",
            exampleId = "Apakah kamu memiliki saudara kandung?",
            category = "Family",
            level = "A1"
        ),
        VocabularyEntity(
            word = "Relative",
            indonesianTranslation = "Kerabat / Sanak saudara",
            ipa = "/ˈrel.ə.tɪv/",
            partOfSpeech = "Noun",
            exampleEn = "We visited our relatives in Bandung during the holiday.",
            exampleId = "Kami mengunjungi kerabat kami di Bandung selama liburan.",
            category = "Family",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Ancestor",
            indonesianTranslation = "Leluhur / Nenek moyang",
            ipa = "/ˈæn.ses.tər/",
            partOfSpeech = "Noun",
            exampleEn = "Their ancestors came from Sumatra hundreds of years ago.",
            exampleId = "Leluhur mereka datang dari Sumatra ratusan tahun yang lalu.",
            category = "Family",
            level = "B1"
        ),

        // Food
        VocabularyEntity(
            word = "Delicious",
            indonesianTranslation = "Lezat / Enak",
            ipa = "/dɪˈlɪʃ.əs/",
            partOfSpeech = "Adjective",
            exampleEn = "This traditional soup is very delicious.",
            exampleId = "Sup tradisional ini sangat lezat.",
            category = "Food",
            level = "A1"
        ),
        VocabularyEntity(
            word = "Ingredient",
            indonesianTranslation = "Bahan makanan / Komposisi",
            ipa = "/ɪnˈɡriː.di.ənt/",
            partOfSpeech = "Noun",
            exampleEn = "Fresh garlic is a key ingredient in Indonesian cooking.",
            exampleId = "Bawang putih segar adalah bahan utama dalam masakan Indonesia.",
            category = "Food",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Beverage",
            indonesianTranslation = "Minuman",
            ipa = "/ˈbev.ər.ɪdʒ/",
            partOfSpeech = "Noun",
            exampleEn = "Hot tea is my favorite beverage after dinner.",
            exampleId = "Teh panas adalah minuman favorit saya setelah makan malam.",
            category = "Food",
            level = "B1"
        ),

        // Travel
        VocabularyEntity(
            word = "Destination",
            indonesianTranslation = "Tujuan perjalanan",
            ipa = "/ˌdes.tɪˈneɪ.ʃən/",
            partOfSpeech = "Noun",
            exampleEn = "Bali is one of the most popular destinations in Asia.",
            exampleId = "Bali adalah salah satu tujuan perjalanan paling populer di Asia.",
            category = "Travel",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Luggage",
            indonesianTranslation = "Bagasi / Barang bawaan",
            ipa = "/ˈlʌɡ.ɪdʒ/",
            partOfSpeech = "Noun",
            exampleEn = "Please keep your luggage with you at the terminal.",
            exampleId = "Harap simpan bagasi Anda bersama Anda di terminal.",
            category = "Travel",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Itinerary",
            indonesianTranslation = "Rencana perjalanan / Jadwal tur",
            ipa = "/aɪˈtɪn.ər.ər.i/",
            partOfSpeech = "Noun",
            exampleEn = "We prepared a detailed itinerary for our 5-day trip to Lombok.",
            exampleId = "Kami menyiapkan rencana perjalanan rinci untuk trip 5 hari kami ke Lombok.",
            category = "Travel",
            level = "B1"
        ),

        // Work
        VocabularyEntity(
            word = "Colleague",
            indonesianTranslation = "Rekan kerja",
            ipa = "/ˈkɒl.iːɡ/",
            partOfSpeech = "Noun",
            exampleEn = "My colleague helped me finish the financial report.",
            exampleId = "Rekan kerja saya membantu saya menyelesaikan laporan keuangan.",
            category = "Work",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Deadline",
            indonesianTranslation = "Batas waktu",
            ipa = "/ˈded.laɪn/",
            partOfSpeech = "Noun",
            exampleEn = "The project deadline is this Friday at 5 PM.",
            exampleId = "Batas waktu proyek ini adalah Jumat ini jam 5 sore.",
            category = "Work",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Accomplish",
            indonesianTranslation = "Mencapai / Menyelesaikan",
            ipa = "/əˈkʌm.plɪʃ/",
            partOfSpeech = "Verb",
            exampleEn = "We accomplished all our quarterly targets successfully.",
            exampleId = "Kami menyelesaikan semua target kuartal kami dengan sukses.",
            category = "Work",
            level = "B2"
        ),

        // Technology
        VocabularyEntity(
            word = "Artificial Intelligence",
            indonesianTranslation = "Kecerdasan Buatan (AI)",
            ipa = "/ˌɑː.tɪ.fɪʃ.əl ɪnˈtel.ɪ.dʒəns/",
            partOfSpeech = "Noun",
            exampleEn = "Artificial intelligence is transforming how we learn languages.",
            exampleId = "Kecerdasan buatan sedang mengubah cara kita belajar bahasa.",
            category = "Technology",
            level = "B1"
        ),
        VocabularyEntity(
            word = "Algorithm",
            indonesianTranslation = "Algoritma",
            ipa = "/ˈæl.ɡə.rɪ.ðəm/",
            partOfSpeech = "Noun",
            exampleEn = "The recommendation algorithm suggests lessons based on your pace.",
            exampleId = "Algoritma rekomendasi menyarankan pelajaran berdasarkan kecepatan Anda.",
            category = "Technology",
            level = "B2"
        ),
        VocabularyEntity(
            word = "Device",
            indonesianTranslation = "Perangkat",
            ipa = "/dɪˈvaɪs/",
            partOfSpeech = "Noun",
            exampleEn = "You can sync your progress across multiple devices.",
            exampleId = "Anda dapat menyelaraskan kemajuan Anda di berbagai perangkat.",
            category = "Technology",
            level = "A2"
        ),

        // Feelings & Emotions
        VocabularyEntity(
            word = "Grateful",
            indonesianTranslation = "Bersyukur / Berterima kasih",
            ipa = "/ˈɡreɪt.fəl/",
            partOfSpeech = "Adjective",
            exampleEn = "I am grateful for all the support my family gave me.",
            exampleId = "Saya bersyukur atas semua dukungan yang diberikan keluarga saya.",
            category = "Feelings",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Overwhelmed",
            indonesianTranslation = "Kewalahan",
            ipa = "/ˌəʊ.vəˈwelmd/",
            partOfSpeech = "Adjective",
            exampleEn = "Take a short break if you feel overwhelmed by the tasks.",
            exampleId = "Ambil istirahat sejenak jika Anda merasa kewalahan dengan tugas-tugas itu.",
            category = "Feelings",
            level = "B2"
        ),
        VocabularyEntity(
            word = "Enthusiastic",
            indonesianTranslation = "Antusias / Bersemangat",
            ipa = "/ɪnˌθjuː.ziˈæs.tɪk/",
            partOfSpeech = "Adjective",
            exampleEn = "The students are very enthusiastic about learning English.",
            exampleId = "Para siswa sangat antusias belajar Bahasa Inggris.",
            category = "Feelings",
            level = "B1"
        ),

        // Weather
        VocabularyEntity(
            word = "Humid",
            indonesianTranslation = "Lembap",
            ipa = "/ˈhjuː.mɪd/",
            partOfSpeech = "Adjective",
            exampleEn = "The tropical weather in Jakarta can be quite humid.",
            exampleId = "Cuaca tropis di Jakarta bisa sangat lembap.",
            category = "Weather",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Drizzle",
            indonesianTranslation = "Gerimis",
            ipa = "/ˈdrɪz.əl/",
            partOfSpeech = "Noun / Verb",
            exampleEn = "It began to drizzle right as we left the cafe.",
            exampleId = "Hujan mulai gerimis tepat saat kami meninggalkan kafe.",
            category = "Weather",
            level = "B1"
        ),

        // Business
        VocabularyEntity(
            word = "Negotiate",
            indonesianTranslation = "Bernegosiasi",
            ipa = "/nəˈɡəʊ.ʃi.eɪt/",
            partOfSpeech = "Verb",
            exampleEn = "They managed to negotiate a better contract price.",
            exampleId = "Mereka berhasil menegosiasikan harga kontrak yang lebih baik.",
            category = "Business",
            level = "B2"
        ),
        VocabularyEntity(
            word = "Revenue",
            indonesianTranslation = "Pendapatan / Omset",
            ipa = "/ˈrev.ən.juː/",
            partOfSpeech = "Noun",
            exampleEn = "The company saw a 20% increase in total revenue this year.",
            exampleId = "Perusahaan melihat peningkatan 20% dalam total pendapatan tahun ini.",
            category = "Business",
            level = "B2"
        ),
        VocabularyEntity(
            word = "Feasibility",
            indonesianTranslation = "Kelayakan",
            ipa = "/ˌfiː.zəˈbɪl.ə.ti/",
            partOfSpeech = "Noun",
            exampleEn = "We conducted a feasibility study before launching the product.",
            exampleId = "Kami melakukan studi kelayakan sebelum meluncurkan produk.",
            category = "Business",
            level = "C1"
        ),

        // Common Verbs
        VocabularyEntity(
            word = "Improve",
            indonesianTranslation = "Meningkatkan / Memperbaiki",
            ipa = "/ɪmˈpruːv/",
            partOfSpeech = "Verb",
            exampleEn = "Practice speaking every day to improve your fluency.",
            exampleId = "Berlatihlah berbicara setiap hari untuk meningkatkan kefasihan Anda.",
            category = "Common Verbs",
            level = "A2"
        ),
        VocabularyEntity(
            word = "Achieve",
            indonesianTranslation = "Mencapai / Meraih",
            ipa = "/əˈtʃiːv/",
            partOfSpeech = "Verb",
            exampleEn = "With discipline, you will achieve your learning goals.",
            exampleId = "Dengan disiplin, Anda akan mencapai tujuan belajar Anda.",
            category = "Common Verbs",
            level = "B1"
        ),
        VocabularyEntity(
            word = "Facilitate",
            indonesianTranslation = "Memfasilitasi / Mempermudah",
            ipa = "/fəˈsɪl.ɪ.teɪt/",
            partOfSpeech = "Verb",
            exampleEn = "Modern apps facilitate seamless language learning.",
            exampleId = "Aplikasi modern memfasilitasi pembelajaran bahasa yang mulus.",
            category = "Common Verbs",
            level = "C1"
        ),

        // Adjectives
        VocabularyEntity(
            word = "Essential",
            indonesianTranslation = "Sangat penting / Mendasar",
            ipa = "/ɪˈsen.ʃəl/",
            partOfSpeech = "Adjective",
            exampleEn = "Vocabulary is essential for mastering any new language.",
            exampleId = "Kosakata sangat penting untuk menguasai bahasa baru.",
            category = "Adjectives",
            level = "B1"
        ),
        VocabularyEntity(
            word = "Versatile",
            indonesianTranslation = "Serbaguna / Fleksibel",
            ipa = "/ˈvɜː.sə.taɪl/",
            partOfSpeech = "Adjective",
            exampleEn = "She is a versatile professional who adapts quickly.",
            exampleId = "Dia adalah profesional serbaguna yang beradaptasi dengan cepat.",
            category = "Adjectives",
            level = "B2"
        ),
        VocabularyEntity(
            word = "Profound",
            indonesianTranslation = "Mendalam / Signifikan",
            ipa = "/prəˈfaʊnd/",
            partOfSpeech = "Adjective",
            exampleEn = "His speech had a profound impact on all attendees.",
            exampleId = "Pidatonya memiliki dampak yang mendalam pada semua hadirin.",
            category = "Adjectives",
            level = "C1"
        ),

        // Shopping & School
        VocabularyEntity(
            word = "Discount",
            indonesianTranslation = "Potongan harga / Diskon",
            ipa = "/ˈdɪs.kaʊnt/",
            partOfSpeech = "Noun",
            exampleEn = "They offered a twenty percent discount for early buyers.",
            exampleId = "Mereka menawarkan diskon dua puluh persen untuk pembeli awal.",
            category = "Shopping",
            level = "A1"
        ),
        VocabularyEntity(
            word = "Curriculum",
            indonesianTranslation = "Kurikulum",
            ipa = "/kəˈrɪk.jə.ləm/",
            partOfSpeech = "Noun",
            exampleEn = "The school updated its English curriculum this semester.",
            exampleId = "Sekolah memperbarui kurikulum Bahasa Inggrisnya semester ini.",
            category = "School",
            level = "B2"
        ),
        VocabularyEntity(
            word = "Comprehension",
            indonesianTranslation = "Pemahaman",
            ipa = "/ˌkɒm.prɪˈhen.ʃən/",
            partOfSpeech = "Noun",
            exampleEn = "Reading short stories helps test your reading comprehension.",
            exampleId = "Membaca cerita pendek membantu menguji pemahaman membaca Anda.",
            category = "School",
            level = "B1"
        )
    )

    fun getInitialGrammarLessons(): List<GrammarLessonEntity> = listOf(
        // Beginner (A1 - A2)
        GrammarLessonEntity(
            title = "Pronouns (Kata Ganti)",
            category = "Beginner",
            level = "A1",
            indonesianExplanation = "Pronoun adalah kata yang digunakan untuk menggantikan kata benda (noun) seperti orang, benda, atau hewan agar kalimat tidak berulang-ulang. Di Bahasa Inggris, bentuk pronoun berubah sesuai posisinya: Subject (I, You, They, We, He, She, It) dan Object (me, you, them, us, him, her, it).",
            formula = "Subject Pronoun + Verb + Object Pronoun\nContoh: She (Subj) calls him (Obj).",
            positiveExample = "They visit us every weekend.",
            negativeExample = "He does not know them very well.",
            questionExample = "Did she tell you the good news?",
            commonMistakes = "❌ 'Her is my best friend.'\n✅ 'She is my best friend.' (Gunakan Subject pronoun di awal kalimat)\n\n❌ 'Give that book to I.'\n✅ 'Give that book to me.' (Gunakan Object pronoun setelah kata kerja/preposisi)",
            indonesianNotes = "Ingat: 'He' untuk laki-laki, 'She' untuk perempuan, 'It' untuk benda/hewan tunggal, 'They' untuk jamak.",
            isCompleted = true,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "To Be (Am, Is, Are)",
            category = "Beginner",
            level = "A1",
            indonesianExplanation = "To Be digunakan sebagai kata kerja penghubung dalam kalimat nominal (kalimat tanpa kata kerja tindakan), biasanya menghubungkan subjek dengan kata sifat (adjective), kata benda (noun), atau keterangan tempat (preposition).",
            formula = "(+) Subject + To Be (am/is/are) + Complement\n(-) Subject + To Be + not + Complement\n(?) To Be + Subject + Complement?",
            positiveExample = "I am ready for the interview.",
            negativeExample = "She is not at home right now.",
            questionExample = "Are they excited about the journey?",
            commonMistakes = "❌ 'I is student.'\n✅ 'I am a student.'\n\n❌ 'He am tired.'\n✅ 'He is tired.'",
            indonesianNotes = "Pasangan To Be:\n• I → am\n• He / She / It / Singular → is\n• You / They / We / Plural → are",
            isCompleted = true,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Simple Present Tense",
            category = "Beginner",
            level = "A1",
            indonesianExplanation = "Simple Present Tense digunakan untuk menyatakan kebiasaan (habit), fakta umum (general truth), atau rutinitas sehari-hari. Jika subjeknya orang ketiga tunggal (He, She, It), kata kerja (verb) ditambahkan akhiran -s atau -es.",
            formula = "(+) S + V1 (s/es) + O\n(-) S + do/does + not + V1 + O\n(?) Do/Does + S + V1 + O?",
            positiveExample = "She works at an international school.",
            negativeExample = "I do not drink coffee at night.",
            questionExample = "Do you speak English every day?",
            commonMistakes = "❌ 'She work every day.'\n✅ 'She works every day.' (Tambahkan -s untuk He/She/It)\n\n❌ 'He doesn't works here.'\n✅ 'He doesn't work here.' (Setelah does/doesn't, kata kerja kembali ke bentuk dasar V1)",
            indonesianNotes = "Gunakan time signals seperti: always, usually, often, sometimes, every day, once a week.",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Present Continuous Tense",
            category = "Beginner",
            level = "A1",
            indonesianExplanation = "Present Continuous digunakan untuk menggambarkan aktivitas yang sedang berlangsung tepat saat kita berbicara (right now) atau situasi sementara (temporary situation).",
            formula = "(+) Subject + am/is/are + V-ing + Object\n(-) Subject + am/is/are + not + V-ing\n(?) Am/Is/Are + Subject + V-ing?",
            positiveExample = "We are studying English grammar right now.",
            negativeExample = "He is not watching television at the moment.",
            questionExample = "Are you listening to the teacher?",
            commonMistakes = "❌ 'I studying now.' (Kurang To Be)\n✅ 'I am studying now.'\n\n❌ 'I am knowing him.' (Stative verbs seperti know, love, believe umumnya tidak pakai -ing)\n✅ 'I know him.'",
            indonesianNotes = "Kata penunjuk waktu: now, right now, at the moment, currently, look!, listen!",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Simple Past Tense",
            category = "Beginner",
            level = "A2",
            indonesianExplanation = "Simple Past Tense digunakan untuk membicarakan peristiwa atau aksi yang sudah selesai terjadi di masa lampau pada waktu tertentu (yesterday, last night, two years ago). Menggunakan kata kerja bentuk kedua (Verb 2).",
            formula = "(+) S + V2 + O\n(-) S + did not + V1 + O\n(?) Did + S + V1 + O?",
            positiveExample = "They visited the national museum yesterday.",
            negativeExample = "I did not receive your email this morning.",
            questionExample = "Did you finish the homework last night?",
            commonMistakes = "❌ 'I didn't saw him yesterday.'\n✅ 'I didn't see him yesterday.' (Setelah did/didn't, kembali ke Verb 1)\n\n❌ 'He go to Bali last week.'\n✅ 'He went to Bali last week.' (Past tense wajib V2)",
            indonesianNotes = "Ada Regular Verbs (tambah -ed: walk → walked) dan Irregular Verbs (berubah bentuk: go → went, see → saw, buy → bought).",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Simple Future Tense (Will & Be Going To)",
            category = "Beginner",
            level = "A2",
            indonesianExplanation = "Simple Future digunakan untuk menyatakan hal yang akan terjadi di masa depan. 'Will' dipakai untuk keputusan spontan, janji, atau prediksi. 'Be going to' dipakai untuk rencana yang sudah diputuskan sebelumnya atau prediksi dengan bukti nyata.",
            formula = "(+) S + will + V1 ATAU S + is/am/are + going to + V1\n(-) S + will not (won't) + V1\n(?) Will + S + V1?",
            positiveExample = "I will help you with your baggage.",
            negativeExample = "We will not cancel our trip.",
            questionExample = "Are you going to attend the seminar tomorrow?",
            commonMistakes = "❌ 'I will going tomorrow.'\n✅ 'I will go tomorrow.' atau 'I am going to go tomorrow.'",
            indonesianNotes = "'Will not' sering disingkat menjadi 'won't'.",
            isCompleted = false,
            isLocked = false
        ),

        // Intermediate (B1 - B2)
        GrammarLessonEntity(
            title = "Present Perfect Tense",
            category = "Intermediate",
            level = "B1",
            indonesianExplanation = "Present Perfect Tense menghubungkan masa lalu dengan masa sekarang. Digunakan untuk: (1) Pengalaman hidup tanpa waktu spesifik, (2) Aktivitas yang dimulai di masa lalu dan masih berlangsung hingga sekarang, (3) Aksi yang baru saja selesai tapi dampaknya terasa.",
            formula = "(+) S + have/has + V3 (Past Participle)\n(-) S + have/has + not + V3\n(?) Have/Has + S + V3?",
            positiveExample = "I have lived in Jakarta for five years.",
            negativeExample = "She has not visited England yet.",
            questionExample = "Have you ever tried traditional Rendang?",
            commonMistakes = "❌ 'I have saw that movie yesterday.' (Jika ada keterangan waktu lampau spesifik 'yesterday', gunakan Simple Past: 'I saw...')\n✅ 'I have seen that movie.'\n\n❌ 'She have worked here.'\n✅ 'She has worked here.'",
            indonesianNotes = "'Since' menunjukkan titik awal waktu (since 2018), sedangkan 'For' menunjukkan durasi (for 3 months).",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Past Continuous Tense",
            category = "Intermediate",
            level = "B1",
            indonesianExplanation = "Past Continuous menggambarkan kejadian yang sedang berlangsung di masa lampau ketika ada kejadian lain yang memotongnya (menggunakan when + simple past) atau dua kejadian berlangsung bersamaan (while + past continuous).",
            formula = "(+) S + was/were + V-ing\n(-) S + was/were + not + V-ing\n(?) Was/Were + S + V-ing?",
            positiveExample = "I was reading a book when the phone rang.",
            negativeExample = "They were not sleeping when the storm arrived.",
            questionExample = "What were you doing at 8 PM last night?",
            commonMistakes = "❌ 'When I was sleep, he came.'\n✅ 'When I was sleeping, he came.'",
            indonesianNotes = "Was untuk I, He, She, It. Were untuk You, We, They.",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Modal Verbs (Can, Could, Should, Must)",
            category = "Intermediate",
            level = "B1",
            indonesianExplanation = "Modal auxiliary verbs digunakan untuk menyatakan kemampuan (ability), izin (permission), saran (advice), keharusan (obligation), dan kemungkinan (possibility). Setelah modal verb, kata kerja selalu dalam bentuk dasar V1 tanpa 'to' atau akhiran '-s'.",
            formula = "Subject + Modal + V1 (Base Form) + Object\nContoh: You should drink more water.",
            positiveExample = "You should practice speaking English every day.",
            negativeExample = "Visitors must not take photos inside the gallery.",
            questionExample = "Could you please explain that rule again?",
            commonMistakes = "❌ 'He can speaks three languages.'\n✅ 'He can speak three languages.' (Tanpa -s setelah modal)\n\n❌ 'You must to submit the report.'\n✅ 'You must submit the report.' (Tanpa 'to')",
            indonesianNotes = "Should = saran (sebaiknya), Must = keharusan mutlak (harus), Can/Could = kemampuan/kesopanan.",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Conditionals Type 1 & 2",
            category = "Intermediate",
            level = "B2",
            indonesianExplanation = "Kalimat Pengandaian (Conditionals). Type 1: Situasi nyata/mungkin terjadi di masa depan (If + Simple Present, S + will + V1). Type 2: Situasi tidak nyata/khayalan saat ini (If + Simple Past, S + would + V1).",
            formula = "Type 1: If + S + V1, S + will + V1\nType 2: If + S + V2 (were), S + would + V1",
            positiveExample = "If you study consistently, you will master English quickly.",
            negativeExample = "If I had more free time, I would travel around the world.",
            questionExample = "What would you do if you won the scholarship?",
            commonMistakes = "❌ 'If it will rain, I stay home.'\n✅ 'If it rains, I will stay home.'\n\n❌ 'If I was you, I would accept.'\n✅ 'If I were you, I would accept.' (Gunakan 'were' untuk semua subjek di formal Type 2)",
            indonesianNotes = "Type 1 = realistis; Type 2 = berandai-andai yang bertentangan dengan kenyataan saat ini.",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Passive Voice (Kalimat Pasif)",
            category = "Intermediate",
            level = "B2",
            indonesianExplanation = "Passive Voice digunakan ketika fokus kalimat adalah penerima aksi atau aksinya itu sendiri, bukan siapa yang melakukan aksi. Dibentuk dengan rumus To Be + Verb 3.",
            formula = "Subject (Object asli) + To Be (sesuai tense) + V3 (Past Participle) + (by Agent)\nContoh: English is spoken worldwide.",
            positiveExample = "The new mobile application was developed by local engineers.",
            negativeExample = "The confidential documents were not shared with the public.",
            questionExample = "Has the final invoice been paid by the client?",
            commonMistakes = "❌ 'The car is clean yesterday.'\n✅ 'The car was cleaned yesterday.' (Perhatikan To Be lampau dan Verb 3)",
            indonesianNotes = "Aktif: 'He wrote the report' → Pasif: 'The report was written by him'.",
            isCompleted = false,
            isLocked = false
        ),

        // Advanced (C1 - C2)
        GrammarLessonEntity(
            title = "Relative Clauses (Who, Which, That, Whose)",
            category = "Advanced",
            level = "C1",
            indonesianExplanation = "Relative Clauses memberikan informasi tambahan tentang kata benda. 'Who' untuk orang, 'Which' untuk benda/hewan, 'Whose' untuk kepemilikan, dan 'That' untuk klausa pembatas (defining clauses).",
            formula = "Noun + Relative Pronoun + Clause\nContoh: The mentor who taught me English was very patient.",
            positiveExample = "The professor whose research won the award gave a memorable keynote speech.",
            negativeExample = "This is not the strategy which our leadership had recommended.",
            questionExample = "Do you know the architect who designed this sustainable tower?",
            commonMistakes = "❌ 'The person which called you left a message.'\n✅ 'The person who called you left a message.' (Gunakan who untuk orang)",
            indonesianNotes = "Defining clause tidak pakai koma; Non-defining clause (informasi ekstra) memakai koma.",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Inversion for Emphasis",
            category = "Advanced",
            level = "C1",
            indonesianExplanation = "Inversion adalah pembalikan urutan subjek dan kata kerja bantu (auxiliary verb) setelah ungkapan negatif atau pembatas di awal kalimat (Rarely, Seldom, Never, Under no circumstances, Not only... but also) untuk memberikan penekanan dramatis atau gaya bahasa formal.",
            formula = "Negative Adverbial + Auxiliary Verb + Subject + Main Verb\nContoh: Rarely have I seen such dedication.",
            positiveExample = "Never before have we witnessed such rapid advancement in educational technology.",
            negativeExample = "Under no circumstances should sensitive credentials be stored in source code.",
            questionExample = "Not only did he complete the project early, but he also exceeded all metrics.",
            commonMistakes = "❌ 'Rarely I have seen such things.'\n✅ 'Rarely have I seen such things.' (Auxiliary verb mendahului subjek)",
            indonesianNotes = "Struktur ini sering muncul di tes TOEFL/IELTS tingkat lanjut dan penulisan formal.",
            isCompleted = false,
            isLocked = false
        ),
        GrammarLessonEntity(
            title = "Mixed Conditionals",
            category = "Advanced",
            level = "C2",
            indonesianExplanation = "Mixed Conditionals menggabungkan klausa pengandaian masa lampau (Past) dengan akibat masa kini (Present), atau sebaliknya. Contoh: Jika di masa lalu saya belajar giat (Past), sekarang saya sudah fasih (Present).",
            formula = "Past Condition → Present Result: If + S + had + V3, S + would + V1\nPresent Condition → Past Result: If + S + were/V2, S + would have + V3",
            positiveExample = "If I had moved to Australia three years ago, I would be working in Melbourne right now.",
            negativeExample = "If she were not so diligent, she would not have achieved that prestigious scholarship.",
            questionExample = "If you had chosen a different career path, where would you be living today?",
            commonMistakes = "❌ 'If I had studied harder, I would have been happy today.'\n✅ 'If I had studied harder, I would be happy today.' (Untuk akibat saat ini, pakai would + V1)",
            indonesianNotes = "Sangat berguna untuk mengekspresikan refleksi hidup mendalam dan analisis tingkat lanjut.",
            isCompleted = false,
            isLocked = false
        )
    )

    fun getInitialReadingLessons(): List<ReadingLessonEntity> = listOf(
        ReadingLessonEntity(
            title = "A Morning Routine in Jakarta",
            level = "A1",
            category = "Daily Life",
            contentEn = "Budi is a software developer living in Jakarta. Every morning, he wakes up at six o'clock. First, he drinks a tall glass of warm water and exercises for fifteen minutes. Then, he prepares a simple breakfast of fried rice and hot tea. At seven o'clock, he rides his motorcycle to the office. Budi enjoys starting his day with positive energy because it helps him stay productive throughout the busy day.",
            contentId = "Budi adalah seorang pengembang perangkat lunak yang tinggal di Jakarta. Setiap pagi, ia bangun pukul enam. Pertama, ia meminum segelas air hangat dan berolahraga selama lima belas menit. Kemudian, ia menyiapkan sarapan sederhana berupa nasi goreng dan teh panas. Pada pukul tujuh, ia mengendarai sepeda motornya ke kantor. Budi senang memulai harinya dengan energi positif karena membantunya tetap produktif sepanjang hari yang sibuk.",
            keyVocabulary = "Software developer (pengembang perangkat lunak), Productive (produktif), Throughout (sepanjang), Warm water (air hangat)",
            grammarNotes = "Teks ini menggunakan Simple Present Tense untuk menceritakan rutinitas sehari-hari (wakes up, drinks, prepares, enjoys).",
            question = "What time does Budi leave for his office?",
            optionA = "At six o'clock",
            optionB = "At seven o'clock",
            optionC = "At eight o'clock",
            optionD = "At fifteen minutes past six",
            correctAnswer = "At seven o'clock",
            isCompleted = true
        ),
        ReadingLessonEntity(
            title = "The Wonder of Raja Ampat",
            level = "A2",
            category = "Travel & Nature",
            contentEn = "Raja Ampat is an archipelago located in West Papua, Indonesia. It is famous around the world for its breathtaking marine life, crystal-clear turquoise waters, and lush green coral islands. Divers from many countries travel thousands of miles to explore the vibrant coral reefs, which are home to over a thousand species of tropical fish. Local conservationists work hard to protect this precious sanctuary so future generations can marvel at its natural beauty.",
            contentId = "Raja Ampat adalah kepulauan yang terletak di Papua Barat, Indonesia. Tempat ini terkenal di seluruh dunia karena kehidupan lautnya yang menakjubkan, air biru kehijauan yang jernih, dan pulau karang hijau yang subur. Para penyelam dari berbagai negara bepergian ribuan mil untuk menjelajahi terumbu karang yang hidup, yang menjadi rumah bagi lebih dari seribu spesies ikan tropis. Para aktivis konservasi lokal bekerja keras melindungi suaka berharga ini agar generasi mendatang dapat mengagumi keindahan alamnya.",
            keyVocabulary = "Archipelago (kepulauan), Breathtaking (sangat menakjubkan), Coral reef (terumbu karang), Sanctuary (suaka/tempat perlindungan)",
            grammarNotes = "Perhatikan penggunaan adjective descriptive seperti 'crystal-clear turquoise waters' dan relative clause 'which are home to...'.",
            question = "Why do international divers travel to Raja Ampat?",
            optionA = "To build modern hotels",
            optionB = "To explore vibrant coral reefs and marine life",
            optionC = "To study software development",
            optionD = "To organize motorcycle races",
            correctAnswer = "To explore vibrant coral reefs and marine life",
            isCompleted = false
        ),
        ReadingLessonEntity(
            title = "The Power of Lifelong Learning",
            level = "B1",
            category = "Education",
            contentEn = "In today's fast-paced digital world, acquiring new skills is no longer just an advantage—it has become a necessity. Learning a foreign language like English opens doors to global career opportunities, fosters cross-cultural empathy, and enhances cognitive flexibility. Experts recommend dedicating at least fifteen minutes each day to deliberate practice. By building consistent daily habits, learners can achieve remarkable fluency over time without feeling overwhelmed.",
            contentId = "Di dunia digital yang bergerak cepat saat ini, memperoleh keterampilan baru bukan lagi sekadar keuntungan—melainkan telah menjadi keharusan. Mempelajari bahasa asing seperti Bahasa Inggris membuka pintu ke peluang karir global, memupuk empati lintas budaya, dan meningkatkan fleksibilitas kognitif. Para ahli menyarankan untuk mendedikasikan setidaknya lima belas menit setiap hari untuk latihan terarah. Dengan membangun kebiasaan harian yang konsisten, para pembelajar dapat mencapai kefasihan luar biasa seiring waktu tanpa merasa kewalahan.",
            keyVocabulary = "Fast-paced (bergerak cepat), Necessity (keharusan), Empathy (empati), Deliberate practice (latihan terarah), Fluency (kefasihan)",
            grammarNotes = "Menggunakan gerund sebagai subjek kalimat: 'Learning a foreign language opens doors...' dan modal verbs.",
            question = "How much daily practice do experts recommend for steady progress?",
            optionA = "Five hours without pause",
            optionB = "At least fifteen minutes of deliberate practice",
            optionC = "Only on weekends",
            optionD = "Once every month",
            correctAnswer = "At least fifteen minutes of deliberate practice",
            isCompleted = false
        ),
        ReadingLessonEntity(
            title = "Artificial Intelligence in Modern Healthcare",
            level = "B2",
            category = "Technology",
            contentEn = "Artificial intelligence is fundamentally revolutionizing diagnostic medicine. Advanced deep learning models are now capable of analyzing medical imaging—such as X-rays and MRI scans—with accuracy rates comparable to veteran radiologists. Moreover, predictive algorithms can detect subtle patterns in patient data hours before clinical symptoms manifest, allowing healthcare providers to intervene proactively. However, ethicists emphasize that AI must augment human medical judgment rather than replace compassionate human bedside care.",
            contentId = "Kecerdasan buatan secara mendasar merevolusi ilmu kedokteran diagnostik. Model deep learning canggih kini mampu menganalisis pencitraan medis—seperti rontgen dan pemindaian MRI—dengan tingkat akurasi yang sebanding dengan ahli radiologi veteran. Selain itu, algoritma prediktif dapat mendeteksi pola halus dalam data pasien beberapa jam sebelum gejala klinis muncul, memungkinkan penyedia layanan kesehatan untuk melakukan intervensi secara proaktif. Namun, para pakar etika menekankan bahwa AI harus melengkapi pertimbangan medis manusia alih-alih menggantikan perawatan penuh kasih dari tenaga medis.",
            keyVocabulary = "Revolutionizing (merevolusi), Accuracy rate (tingkat akurasi), Subtle patterns (pola-pola halus), Intervene (melakukan intervensi), Augment (meningkatkan/melengkapi)",
            grammarNotes = "Penggunaan vocabulary akademis, linking adverbs (Moreover, However), and modal auxiliary (must augment).",
            question = "What is the primary role of AI in healthcare according to ethicists?",
            optionA = "To replace all human doctors entirely",
            optionB = "To eliminate hospital budgets",
            optionC = "To augment and support human medical judgment",
            optionD = "To stop medical imaging research",
            correctAnswer = "To augment and support human medical judgment",
            isCompleted = false
        )
    )

    fun getInitialConversations(): List<ConversationScenarioEntity> = listOf(
        ConversationScenarioEntity(
            title = "Introducing Yourself",
            category = "Casual Conversation",
            level = "A1",
            roleAi = "Alex (Language Exchange Partner)",
            roleUser = "You (Learner from Indonesia)",
            description = "Latihan memperkenalkan diri, asal negara, dan hobi dalam percakapan santai pertama kali bertemu.",
            turnsJson = """
                [
                  {"speaker": "AI", "textEn": "Hello! Welcome to our language club. I'm Alex from London. What's your name?", "textId": "Halo! Selamat datang di klub bahasa kami. Saya Alex dari London. Siapa nama Anda?", "options": ["Hi Alex! My name is Satria. Nice to meet you.", "Hello, I am from Indonesia.", "Good morning Alex! I am fine."]},
                  {"speaker": "User", "textEn": "Hi Alex! My name is Satria. Nice to meet you.", "textId": "Hai Alex! Nama saya Satria. Senang bertemu denganmu."},
                  {"speaker": "AI", "textEn": "Nice to meet you too, Satria! Where are you from?", "textId": "Senang bertemu denganmu juga, Satria! Dari mana asalmu?", "options": ["I'm from Jakarta, Indonesia.", "I live in a big house.", "I like football very much."]},
                  {"speaker": "User", "textEn": "I'm from Jakarta, Indonesia.", "textId": "Saya berasal dari Jakarta, Indonesia."},
                  {"speaker": "AI", "textEn": "Awesome! I've heard Indonesia has wonderful islands. What do you like to do in your free time?", "textId": "Keren! Saya dengar Indonesia punya pulau-pulau yang indah. Apa yang suka kamu lakukan di waktu luangmu?", "options": ["I enjoy reading books and learning new languages.", "I am working at an office.", "Yes, Bali is very famous."]},
                  {"speaker": "User", "textEn": "I enjoy reading books and learning new languages.", "textId": "Saya menikmati membaca buku dan belajar bahasa baru."},
                  {"speaker": "AI", "textEn": "That's fantastic! Learning English together will be fun. Let's practice often!", "textId": "Luar biasa! Belajar bahasa Inggris bersama akan sangat menyenangkan. Mari sering berlatih!"}
                ]
            """.trimIndent(),
            isCompleted = true
        ),
        ConversationScenarioEntity(
            title = "Ordering at a Restaurant",
            category = "Food & Dining",
            level = "A2",
            roleAi = "Waiter (Server)",
            roleUser = "Customer",
            description = "Praktek memesan makanan, menanyakan rekomendasi menu, dan meminta tagihan di restoran.",
            turnsJson = """
                [
                  {"speaker": "AI", "textEn": "Good evening! Welcome to The Green Garden Bistro. Table for how many tonight?", "textId": "Selamat malam! Selamat datang di The Green Garden Bistro. Meja untuk berapa orang malam ini?", "options": ["Good evening! Table for two, please.", "I want to eat delicious food.", "Give me the menu right now."]},
                  {"speaker": "User", "textEn": "Good evening! Table for two, please.", "textId": "Selamat malam! Meja untuk dua orang, tolong."},
                  {"speaker": "AI", "textEn": "Right this way! Here are your menus. Would you like to start with something to drink?", "textId": "Silakan lewat sini! Ini menunya. Apakah Anda ingin memulai dengan minuman?", "options": ["Could we have two glasses of iced lemon tea, please?", "I don't like drinking water.", "What is your best steak?"]},
                  {"speaker": "User", "textEn": "Could we have two glasses of iced lemon tea, please?", "textId": "Bisa kami minta dua gelas es teh lemon, tolong?"},
                  {"speaker": "AI", "textEn": "Certainly! And what would you like for your main course?", "textId": "Tentu saja! Dan apa yang ingin Anda pesan untuk hidangan utama?", "options": ["I would like the grilled salmon with roasted vegetables, please.", "No, thank you.", "The restaurant is very clean."]},
                  {"speaker": "User", "textEn": "I would like the grilled salmon with roasted vegetables, please.", "textId": "Saya ingin salmon panggang dengan sayuran panggang, tolong."},
                  {"speaker": "AI", "textEn": "Excellent choice! It will be served in about fifteen minutes. Enjoy your meal!", "textId": "Pilihan yang sangat bagus! Makanan akan disajikan dalam sekitar lima belas menit. Selamat menikmati hidangan Anda!"}
                ]
            """.trimIndent(),
            isCompleted = false
        ),
        ConversationScenarioEntity(
            title = "Job Interview Essentials",
            category = "Work & Business",
            level = "B1",
            roleAi = "Hiring Manager",
            roleUser = "Job Candidate",
            description = "Wawancara kerja profesional: menjawab pertanyaan tentang pengalaman, kelebihan, dan motivasi berkarir.",
            turnsJson = """
                [
                  {"speaker": "AI", "textEn": "Good morning. Thank you for joining us today. To start, could you tell me a little about yourself?", "textId": "Selamat pagi. Terima kasih telah bergabung dengan kami hari ini. Sebagai permulaan, bisakah Anda menceritakan sedikit tentang diri Anda?", "options": ["Good morning! I have three years of experience as a software developer, focusing on mobile apps.", "I am twenty-five years old and I need a high salary.", "My resume has all the details you need."]},
                  {"speaker": "User", "textEn": "Good morning! I have three years of experience as a software developer, focusing on mobile apps.", "textId": "Selamat pagi! Saya memiliki pengalaman tiga tahun sebagai pengembang perangkat lunak, dengan fokus pada aplikasi seluler."},
                  {"speaker": "AI", "textEn": "That's impressive. What do you consider to be your greatest professional strength?", "textId": "Itu mengesankan. Menurut Anda, apa kelebihan profesional terbesar Anda?", "options": ["I am a quick learner and a proactive problem solver who collaborates well in teams.", "I never make any mistakes at work.", "I work faster than everyone else."]},
                  {"speaker": "User", "textEn": "I am a quick learner and a proactive problem solver who collaborates well in teams.", "textId": "Saya cepat belajar dan pemecah masalah proaktif yang berkolaborasi dengan baik dalam tim."},
                  {"speaker": "AI", "textEn": "Why are you interested in joining our company specifically?", "textId": "Mengapa Anda tertarik bergabung dengan perusahaan kami secara khusus?", "options": ["I admire your company's innovative culture and commitment to building user-centric educational tools.", "Because your office is close to my apartment.", "I saw the job opening on social media."]},
                  {"speaker": "User", "textEn": "I admire your company's innovative culture and commitment to building user-centric educational tools.", "textId": "Saya mengagumi budaya inovatif perusahaan Anda dan komitmennya untuk membangun alat pendidikan yang berpusat pada pengguna."},
                  {"speaker": "AI", "textEn": "Thank you for sharing that. We are very impressed with your background. We will be in touch soon!", "textId": "Terima kasih telah membagikan hal itu. Kami sangat terkesan dengan latar belakang Anda. Kami akan segera menghubungi Anda!"}
                ]
            """.trimIndent(),
            isCompleted = false
        ),
        ConversationScenarioEntity(
            title = "Hotel Check-in & Inquiries",
            category = "Travel",
            level = "A2",
            roleAi = "Hotel Receptionist",
            roleUser = "Guest",
            description = "Check-in hotel, meminta kamar dengan pemandangan kota, dan menanyakan jadwal sarapan.",
            turnsJson = """
                [
                  {"speaker": "AI", "textEn": "Welcome to Grand Horizon Hotel! How may I assist you today?", "textId": "Selamat datang di Grand Horizon Hotel! Ada yang bisa saya bantu hari ini?", "options": ["Hello! I have a reservation under the name Satria.", "I want to sleep right now.", "Where is my room key?"]},
                  {"speaker": "User", "textEn": "Hello! I have a reservation under the name Satria.", "textId": "Halo! Saya memiliki reservasi atas nama Satria."},
                  {"speaker": "AI", "textEn": "Let me check... Yes, a Deluxe King Room for three nights. May I please see your ID?", "textId": "Biarkan saya periksa... Ya, Kamar Deluxe King untuk tiga malam. Bisakah saya melihat kartu identitas Anda?", "options": ["Here is my passport and reservation confirmation.", "I forgot my identity card at home.", "No, you cannot see it."]},
                  {"speaker": "User", "textEn": "Here is my passport and reservation confirmation.", "textId": "Ini paspor dan konfirmasi reservasi saya."},
                  {"speaker": "AI", "textEn": "Thank you. Your room is 704 on the seventh floor. Breakfast is served from 6:30 AM to 10:00 AM at the main restaurant.", "textId": "Terima kasih. Kamar Anda adalah 704 di lantai tujuh. Sarapan disajikan dari pukul 06.30 hingga 10.00 di restoran utama."}
                ]
            """.trimIndent(),
            isCompleted = false
        )
    )

    fun getInitialQuizQuestions(): List<QuizQuestionEntity> = listOf(
        // Grammar
        QuizQuestionEntity(
            category = "Grammar",
            level = "A1",
            questionType = "MultipleChoice",
            question = "Which sentence is grammatically correct in Simple Present Tense?",
            optionsJson = "She work every day.|She works every day.|She is work every day.|She working every day.",
            correctAnswer = "She works every day.",
            explanationId = "Untuk subjek orang ketiga tunggal (He, She, It) pada Simple Present Tense, kata kerja harus ditambah akhiran -s atau -es (works)."
        ),
        QuizQuestionEntity(
            category = "Grammar",
            level = "A1",
            questionType = "MultipleChoice",
            question = "Choose the correct To Be: 'They _____ excited about learning English.'",
            optionsJson = "is|am|are|be",
            correctAnswer = "are",
            explanationId = "Subjek jamak 'They' berpasangan dengan To Be 'are'."
        ),
        QuizQuestionEntity(
            category = "Grammar",
            level = "A2",
            questionType = "FillInBlank",
            question = "Fill in the blank: 'I didn't _____ (see / saw / seen) him yesterday.'",
            optionsJson = "see|saw|seen|seeing",
            correctAnswer = "see",
            explanationId = "Setelah auxiliary verb 'did' atau 'didn't', kata kerja selalu kembali ke bentuk dasar V1 (see)."
        ),
        QuizQuestionEntity(
            category = "Grammar",
            level = "B1",
            questionType = "MultipleChoice",
            question = "'I have lived in Jakarta _____ 2020.' Choose the correct preposition:",
            optionsJson = "for|since|during|until",
            correctAnswer = "since",
            explanationId = "Gunakan 'since' untuk merujuk pada titik awal waktu tertentu (since 2020). Gunakan 'for' untuk durasi (for 4 years)."
        ),
        QuizQuestionEntity(
            category = "Grammar",
            level = "B2",
            questionType = "MultipleChoice",
            question = "If I _____ you, I would take that opportunity immediately.",
            optionsJson = "am|was|were|have been",
            correctAnswer = "were",
            explanationId = "Dalam Conditional Type 2 (khayalan/kondisi saat ini), dalam ragam formal to be yang digunakan untuk semua subjek adalah 'were'."
        ),

        // Vocabulary
        QuizQuestionEntity(
            category = "Vocabulary",
            level = "A1",
            questionType = "MultipleChoice",
            question = "What is the English word for 'Kebiasaan'?",
            optionsJson = "Schedule|Habit|Routine|Decision",
            correctAnswer = "Habit",
            explanationId = "'Habit' berarti kebiasaan. Schedule = jadwal, Routine = rutinitas, Decision = keputusan."
        ),
        QuizQuestionEntity(
            category = "Vocabulary",
            level = "A2",
            questionType = "MultipleChoice",
            question = "What does 'Colleague' mean in Indonesian?",
            optionsJson = "Atasan kantor|Rekan kerja|Klien bisnis|Pelanggan",
            correctAnswer = "Rekan kerja",
            explanationId = "'Colleague' berarti rekan kerja / teman sekantor."
        ),
        QuizQuestionEntity(
            category = "Vocabulary",
            level = "B1",
            questionType = "MultipleChoice",
            question = "Which word is a synonym for 'Essential'?",
            optionsJson = "Crucial|Optional|Trivial|Temporary",
            correctAnswer = "Crucial",
            explanationId = "'Essential' bermakna sangat penting / mendasar, yang bersinonim dengan 'Crucial'."
        ),

        // Translation
        QuizQuestionEntity(
            category = "Translation",
            level = "A1",
            questionType = "SentenceOrdering",
            question = "Susun kata-kata berikut: 'Saya / belajar / Bahasa Inggris / setiap / hari.'",
            optionsJson = "English|every|day|study|I",
            correctAnswer = "I study English every day",
            explanationId = "Urutan kalimat bahasa Inggris yang tepat: Subject (I) + Verb (study) + Object (English) + Adverb (every day)."
        ),
        QuizQuestionEntity(
            category = "Translation",
            level = "A2",
            questionType = "MultipleChoice",
            question = "Terjemahkan: 'Batas waktu proyek ini adalah hari Jumat.'",
            optionsJson = "The project deadline is on Friday.|The project finish is Friday.|The project time limit was Friday.|The Friday is project deadline.",
            correctAnswer = "The project deadline is on Friday.",
            explanationId = "Terjemahan paling alami menggunakan 'deadline' dan preposisi 'is on Friday' atau 'is Friday'."
        )
    )

    fun getInitialDailyLessons(): List<DailyLessonEntity> = listOf(
        DailyLessonEntity(
            id = 1,
            dayNumber = 1,
            title = "Pondasi Dasar: Salam & Percakapan Awal",
            description = "Pelajari 5 kosakata esensial, 3 latihan grammar To Be, dan 1 dialog perkenalan diri.",
            targetMinutes = 15,
            isCompleted = false,
            xpRewarded = 50
        ),
        DailyLessonEntity(
            id = 2,
            dayNumber = 2,
            title = "Rutinitas Sehari-hari & Simple Present",
            description = "Pelajari kata kerja rutinitas, rumus subjek orang ketiga (s/es), dan latihan audio listening.",
            targetMinutes = 15,
            isCompleted = false,
            xpRewarded = 50
        ),
        DailyLessonEntity(
            id = 3,
            dayNumber = 3,
            title = "Makanan & Cara Memesan di Restoran",
            description = "Kuasai ungkapan sopan 'Could I have...' dan kosakata makanan terpopuler.",
            targetMinutes = 15,
            isCompleted = false,
            xpRewarded = 50
        ),
        DailyLessonEntity(
            id = 4,
            dayNumber = 4,
            title = "Menceritakan Masa Lampau: Simple Past",
            description = "Pelajari kata kerja bentuk kedua (Verb 2) dan perbaiki kesalahan umum kalimat past tense.",
            targetMinutes = 15,
            isCompleted = false,
            xpRewarded = 50
        ),
        DailyLessonEntity(
            id = 5,
            dayNumber = 5,
            title = "Dunia Kerja: Email & Komunikasi Tim",
            description = "Kuasai frasa profesional untuk meeting, deadline, dan koordinasi dengan rekan kerja.",
            targetMinutes = 15,
            isCompleted = false,
            xpRewarded = 50
        )
    )

    fun getInitialAchievements(): List<AchievementEntity> = listOf(
        AchievementEntity(
            id = "streak_7",
            title = "7-Day Streak",
            description = "Belajar setiap hari selama 7 hari berturut-turut tanpa putus.",
            iconName = "fire",
            isUnlocked = false,
            progress = 3,
            maxProgress = 7
        ),
        AchievementEntity(
            id = "streak_30",
            title = "30-Day Master Streak",
            description = "Pertahankan kebiasaan belajar selama 30 hari penuh.",
            iconName = "fire_gold",
            isUnlocked = false,
            progress = 3,
            maxProgress = 30
        ),
        AchievementEntity(
            id = "vocab_50",
            title = "Vocab Builder",
            description = "Pelajari dan kuasai 50 kosakata Bahasa Inggris.",
            iconName = "book",
            isUnlocked = false,
            progress = 24,
            maxProgress = 50
        ),
        AchievementEntity(
            id = "vocab_100",
            title = "Word Master",
            description = "Kuasai 100 kosakata bahasa Inggris baru.",
            iconName = "library",
            isUnlocked = false,
            progress = 24,
            maxProgress = 100
        ),
        AchievementEntity(
            id = "level_a1",
            title = "A1 Beginner Complete",
            description = "Selesaikan semua modul dasar level A1.",
            iconName = "award_bronze",
            isUnlocked = true,
            progress = 100,
            maxProgress = 100,
            unlockedDateMillis = System.currentTimeMillis()
        ),
        AchievementEntity(
            id = "level_a2",
            title = "A2 Elementary Conqueror",
            description = "Tuntaskan seluruh materi pembelajaran level A2.",
            iconName = "award_silver",
            isUnlocked = false,
            progress = 45,
            maxProgress = 100
        ),
        AchievementEntity(
            id = "speaking_hero",
            title = "Speaking Hero",
            description = "Raih skor pengucapan di atas 85% pada sesi Speaking Practice.",
            iconName = "mic",
            isUnlocked = false,
            progress = 0,
            maxProgress = 1
        ),
        AchievementEntity(
            id = "translator_pro",
            title = "Smart Translator",
            description = "Gunakan fitur terjemahan dan pelajari analisis tata bahasanya.",
            iconName = "translate",
            isUnlocked = true,
            progress = 1,
            maxProgress = 1,
            unlockedDateMillis = System.currentTimeMillis()
        )
    )
}
