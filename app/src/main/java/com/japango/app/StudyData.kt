package com.japango.app

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class KanjiEntry(
    val character: String, val level: String, val meanings: List<String>,
    val onyomi: List<String>, val kunyomi: List<String>, val strokes: Int, val words: List<String>
)
data class VocabEntry(
    val word: String, val reading: String, val romaji: String,
    val meanings: List<String>, val level: String
)
data class GrammarEntry(
    val pattern: String, val meaning: String, val formation: String,
    val level: String, val example: String
)

object StudyData {
    private val idMeanings = mapOf(
        "above" to "di atas", "fast" to "cepat", "quick" to "cepat", "fast; quick" to "cepat", "quick; fast" to "cepat", "call out" to "memanggil; berseru", "to call out" to "memanggil; berseru", "climb" to "mendaki", "to climb" to "mendaki", "take a photo or record a film" to "memotret atau merekam video", "to take a photo or record a film" to "memotret atau merekam video", "quickly" to "dengan cepat", "slowly" to "dengan lambat", "speed" to "kecepatan", "speedy" to "cepat", "rapid" to "cepat", "early" to "awal; lebih awal", "late" to "terlambat", "beautiful" to "indah", "pretty" to "cantik", "bright" to "terang", "dark" to "gelap", "clear" to "jelas", "clean" to "bersih", "dirty" to "kotor", "warm" to "hangat", "cool" to "sejuk", "cold" to "dingin", "hot" to "panas", "call" to "memanggil; menelepon", "to call" to "memanggil; menelepon", "photo" to "foto", "picture" to "gambar", "film" to "film; rekaman", "movie" to "film", "climbing" to "pendakian", "mountain climbing" to "mendaki gunung", "curry" to "kari Jepang", "famous" to "terkenal", "why" to "mengapa", "cold to the touch" to "dingin saat disentuh", "cold to touch" to "dingin saat disentuh", "hot to the touch" to "panas saat disentuh", "curry rice" to "nasi kari", "delicious" to "lezat", "expensive" to "mahal", "cheap" to "murah", "busy" to "sibuk", "quiet" to "tenang", "interesting" to "menarik", "interesting; fun" to "menarik; menyenangkan", "difficult" to "sulit", "easy" to "mudah", "early" to "awal", "late" to "terlambat", "fast" to "cepat", "slow" to "lambat", "strong" to "kuat", "weak" to "lemah", "near" to "dekat", "far" to "jauh", "many" to "banyak", "few" to "sedikit", "all" to "semua", "every" to "setiap", "famous" to "terkenal", "curry" to "kari Jepang", "heavens" to "langit", "heaven" to "langit", "sky" to "langit",
        "you" to "kamu", "to forget" to "melupakan", "forget" to "lupa", "why" to "mengapa",
        "want" to "ingin", "milk" to "susu", "hotel" to "hotel", "cup" to "cangkir",
        "place" to "tempat", "hundred" to "seratus", "north" to "utara",
        "day" to "hari", "sun" to "matahari", "japan" to "Jepang", "country" to "negara",
        "person" to "orang", "year" to "tahun", "one" to "satu", "two" to "dua",
        "three" to "tiga", "four" to "empat", "five" to "lima", "six" to "enam",
        "seven" to "tujuh", "eight" to "delapan", "nine" to "sembilan", "ten" to "sepuluh",
        "large" to "besar", "big" to "besar", "small" to "kecil", "book" to "buku",
        "water" to "air", "fire" to "api", "tree" to "pohon", "wood" to "kayu",
        "mountain" to "gunung", "river" to "sungai", "moon" to "bulan", "month" to "bulan",
        "time" to "waktu", "hour" to "jam", "minute" to "menit", "money" to "uang",
        "person; people" to "orang", "woman" to "perempuan", "man" to "laki-laki",
        "child" to "anak", "student" to "murid", "teacher" to "guru", "school" to "sekolah",
        "car" to "mobil", " train" to "kereta", " train" to "kereta", "food" to "makanan",
        "eat" to "makan", "drink" to "minum", "to eat" to "makan", "to drink" to "minum",
        "to meet" to "bertemu", "meet" to "bertemu", "blue" to "biru", "red" to "merah",
        "white" to "putih", "black" to "hitam", "green" to "hijau", "good" to "baik",
        "bad" to "buruk", "new" to "baru", "old" to "lama", "hot" to "panas",
        "cold" to "dingin", "beautiful" to "indah", "beautiful; clean" to "indah; bersih",
        "to go" to "pergi", "to come" to "datang", "to see" to "melihat",
        "to read" to "membaca", "to write" to "menulis", "to buy" to "membeli",
        "to sell" to "menjual", "to speak" to "berbicara", "to listen" to "mendengarkan",
        "to hear" to "mendengar", "to learn" to "belajar", "to study" to "belajar",
        "to work" to "bekerja", "to sleep" to "tidur", "to wake up" to "bangun",
        "to run" to "berlari", "to wait" to "menunggu", "to use" to "menggunakan",
        "to make" to "membuat", "to do" to "melakukan", "to have" to "memiliki",
        "to exist" to "ada", "existence" to "keberadaan", "inside" to "di dalam",
        "middle" to "tengah", "outside" to "di luar", "before" to "sebelum",
        "after" to "sesudah", "front" to "depan", "back" to "belakang",
        "left" to "kiri", "right" to "kanan", "east" to "timur", "south" to "selatan",
        "west" to "barat", "language" to "bahasa", "Japanese language" to "bahasa Jepang",
        "name" to "nama", "mother" to "ibu", "father" to "ayah", "friend" to "teman",
        "family" to "keluarga", "every day" to "setiap hari", "today" to "hari ini",
        "tomorrow" to "besok", "yesterday" to "kemarin", "morning" to "pagi",
        "night" to "malam", "evening" to "sore", "rain" to "hujan", "snow" to "salju",
        "flower" to "bunga", "grass" to "rumput", "ear" to "telinga", "eye" to "mata",
        "mouth" to "mulut", "hand" to "tangan", "foot" to "kaki", "heart" to "hati",
        "electricity" to "listrik", "train" to "kereta", "station" to "stasiun",
        "company" to "perusahaan", "work" to "pekerjaan", "question" to "pertanyaan",
        "answer" to "jawaban", "counter for days" to "kata penghitung hari",
        "counter for years" to "kata penghitung tahun", "present" to "hadiah; saat ini",
        "main" to "utama", "origin" to "asal", "true" to "benar", "real" to "nyata",
        "as for; marks the topic of the sentence" to "menandai topik atau hal yang sedang dibicarakan",
        "marks the subject; points out new or focused information" to "menandai subjek atau informasi yang ingin ditekankan",
        "marks the direct object of a verb; marks a place moved through or left" to "menandai objek langsung dari kata kerja atau tempat yang dilewati",
        "at; on; in (a specific point in time)" to "pada waktu tertentu",
        "to; into (the destination of movement)" to "ke; menunjukkan tujuan atau tempat yang dituju",
        "in; at; on (where someone or something is)" to "di; menunjukkan lokasi keberadaan seseorang atau sesuatu",
        "and; together with" to "dan; bersama dengan",
        "also; too; as well" to "juga", "not; no" to "tidak; bukan",
        "because; since" to "karena", "if; when" to "jika; ketika",
        "from; since" to "dari; sejak", "until; as far as" to "sampai; hingga",
        "with; by means of" to "dengan; menggunakan", "by; via" to "melalui",
        "or" to "atau", "but; however" to "tetapi; namun",
        "more than; rather than" to "lebih dari; daripada",
        "must; have to" to "harus", "can; be able to" to "bisa; mampu",
        "want to" to "ingin", "want to do" to "ingin melakukan",
        "please do" to "tolong lakukan", "let us" to "mari kita",
        "it is; to be" to "adalah; merupakan", "there is; there are" to "ada",
        "there was; there were" to "dahulu ada", "while; during" to "selama; ketika",
        "before doing" to "sebelum melakukan", "after doing" to "setelah melakukan"
    )

    fun translateMeaning(value: String): String {
        val clean = value.trim()
        if (clean.isBlank()) return "Arti belum tersedia"
        idMeanings[clean.lowercase()]?.let { return it }
        val parts = clean.split(";").map { it.trim() }.filter { it.isNotBlank() }
        if (parts.size > 1) {
            val translated = parts.map { idMeanings[it.lowercase()] ?: return "Arti belum tersedia" }
            return translated.distinct().joinToString("; ")
        }
        if (clean.lowercase().startsWith("counter for ")) {
            val counter = clean.substringAfter("counter for ").lowercase()
            val translated = idMeanings[counter] ?: return "Arti belum tersedia"
            return "kata penghitung $translated"
        }
        return "Arti belum tersedia"
    }

    fun translateFormation(value: String): String = value
        .replace("Noun", "Kata benda").replace("Verb", "Kata kerja")
        .replace("Adjective", "Kata sifat").replace("Plain form", "Bentuk biasa")
        .replace("Dictionary form", "Bentuk kamus").replace("Te-form", "Bentuk -te")
        .replace("Past tense", "Bentuk lampau").replace("Negative form", "Bentuk negatif")
        .replace("です", "です")

    private fun strings(array: JSONArray?): List<String> =
        if (array == null) emptyList() else (0 until array.length()).mapNotNull { array.optString(it).takeIf(String::isNotBlank) }

    fun kanji(context: Context, level: String): List<KanjiEntry> = read(context, "jlpt/kanji/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            KanjiEntry(o.optString("character"), level, strings(o.optJSONArray("meanings")).map(::translateMeaning),
                strings(o.optJSONArray("onyomi")), strings(o.optJSONArray("kunyomi")),
                o.optInt("strokes"), strings(o.optJSONArray("words")).take(5))
        }
    }

    fun vocabulary(context: Context, level: String): List<VocabEntry> = read(context, "jlpt/vocab/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            VocabEntry(o.optString("word"), o.optString("reading"), o.optString("romaji"),
                strings(o.optJSONArray("meanings")).map(::translateMeaning), level)
        }
    }

    fun grammar(context: Context, level: String): List<GrammarEntry> = read(context, "jlpt/grammar/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            val examples = o.optJSONArray("examples")
            val example = examples?.optJSONObject(0)?.optString("ja").orEmpty()
            GrammarEntry(o.optString("pattern"), translateMeaning(o.optString("meaning")), translateFormation(o.optString("formation")), level, example)
        }
    }

    private fun <T> read(context: Context, path: String, parse: (JSONArray) -> List<T>): List<T> =
        runCatching { context.assets.open(path).bufferedReader().use { parse(JSONArray(it.readText())) } }.getOrDefault(emptyList())
}
