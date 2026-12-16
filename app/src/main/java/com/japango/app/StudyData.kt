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
        "before doing" to "sebelum melakukan", "after doing" to "setelah melakukan",
        "exit" to "keluar; pintu keluar", "leave" to "meninggalkan; pergi", "go out" to "keluar",
        "come out" to "keluar; muncul", "put out" to "mengeluarkan; memadamkan", "protrude" to "menonjol",
        "going" to "perjalanan; pergi", "journey" to "perjalanan", "carry out" to "melaksanakan",
        "conduct" to "melakukan; menjalankan", "act" to "tindakan; bertindak", "line" to "garis; barisan",
        "row" to "baris; deretan", "bank" to "tepi sungai; bank", "see" to "melihat",
        "hopes" to "harapan", "chances" to "kesempatan; peluang", "idea" to "gagasan; ide",
        "opinion" to "pendapat", "look at" to "melihat; memandang", "visible" to "terlihat",
        "part" to "bagian", "minute of time" to "menit", "segment" to "bagian; segmen",
        "share" to "bagian; berbagi", "degree" to "derajat; tingkat", "one's lot" to "nasib; bagian seseorang",
        "duty" to "tugas; kewajiban", "understand" to "memahami", "know" to "mengetahui",
        "rate" to "tingkat; tarif", "1%" to "satu persen", "shaku/100" to "satuan shaku per seratus",
        "behind" to "di belakang", "back" to "belakang; punggung", "later" to "nanti; kemudian",
        "in front" to "di depan", "life" to "kehidupan", "genuine" to "asli; tulen",
        "birth" to "kelahiran", "interval" to "selang; jarak waktu", "space" to "ruang; angkasa",
        "up" to "atas; naik", "now" to "sekarang", "gold" to "emas; uang",
        "enter" to "masuk", "insert" to "menyisipkan; memasukkan", "study" to "belajar; studi",
        "learning" to "pembelajaran", "science" to "ilmu pengetahuan", "tall" to "tinggi",
        "high" to "tinggi", "circle" to "lingkaran", "yen" to "yen; mata uang Jepang",
        "round" to "bulat; bundar", "sign of the rat" to "shio tikus",
        "11PM-1AM" to "pukul 23.00–01.00", "first sign of Chinese zodiac" to "shio pertama",
        "eight radical (no. 12)" to "radikal nomor 12", "below" to "di bawah",
        "down" to "bawah; turun", "descend" to "turun", "give" to "memberi",
        "low" to "rendah", "inferior" to "lebih rendah; kurang baik", "due" to "jatuh tempo; seharusnya",
        "next" to "berikutnya; selanjutnya", "cause" to "sebab; menyebabkan", "become" to "menjadi",
        "spirit" to "semangat; roh", "mind" to "pikiran", "air" to "udara",
        "atmosphere" to "suasana; atmosfer", "mood" to "suasana hati", "little" to "kecil; sedikit",
        "tale" to "cerita; kisah", "talk" to "berbicara; percakapan", "female" to "perempuan; betina",
        "noon" to "tengah hari", "sign of the horse" to "shio kuda", "11AM-1PM" to "pukul 11.00–13.00",
        "seventh sign of Chinese zodiac" to "shio ketujuh", "write" to "menulis",
        "ahead" to "di depan; lebih dahulu", "previous" to "sebelumnya", "future" to "masa depan",
        "precedence" to "prioritas; urutan lebih dahulu", "noted" to "terkenal; tercatat",
        "distinguished" to "terkemuka; istimewa", "reputation" to "reputasi; nama baik",
        "stream" to "aliran; sungai kecil", "river or three-stroke river radical (no. 47)" to "sungai; radikal air tiga goresan nomor 47",
        "thousand" to "seribu", "half" to "setengah; separuh", "odd number" to "bilangan ganjil",
        "semi-" to "setengah; semi-", "part-" to "sebagian", "male" to "laki-laki; jantan",
        "Spain" to "Spanyol", "nothingness" to "ketiadaan", "none" to "tidak ada",
        "nothing" to "tidak ada; bukan apa-apa", "nil" to "nol; nihil", "not" to "tidak; bukan",
        "exam" to "ujian; pemeriksaan", "printing" to "percetakan", "proof" to "bukti; pemeriksaan cetak",
        "correction" to "koreksi; perbaikan", "word" to "kata", "speech" to "ucapan; pidato",
        "soil" to "tanah", "earth" to "bumi; tanah", "ground" to "permukaan tanah",
        "Turkey" to "Turki", "hear" to "mendengar", "ask" to "bertanya; meminta",
        "listen" to "mendengarkan", "what" to "apa", "ten thousand" to "sepuluh ribu",
        "10,000" to "sepuluh ribu", "every" to "setiap", "imperial" to "kerajaan; kekaisaran",
        "rest" to "istirahat", "day off" to "hari libur", "retire" to "pensiun; mengundurkan diri",
        "sleep" to "tidur", "length" to "panjang", "ten shaku" to "sepuluh shaku",
        "measure" to "ukuran; mengukur", "Mr." to "Tuan", "Ms." to "Nona; Ibu",
        "height" to "tinggi; ketinggian", "stature" to "perawakan; tinggi badan",
        "all (one has)" to "semua yang dimiliki", "only" to "hanya", "that's all" to "hanya itu",
        "merely" to "semata-mata; hanya", "who" to "siapa", "someone" to "seseorang",
        "somebody" to "seseorang", "stick" to "menempelkan; tongkat", "paste" to "menempelkan; pasta",
        "apply" to "menerapkan; mengoleskan", "counter for long cylindrical things" to "kata penghitung benda panjang berbentuk tabung",
        "one radical (no.1)" to "radikal nomor 1", "two radical (no. 7)" to "radikal nomor 7",
        "mean" to "berarti; makna", "center" to "pusat; tengah", "leader" to "pemimpin",
        "superior" to "unggul; atasan", "senior" to "senior; orang yang lebih tua",
        "present" to "hadiah; saat ini", "main" to "utama", "origin" to "asal; asal-usul",
        "true" to "benar; sejati", "real" to "nyata; sungguhan", "one's lot" to "nasib",
        "share" to "bagian; jatah", "minute" to "menit; bagian kecil", "segment" to "segmen; bagian",
        "knowledge" to "pengetahuan", "wisdom" to "kebijaksanaan", "thought" to "pikiran; pemikiran",
        "heart" to "hati; jantung", "taste" to "rasa; selera", "desire" to "keinginan",
        "liking" to "kesukaan", "negative" to "negatif", "non-" to "non-; bukan",
        "bad" to "buruk; jelek", "ugly" to "jelek; buruk rupa", "clumsy" to "ceroboh; kikuk",
        "make" to "membuat", "production" to "produksi; pembuatan", "prepare" to "menyiapkan",
        "build" to "membangun", "utilize" to "memanfaatkan", "service" to "layanan; jasa",
        "use" to "menggunakan; kegunaan", "employ" to "mempekerjakan; menggunakan",
        "bright" to "terang; cerah", "light" to "cahaya; ringan", "move" to "bergerak; memindahkan",
        "motion" to "gerakan", "confusion" to "kebingungan", "shift" to "bergeser; perubahan",
        "shake" to "mengguncang; menggoyangkan", "capital" to "ibu kota; modal",
        "eye" to "mata", "class" to "kelas; golongan", "look" to "melihat; tampilan",
        "insight" to "wawasan; pemahaman", "experience" to "pengalaman", "care" to "perhatian; merawat",
        "favor" to "kebaikan; bantuan", "traffic" to "lalu lintas", "pass through" to "melewati",
        "avenue" to "jalan besar; jalur", "commute" to "pergi-pulang kerja/sekolah",
        "say" to "mengatakan", "logic" to "logika", "arrangement" to "susunan; pengaturan",
        "justice" to "keadilan", "truth" to "kebenaran", "body" to "tubuh; badan",
        "substance" to "zat; hakikat", "object" to "benda; objek", "reality" to "kenyataan",
        "rice field" to "sawah", "rice paddy" to "sawah", "lord" to "tuan; penguasa",
        "chief" to "kepala; pemimpin", "master" to "ahli; tuan", "principal" to "utama; kepala sekolah",
        "topic" to "topik; pokok bahasan", "subject" to "subjek; mata pelajaran",
        "mind" to "pikiran", "thought" to "pikiran; pemikiran", "public" to "umum; publik",
        "official" to "pejabat; resmi", "governmental" to "pemerintahan", "hold" to "memegang; mengadakan",
        "have" to "memiliki; mempunyai", "plains" to "dataran", "field" to "ladang; bidang",
        "rustic" to "sederhana; pedesaan", "civilian life" to "kehidupan warga sipil",
        "by means of" to "dengan menggunakan", "because" to "karena", "in view of" to "mengingat",
        "compared with" to "dibandingkan dengan", "think" to "berpikir",
        "house" to "rumah", "home" to "rumah; kampung halaman", "family" to "keluarga",
        "professional" to "profesional", "expert" to "pakar; ahli", "performer" to "penampil; pemain",
        "world" to "dunia", "society" to "masyarakat", "many" to "banyak",
        "frequent" to "sering", "much" to "banyak; sangat", "correct" to "benar; tepat",
        "righteous" to "adil; benar", "relax" to "bersantai; rileks", "cheap" to "murah",
        "quiet" to "tenang; sunyi", "rested" to "beristirahat", "contented" to "puas",
        "peaceful" to "damai; tenteram", "institution" to "lembaga; institusi",
        "temple" to "kuil; vihara", "mansion" to "rumah besar; kediaman",
        "boundary" to "batas; perbatasan", "teach" to "mengajar", "faith" to "iman; keyakinan",
        "doctrine" to "ajaran; doktrin", "sentence" to "kalimat; hukuman",
        "literature" to "sastra; literatur", "style" to "gaya", "art" to "seni",
        "decoration" to "hiasan; dekorasi", "figures" to "angka; tokoh", "plan" to "rencana",
        "beginning" to "permulaan; awal", "former time" to "masa lampau", "heavy" to "berat",
        "important" to "penting", "esteem" to "menghargai; penghormatan", "respect" to "menghormati; rasa hormat",
        "near" to "dekat", "early" to "awal; lebih awal", "akin" to "serupa; mirip",
        "tantamount" to "setara dengan", "think over" to "memikirkan matang-matang",
        "picture" to "gambar; foto", "sea" to "laut", "ocean" to "samudra",
        "sell" to "menjual", "road-way" to "jalan; jalur", "street" to "jalan; jalan raya",
        "district" to "wilayah; distrik", "course" to "jalur; mata kuliah", "moral" to "moral",
        "teachings" to "ajaran", "gather" to "mengumpulkan; berkumpul", "congregate" to "berkumpul",
        "swarm" to "berkerumun; kawanan", "flock" to "kawanan; berbondong-bondong",
        "separate" to "memisahkan; terpisah", "branch off" to "bercabang", "diverge" to "menyimpang; bercabang",
        "fork" to "garpu; percabangan", "another" to "yang lain", "extra" to "tambahan",
        "specially" to "secara khusus", "order" to "memesan; perintah; urutan",
        "messenger" to "utusan; kurir", "envoy" to "utusan", "ambassador" to "duta besar",
        "goods" to "barang; produk", "article" to "barang; artikel", "plot" to "rencana; alur cerita",
        "scheme" to "skema; rencana", "death" to "kematian", "die" to "meninggal; mati",
        "private" to "pribadi; swasta", "I" to "saya; aku", "me" to "saya; aku",
        "commence" to "memulai", "begin" to "mulai", "morning" to "pagi",
        "carry" to "membawa", "luck" to "keberuntungan", "destiny" to "takdir",
        "fate" to "nasib; takdir", "transport" to "mengangkut; transportasi",
        "progress" to "kemajuan; berkembang", "advance" to "maju; kemajuan",
        "end" to "akhir; mengakhiri", "finish" to "selesai; menyelesaikan",
        "wide" to "lebar; luas", "broad" to "luas; lebar", "spacious" to "lapang; luas",
        "dwell" to "tinggal; menetap", "reside" to "bertempat tinggal", "live" to "hidup; tinggal",
        "inhabit" to "mendiami; tinggal di", "possess" to "memiliki", "exist" to "ada; eksis",
        "happen" to "terjadi", "occur" to "terjadi; muncul", "approx" to "kira-kira; sekitar",
        "few" to "sedikit; beberapa", "little" to "sedikit; kecil", "town" to "kota kecil",
        "village" to "desa; kampung", "block" to "blok; kawasan", "materials" to "bahan-bahan",
        "craft" to "kerajinan; keterampilan", "construction" to "konstruksi; pembangunan",
        "empty" to "kosong", "void" to "kehampaan; kosong", "vacant" to "kosong; tidak terisi",
        "vacuum" to "ruang hampa; vakum", "hurry" to "terburu-buru", "emergency" to "keadaan darurat",
        "sudden" to "mendadak; tiba-tiba", "steep" to "curam", "stop" to "berhenti; menghentikan",
        "halt" to "berhenti", "escort" to "mengawal; pendamping", "send" to "mengirim",
        "cut" to "memotong", "cutoff" to "pemutusan; batas", "be sharp" to "tajam",
        "revolve" to "berputar", "turn around" to "berbalik; berputar", "polish" to "memoles; mengasah",
        "sharpen" to "menajamkan; mengasah", "leg" to "kaki", "foot" to "telapak kaki; kaki",
        "be sufficient" to "mencukupi", "research" to "penelitian; riset", "comfort" to "kenyamanan",
        "ease" to "kemudahan; ketenangan", "rouse" to "membangunkan; membangkitkan",
        "wake up" to "bangun tidur", "get up" to "bangun; berdiri", "arrive" to "tiba",
        "wear" to "memakai", "store" to "toko; menyimpan", "shop" to "toko; berbelanja",
        "ill" to "sakit", "sick" to "sakit", "quality" to "kualitas; mutu",
        "temperament" to "watak; temperamen", "wait" to "menunggu", "depend on" to "bergantung pada",
        "test" to "tes; menguji", "try" to "mencoba", "attempt" to "percobaan; upaya",
        "experiment" to "eksperimen", "ordeal" to "cobaan; pengalaman berat",
        "tribe" to "suku; kelompok", "silver" to "perak", "reflect" to "memantulkan; merenungkan",
        "reflection" to "pantulan; refleksi", "projection" to "proyeksi", "parent" to "orang tua",
        "intimacy" to "keakraban; kedekatan", "relative" to "kerabat; relatif",
        "familiarity" to "keakraban; pengetahuan", "verification" to "verifikasi; pembuktian",
        "effect" to "efek; pengaruh", "testing" to "pengujian", "hero" to "pahlawan",
        "outstanding" to "unggul; luar biasa", "doctor" to "dokter", "medicine" to "obat; ilmu kedokteran",
        "attend" to "menghadiri; melayani", "doing" to "melakukan; pengerjaan",
        "serve" to "melayani", "past" to "masa lalu; lampau", "quit" to "berhenti; keluar",
        "elapse" to "berlalu; melewati waktu", "eliminate" to "menghilangkan; menyingkirkan",
        "flavor" to "rasa; cita rasa", "copy" to "menyalin; salinan", "be photographed" to "difoto",
        "describe" to "menggambarkan; menjelaskan", "character" to "karakter; huruf",
        "letter" to "huruf; surat", "solution" to "solusi; penyelesaian", "answer" to "jawaban; menjawab",
        "night" to "malam", "evening" to "sore; malam", "sound" to "suara; bunyi",
        "noise" to "kebisingan; suara", "pour" to "menuangkan", "irrigate" to "mengairi",
        "flow into" to "mengalir ke", "concentrate on" to "berkonsentrasi pada",
        "comment" to "komentar; mengomentari", "annotate" to "memberi catatan",
        "homecoming" to "kepulangan", "result in" to "mengakibatkan; menghasilkan",
        "old" to "tua; lama", "song" to "lagu", "sing" to "bernyanyi",
        "buy" to "membeli", "false" to "palsu; salah", "evil" to "jahat",
        "wrong" to "salah; keliru", "map" to "peta", "drawing" to "gambar; menggambar",
        "extraordinary" to "luar biasa", "audacious" to "berani; lancang", "week" to "minggu",
        "room" to "ruangan; kamar", "apartment" to "apartemen", "chamber" to "ruang; kamar",
        "walk" to "berjalan", "wind" to "angin", "manner" to "cara; sikap",
        "paper" to "kertas", "flower" to "bunga", "springtime" to "musim semi",
        "spring (season)" to "musim semi", "building" to "bangunan", "palace" to "istana",
        "roof" to "atap", "seller" to "penjual", "color" to "warna",
        "run" to "berlari; menjalankan", "autumn" to "musim gugur", "summer" to "musim panas",
        "learn" to "belajar", "foreign" to "asing; luar negeri", "Western style" to "gaya Barat",
        "trip" to "perjalanan; wisata", "travel" to "bepergian; perjalanan", "clothing" to "pakaian",
        "admit" to "mengakui; menerima", "obey" to "mematuhi; menaati", "borrow" to "meminjam",
        "rent" to "menyewa", "weekday" to "hari kerja", "drink" to "minum; minuman",
        "smoke" to "merokok; asap", "meat" to "daging", "lend" to "meminjamkan",
        "bird" to "burung", "chicken" to "ayam", "meal" to "makanan; waktu makan",
        "boiled rice" to "nasi", "exertion" to "pengerahan tenaga", "endeavour" to "usaha; berupaya",
        "encourage" to "mendorong; menyemangati", "strive" to "berusaha keras",
        "make effort" to "berupaya", "diligent" to "rajin; tekun", "winter" to "musim dingin",
        "daytime" to "siang hari", "tea" to "teh", "faithful service to elders" to "berbakti kepada orang tua",
        "cow" to "sapi", "fish" to "ikan", "dog" to "anjing",
        "younger sister" to "adik perempuan", "elder sister" to "kakak perempuan",
        "elder brother" to "kakak laki-laki", "younger brother" to "adik laki-laki",
        "China" to "Tiongkok; Cina", "boy" to "anak laki-laki", "priest" to "pendeta; biksu",
        "uncanny" to "aneh; misterius", "weird" to "aneh", "threatening" to "mengancam",
        "horrible" to "mengerikan", "get thin" to "menjadi kurus"
    )

    fun translateMeanings(values: List<String>): List<String> {
        val translated = values.map(::translateMeaning).filter { it != "Arti belum tersedia" }.distinct()
        return translated.ifEmpty { listOf("Arti belum tersedia") }
    }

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
            KanjiEntry(o.optString("character"), level, translateMeanings(strings(o.optJSONArray("meanings"))),
                strings(o.optJSONArray("onyomi")), strings(o.optJSONArray("kunyomi")),
                o.optInt("strokes"), strings(o.optJSONArray("words")).take(5))
        }
    }

    fun vocabulary(context: Context, level: String): List<VocabEntry> = read(context, "jlpt/vocab/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            VocabEntry(o.optString("word"), o.optString("reading"), o.optString("romaji"),
                translateMeanings(strings(o.optJSONArray("meanings"))), level)
        }
    }

    fun grammar(context: Context, level: String): List<GrammarEntry> = read(context, "jlpt/grammar/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            val examples = o.optJSONArray("examples")
            val example = examples?.optJSONObject(0)?.optString("ja").orEmpty()
            GrammarEntry(o.optString("pattern"), translateMeanings(listOf(o.optString("meaning"))).first(), translateFormation(o.optString("formation")), level, example)
        }
    }

    private fun <T> read(context: Context, path: String, parse: (JSONArray) -> List<T>): List<T> =
        runCatching { context.assets.open(path).bufferedReader().use { parse(JSONArray(it.readText())) } }.getOrDefault(emptyList())
}
