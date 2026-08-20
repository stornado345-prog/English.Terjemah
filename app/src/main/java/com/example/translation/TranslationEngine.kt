package com.example.translation

data class SmartTranslationResult(
    val sourceText: String,
    val directTranslation: String,
    val naturalTranslation: String,
    val grammarExplanation: String,
    val keyVocabulary: String,
    val alternativeSentences: List<String>
)

object TranslationEngine {

    // Rich built-in conversational pairs with grammar insights
    private val translationDatabase = listOf(
        SmartTranslationResult(
            sourceText = "Saya sudah tinggal di Jakarta selama lima tahun.",
            directTranslation = "I have lived in Jakarta for five years.",
            naturalTranslation = "I've been living in Jakarta for five years now.",
            grammarExplanation = "'have lived' menggunakan Present Perfect Tense karena kegiatan tinggal dimulai di masa lalu dan masih berlangsung hingga saat ini. Gunakan preposisi 'for' untuk menunjukkan durasi waktu (lima tahun).",
            keyVocabulary = "lived (tinggal), for five years (selama lima tahun), residing (bermukim)",
            alternativeSentences = listOf(
                "I have been residing in Jakarta for 5 years.",
                "It has been five years since I moved to Jakarta."
            )
        ),
        SmartTranslationResult(
            sourceText = "Dia sedang belajar Bahasa Inggris di kamarnya.",
            directTranslation = "She is studying English in her room.",
            naturalTranslation = "She is currently learning English in her bedroom.",
            grammarExplanation = "Menggunakan Present Continuous Tense (is + studying) karena aktivitas belajar sedang berlangsung saat ini. 'Her' adalah possessive adjective yang merujuk pada kamarnya.",
            keyVocabulary = "studying (sedang belajar), room / bedroom (kamar / kamar tidur)",
            alternativeSentences = listOf(
                "She is in her room practicing English.",
                "Right now, she is studying English in her room."
            )
        ),
        SmartTranslationResult(
            sourceText = "Apakah kamu mau pergi ke bioskop besok malam?",
            directTranslation = "Do you want to go to the cinema tomorrow night?",
            naturalTranslation = "Would you like to catch a movie tomorrow evening?",
            grammarExplanation = "'Would you like to...' adalah ungkapan ajakan yang lebih sopan dan alami daripada 'Do you want to...'. 'Tomorrow night / evening' adalah keterangan waktu masa depan.",
            keyVocabulary = "cinema / movies (bioskop), tomorrow night (besok malam), catch a movie (nonton film)",
            alternativeSentences = listOf(
                "Are you up for going to the cinema tomorrow night?",
                "Do you feel like seeing a movie tomorrow evening?"
            )
        ),
        SmartTranslationResult(
            sourceText = "Saya tidak bisa menghadiri rapat karena sedang sakit.",
            directTranslation = "I cannot attend the meeting because I am sick.",
            naturalTranslation = "I won't be able to make it to the meeting as I'm feeling unwell.",
            grammarExplanation = "'Make it to the meeting' adalah idiom bisnis yang sangat umum untuk 'menghadiri rapat'. 'Feeling unwell' terdengar lebih profesional daripada sekadar 'sick'.",
            keyVocabulary = "attend (menghadiri), meeting (rapat), unwell / sick (sakit / kurang enak badan)",
            alternativeSentences = listOf(
                "I'm unable to join the meeting due to illness.",
                "Unfortunately, I have to miss today's meeting because I'm not feeling well."
            )
        ),
        SmartTranslationResult(
            sourceText = "Buku ini sangat menarik dan mudah dipahami.",
            directTranslation = "This book is very interesting and easy to understand.",
            naturalTranslation = "This book is truly engaging and effortless to follow.",
            grammarExplanation = "Struktur adjective + infinitive: 'easy to understand' (mudah untuk dipahami). Kata sifat 'interesting' dapat ditingkatkan menjadi 'engaging' atau 'captivating' untuk ragam bahasa yang lebih kaya.",
            keyVocabulary = "interesting / engaging (menarik), easy to understand (mudah dipahami)",
            alternativeSentences = listOf(
                "It is a fascinating book that is very accessible.",
                "This book is both captivating and easy to grasp."
            )
        ),
        SmartTranslationResult(
            sourceText = "Kapan kereta berikutnya akan berangkat ke Bandung?",
            directTranslation = "When will the next train depart to Bandung?",
            naturalTranslation = "What time does the next train leave for Bandung?",
            grammarExplanation = "Untuk jadwal transportasi umum resmi (timetables), penutur asli bahasa Inggris sering menggunakan Simple Present Tense ('does the train leave') daripada Simple Future ('will leave').",
            keyVocabulary = "next train (kereta berikutnya), depart / leave for (berangkat ke)",
            alternativeSentences = listOf(
                "When is the next train to Bandung scheduled to depart?",
                "Could you tell me what time the next train to Bandung leaves?"
            )
        ),
        SmartTranslationResult(
            sourceText = "Tolong kirimkan laporan keuangan sebelum jam lima sore.",
            directTranslation = "Please send the financial report before 5 PM.",
            naturalTranslation = "Kindly submit the financial report by 5:00 PM today.",
            grammarExplanation = "'Kindly submit' lebih formal dan sopan untuk korespondensi kerja. Penggunaan 'by 5:00 PM' berarti paling lambat pukul lima sore (tepat pada atau sebelum batas waktu).",
            keyVocabulary = "financial report (laporan keuangan), submit / send (mengirimkan / menyerahkan), by 5 PM (paling lambat jam 5 sore)",
            alternativeSentences = listOf(
                "Please make sure to send over the financial report before 5 PM.",
                "Could you provide the financial summary by 5:00 PM today?"
            )
        )
    )

    fun translate(text: String, isIdToEn: Boolean = true): SmartTranslationResult {
        val trimmed = text.trim().replace(Regex("[.!?]$"), "")
        if (trimmed.isEmpty()) {
            return SmartTranslationResult(
                sourceText = "",
                directTranslation = "",
                naturalTranslation = "",
                grammarExplanation = "",
                keyVocabulary = "",
                alternativeSentences = emptyList()
            )
        }

        // Check if matching in pre-populated database
        val directMatch = translationDatabase.find {
            if (isIdToEn) it.sourceText.replace(Regex("[.!?]$"), "").equals(trimmed, ignoreCase = true)
            else it.directTranslation.replace(Regex("[.!?]$"), "").equals(trimmed, ignoreCase = true) || 
                 it.naturalTranslation.replace(Regex("[.!?]$"), "").equals(trimmed, ignoreCase = true)
        }

        if (directMatch != null) {
            return directMatch
        }

        // Rule-based and pattern matching generator
        return if (isIdToEn) {
            translateIndonesianToEnglish(text.trim())
        } else {
            translateEnglishToIndonesian(text.trim())
        }
    }

    private fun translateIndonesianToEnglish(input: String): SmartTranslationResult {
        val lower = input.lowercase().trim().replace(Regex("[.!?]$"), "")
        var direct: String
        var natural: String
        var grammar: String
        var vocab: String

        when {
            lower.startsWith("selamat") -> {
                when {
                    lower.contains("pagi") -> {
                        direct = "Good morning."
                        natural = "Good morning! Hope you have a wonderful day."
                        grammar = "Salam standar bahasa Inggris yang digunakan dari pagi hingga tengah hari."
                        vocab = "morning (pagi), wonderful (luar biasa)"
                    }
                    lower.contains("siang") || lower.contains("sore") -> {
                        direct = "Good afternoon."
                        natural = "Good afternoon! How is your day going?"
                        grammar = "Digunakan setelah jam 12 siang hingga matahari terbenam."
                        vocab = "afternoon (siang/sore)"
                    }
                    lower.contains("malam") -> {
                        direct = "Good evening."
                        natural = "Good evening! Nice to see you."
                        grammar = "Gunakan 'Good evening' sebagai sapaan saat bertemu di malam hari. 'Good night' hanya digunakan untuk berpisah/tidur."
                        vocab = "evening (malam sapaan), night (malam perpisahan)"
                    }
                    else -> {
                        direct = "Greetings."
                        natural = "Hello there!"
                        grammar = "Sapaan umum."
                        vocab = "greetings (salam)"
                    }
                }
            }
            lower.contains("nama saya") -> {
                val nameMatch = Regex("(?i)nama saya (?:adalah )?(.*)").find(input)
                val name = nameMatch?.groupValues?.get(1)?.trim() ?: "someone"
                direct = "My name is $name."
                natural = "I'm $name, pleasure to meet you."
                grammar = "Struktur standar perkenalan diri: My name + is + [Nama]."
                vocab = "name (nama), pleasure (kesenangan/senang)"
            }
            lower.contains("terima kasih") -> {
                direct = "Thank you."
                natural = "Thank you so much, I really appreciate it!"
                grammar = "'Thank you so much' lebih ekspresif dan alami untuk percakapan sehari-hari."
                vocab = "appreciate (menghargai), gratitude (rasa terima kasih)"
            }
            lower.contains("saya ingin") || lower.contains("saya mau") -> {
                val actionText = input.replace(Regex("(?i)^saya (ingin|mau)\\s*"), "").trim()
                val translatedAction = translateSentenceSimple(actionText, true)
                direct = "I want to ${translatedAction.lowercase()}."
                natural = "I would like to ${translatedAction.lowercase()}."
                grammar = "'I would like to' adalah bentuk sopan (polite form) dari 'I want to'. Selalu gunakan Verb 1 setelah 'to'."
                vocab = "would like to (ingin - sopan), want to (ingin - biasa)"
            }
            else -> {
                direct = translateSentenceSimple(input, true)
                natural = "In English: \"$direct\""
                grammar = "Struktur kalimat dasar Bahasa Inggris biasanya mengikuti pola S-V-O (Subject-Verb-Object)."
                vocab = "sentence structure, word order"
            }
        }

        return SmartTranslationResult(
            sourceText = input,
            directTranslation = direct,
            naturalTranslation = natural,
            grammarExplanation = grammar,
            keyVocabulary = vocab,
            alternativeSentences = listOf(natural, direct)
        )
    }

    private fun translateEnglishToIndonesian(input: String): SmartTranslationResult {
        val lower = input.lowercase().trim().replace(Regex("[.!?]$"), "")
        var direct: String
        var natural: String
        var grammar: String
        var vocab: String

        when {
            lower.startsWith("good") -> {
                when {
                    lower.contains("morning") -> {
                        direct = "Selamat pagi."
                        natural = "Selamat pagi, semoga harimu menyenangkan!"
                        grammar = "Sapaan pagi hari."
                        vocab = "morning (pagi)"
                    }
                    lower.contains("afternoon") -> {
                        direct = "Selamat siang/sore."
                        natural = "Selamat siang, apa kabar?"
                        grammar = "Sapaan siang atau sore hari."
                        vocab = "afternoon (siang/sore)"
                    }
                    else -> {
                        direct = "Selamat."
                        natural = "Halo!"
                        grammar = "Sapaan umum."
                        vocab = "good (baik/selamat)"
                    }
                }
            }
            lower.contains("how are you") -> {
                direct = "Bagaimana kabarmu?"
                natural = "Apa kabar? Semoga sehat selalu."
                grammar = "Kalimat tanya standar untuk menyapa."
                vocab = "how (bagaimana), are you (kamu)"
            }
            else -> {
                direct = translateSentenceSimple(input, false)
                natural = direct
                grammar = "Terjemahan disesuaikan dengan padanan kata yang paling umum dalam Bahasa Indonesia."
                vocab = "terjemahan, kosakata"
            }
        }

        return SmartTranslationResult(
            sourceText = input,
            directTranslation = direct,
            naturalTranslation = natural,
            grammarExplanation = grammar,
            keyVocabulary = vocab,
            alternativeSentences = listOf(direct, natural)
        )
    }

    private fun translateSentenceSimple(input: String, idToEn: Boolean): String {
        val words = input.split(Regex("\\s+"))
        val translated = words.map { word ->
            val cleanWord = word.replace(Regex("[.?,!]$"), "")
            val result = if (idToEn) translateWordIdToEn(cleanWord) else translateWordEnToId(cleanWord)
            if (word.endsWith(".") || word.endsWith(",") || word.endsWith("?") || word.endsWith("!")) {
                result + word.last()
            } else {
                result
            }
        }.joinToString(" ")
        return translated.replaceFirstChar { it.uppercase() }
    }

    private fun translateWordIdToEn(w: String): String {
        val clean = w.lowercase().trim()
        return when (clean) {
            "saya" -> "I"
            "kamu", "anda" -> "you"
            "dia" -> "he/she"
            "mereka" -> "they"
            "kami", "kita" -> "we"
            "belajar" -> "study"
            "bekerja" -> "work"
            "makan" -> "eat"
            "minum" -> "drink"
            "tidur" -> "sleep"
            "pergi" -> "go"
            "datang" -> "come"
            "buku" -> "book"
            "rumah" -> "home"
            "sekolah" -> "school"
            "kantor" -> "office"
            "hari" -> "day"
            "ini" -> "this"
            "itu" -> "that"
            "sangat" -> "very"
            "senang" -> "happy"
            "bagus" -> "good"
            "cepat" -> "fast"
            "bahasa" -> "language"
            "inggris" -> "English"
            "indonesia" -> "Indonesia"
            "suka" -> "like"
            "cinta" -> "love"
            "lihat" -> "see"
            "dengar" -> "hear"
            "baca" -> "read"
            "tulis" -> "write"
            "bicara" -> "speak"
            "paham", "mengerti" -> "understand"
            "tahu" -> "know"
            "bisa", "dapat" -> "can"
            "harus" -> "must"
            "mungkin" -> "maybe"
            "siapa" -> "who"
            "apa" -> "what"
            "kapan" -> "when"
            "dimana" -> "where"
            "kenapa", "mengapa" -> "why"
            "bagaimana" -> "how"
            "besar" -> "big"
            "kecil" -> "small"
            "baru" -> "new"
            "lama" -> "old"
            "murah" -> "cheap"
            "mahal" -> "expensive"
            "mudah" -> "easy"
            "sulit" -> "difficult"
            "dingin" -> "cold"
            "panas" -> "hot"
            "air" -> "water"
            "kopi" -> "coffee"
            "teh" -> "tea"
            "nasi" -> "rice"
            "roti" -> "bread"
            "sekarang" -> "now"
            "kemarin" -> "yesterday"
            "besok" -> "tomorrow"
            "tadi" -> "earlier"
            "nanti" -> "later"
            "di" -> "at/in"
            "ke" -> "to"
            "dari" -> "from"
            "dengan" -> "with"
            "tanpa" -> "without"
            "karena" -> "because"
            "tetapi", "tapi" -> "but"
            "juga" -> "also"
            "selalu" -> "always"
            "sering" -> "often"
            "kadang" -> "sometimes"
            "pernah" -> "ever"
            "tidak" -> "not"
            "banyak" -> "many/much"
            "sedikit" -> "few/little"
            "teman" -> "friend"
            "keluarga" -> "family"
            "ibu" -> "mother"
            "ayah" -> "father"
            "anak" -> "child"
            "guru" -> "teacher"
            "murid" -> "student"
            "mobil" -> "car"
            "jalan" -> "road/street"
            "kota" -> "city"
            "dunia" -> "world"
            else -> w
        }
    }

    private fun translateWordEnToId(w: String): String {
        val clean = w.lowercase().trim()
        return when (clean) {
            "i" -> "saya"
            "you" -> "kamu"
            "he", "she" -> "dia"
            "they" -> "mereka"
            "we" -> "kami"
            "study", "learn" -> "belajar"
            "work" -> "bekerja"
            "eat" -> "makan"
            "drink" -> "minum"
            "sleep" -> "tidur"
            "go" -> "pergi"
            "come" -> "datang"
            "book" -> "buku"
            "house", "home" -> "rumah"
            "school" -> "sekolah"
            "office" -> "kantor"
            "day" -> "hari"
            "this" -> "ini"
            "that" -> "itu"
            "very" -> "sangat"
            "happy" -> "senang"
            "good" -> "bagus"
            "fast" -> "cepat"
            "english" -> "Bahasa Inggris"
            "indonesian" -> "Bahasa Indonesia"
            "like" -> "suka"
            "love" -> "cinta"
            "see" -> "lihat"
            "hear" -> "dengar"
            "read" -> "baca"
            "write" -> "tulis"
            "speak" -> "bicara"
            "understand" -> "paham"
            "know" -> "tahu"
            "can" -> "bisa"
            "must" -> "harus"
            "maybe" -> "mungkin"
            "who" -> "siapa"
            "what" -> "apa"
            "when" -> "kapan"
            "where" -> "dimana"
            "why" -> "kenapa"
            "how" -> "bagaimana"
            "big" -> "besar"
            "small" -> "kecil"
            "new" -> "baru"
            "old" -> "lama"
            "cheap" -> "murah"
            "expensive" -> "mahal"
            "easy" -> "mudah"
            "difficult" -> "sulit"
            "cold" -> "dingin"
            "hot" -> "panas"
            "water" -> "air"
            "coffee" -> "kopi"
            "tea" -> "teh"
            "rice" -> "nasi"
            "bread" -> "roti"
            "now" -> "sekarang"
            "yesterday" -> "kemarin"
            "tomorrow" -> "besok"
            "at", "in", "on" -> "di"
            "to" -> "ke"
            "from" -> "dari"
            "with" -> "dengan"
            "without" -> "tanpa"
            "because" -> "karena"
            "but" -> "tetapi"
            "also" -> "juga"
            "always" -> "selalu"
            "often" -> "sering"
            "sometimes" -> "kadang-kadang"
            "never" -> "tidak pernah"
            "friend" -> "teman"
            "family" -> "keluarga"
            "mother" -> "ibu"
            "father" -> "ayah"
            "teacher" -> "guru"
            "student" -> "murid"
            "car" -> "mobil"
            "city" -> "kota"
            else -> w
        }
    }
}
