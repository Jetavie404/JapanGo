package com.japango.app

import android.content.Context
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import kotlin.random.Random

private val StudyInk = Color(0xFF080B14)
private val StudyPanel = Color(0xC51B2233)
private val StudyWhite = Color(0xFFF7F8FF)
private val StudyMuted = Color(0xFFA6AEC2)
private val StudyPink = Color(0xFFFF78B7)
private val StudyBlue = Color(0xFF7C8CFF)

@Composable
private fun StudyCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().animateContentSize(),
        color = StudyPanel,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = .18f)),
        shadowElevation = 9.dp
    ) { Column(Modifier.padding(16.dp), content = content) }
}

@Composable
private fun StudyHeader(title: String, subtitle: String) {
    Column(Modifier.padding(bottom = 8.dp)) {
        Text(title, color = StudyWhite, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
        Text(subtitle, color = StudyMuted, fontSize = 12.sp)
        Spacer(Modifier.height(9.dp))
        Box(Modifier.width(42.dp).height(3.dp).clip(RoundedCornerShape(8.dp))
            .background(androidx.compose.ui.graphics.Brush.horizontalGradient(listOf(StudyBlue, StudyPink))))
    }
}

@Composable
fun JlptCatalogScreen(onOpen: (String, String) -> Unit) {
    val levels = listOf(
        Triple("N5", "Pemula", "Memahami ungkapan dan kalimat dasar."),
        Triple("N4", "Dasar", "Memahami bahasa Jepang dasar dalam situasi sehari-hari."),
        Triple("N3", "Menengah", "Memahami bahasa Jepang dalam kehidupan sehari-hari."),
        Triple("N2", "Menengah lanjut", "Memahami bahasa Jepang dalam berbagai situasi."),
        Triple("N1", "Mahir", "Memahami bahasa Jepang pada konteks luas dan kompleks.")
    )
    val kanjiTargets = mapOf("N5" to "±100", "N4" to "±300", "N3" to "±650", "N2" to "±1.000", "N1" to "±2.000")
    val vocabTargets = mapOf("N5" to "±800", "N4" to "±1.500", "N3" to "±3.750", "N2" to "±6.000", "N1" to "±10.000")
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { StudyHeader("Jalur JLPT", "Kurikulum bertahap dari N5 sampai N1") }
        item {
            StudyCard {
                Text("Catatan jumlah materi", color = StudyPink, fontWeight = FontWeight.Bold)
                Text("JLPT tidak menerbitkan daftar resmi jumlah Kanji, kosakata, atau grammar sejak revisi 2010. Angka di bawah adalah target belajar yang umum dipakai, bukan batas resmi ujian.", color = StudyMuted, fontSize = 11.sp)
            }
        }
        items(levels) { level ->
            StudyCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(level.first, color = StudyPink, fontSize = 30.sp, fontWeight = FontWeight.Black, modifier = Modifier.width(58.dp))
                    Column(Modifier.weight(1f)) {
                        Text(level.second, color = StudyWhite, fontWeight = FontWeight.Bold)
                        Text(level.third, color = StudyMuted, fontSize = 11.sp)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("Target kumulatif: Kanji ${kanjiTargets[level.first]} • Kosakata ${vocabTargets[level.first]}", color = StudyBlue, fontSize = 10.sp)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("Kanji", "Vocabulary", "Grammar").forEach { category ->
                        Surface(
                            modifier = Modifier.weight(1f).clickable { onOpen(level.first, category) },
                            color = Color(0x557C8CFF), shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = .14f))
                        ) {
                            Text(when (category) { "Vocabulary" -> "Kosakata"; "Grammar" -> "Tata Bahasa"; else -> category }, color = StudyWhite, fontSize = 10.sp, fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(vertical = 11.dp), textAlign = TextAlign.Center)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StudyLibraryScreen(context: Context, level: String, category: String, onLevel: (String) -> Unit, onCategory: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    val entries = remember(level, category) {
        when (category) {
            "Kanji" -> StudyData.kanji(context, level).map {
                Triple(it.character, "Bacaan Onyomi: ${it.onyomi.joinToString()} • Kunyomi: ${it.kunyomi.joinToString()}",
                    it.meanings.joinToString(", ") + " • ${it.strokes} goresan • contoh: ${it.words.take(4).joinToString()}")
            }
            "Vocabulary" -> StudyData.vocabulary(context, level).map {
                Triple(it.word, "${it.reading} • ${it.romaji}", it.meanings.joinToString(", "))
            }
            else -> StudyData.grammar(context, level).map {
                Triple(it.pattern, it.formation, it.meaning + if (it.example.isNotBlank()) " • ${it.example}" else "")
            }
        }
    }
    val filtered = entries.filter { it.first.contains(query, true) || it.second.contains(query, true) || it.third.contains(query, true) }
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { StudyHeader("${when (category) { "Kanji" -> "Kanji"; "Vocabulary" -> "Kosakata"; else -> "Tata Bahasa" }} $level", "${filtered.size} dari ${entries.size} materi tersedia tanpa internet") }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("N5", "N4", "N3", "N2", "N1").forEach {
                    FilterChip(selected = level == it, onClick = { onLevel(it) }, label = { Text(when (it) { "Vocabulary" -> "Kosakata"; "Grammar" -> "Tata Bahasa"; else -> it }) })
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("Kanji", "Vocabulary", "Grammar").forEach {
                    FilterChip(selected = category == it, onClick = { onCategory(it) }, label = { Text(when (it) { "Vocabulary" -> "Kosakata"; "Grammar" -> "Tata Bahasa"; else -> it }) })
                }
            }
        }
        item {
            OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Cari kanji, kosakata, atau artinya") }, singleLine = true)
        }
        if (filtered.isEmpty()) item {
            StudyCard { Text("Materi belum tersedia. Periksa kembali paket materi pada versi aplikasi ini.", color = StudyWhite) }
        }
        items(filtered) { entry ->
            StudyCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(entry.first, color = StudyWhite, fontSize = if (category == "Kanji") 30.sp else 18.sp,
                        fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text(level, color = StudyPink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                if (entry.second.isNotBlank()) Text(entry.second, color = StudyBlue, fontSize = 11.sp)
                Text(entry.third, color = StudyMuted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun DailyQuestScreen(onStudy: () -> Unit, onPractice: () -> Unit) {
    val quests = remember {
        listOf(
            Triple("Penjelajah Kanji", "Pelajari 5 Kanji baru", false),
            Triple("Pengumpul Kosakata", "Pelajari 10 kosakata", false),
            Triple("Perangkai Kalimat", "Baca 3 pola tata bahasa", false),
            Triple("Pemula Kuis", "Selesaikan satu sesi kuis acak", true),
            Triple("Pembaca Harian", "Pelajari 5 contoh kata", false),
            Triple("Pemanasan Kana", "Ulangi 10 karakter kana", false),
            Triple("Belajar Kilat", "Selesaikan satu sesi belajar", false),
            Triple("Uji Ingatan", "Uji ingatanmu dengan kuis", true),
            Triple("Jaga Konsistensi", "Selesaikan dua aktivitas belajar", false),
            Triple("Ulasan Cepat", "Ulangi materi yang pernah dipelajari", false)
        ).shuffled(Random(LocalDate.now().toEpochDay())).take(3)
    }
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { StudyHeader("Misi Harian", "Tiga tantangan pilihan setiap hari") }
        items(quests) { quest ->
            StudyCard {
                Text("TANTANGAN HARIAN", color = StudyPink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text(quest.first, color = StudyWhite, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text(quest.second, color = StudyMuted, fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
                Button(onClick = if (quest.third) onPractice else onStudy, modifier = Modifier.fillMaxWidth()) {
                    Text("Mulai tantangan")
                }
            }
        }
        item { Text("Tantangan diperbarui setiap hari. Selesaikan aktivitas untuk mengembangkan kemampuan belajarmu.", color = StudyMuted, fontSize = 11.sp) }
    }
}

private data class RandomQuestion(val prompt: String, val answer: String, val choices: List<String>, val note: String)

@Composable
fun RandomPracticeScreen(context: Context, level: String, onReward: (Int) -> Unit) {
    val questions = remember(level) {
        val all = mutableListOf<RandomQuestion>()
        val vocab = StudyData.vocabulary(context, level)
        vocab.filter { it.meanings.isNotEmpty() && it.meanings.first() != "Makna belum diterjemahkan" }.forEach { item ->
            val answer = item.meanings.first()
            val distractors = vocab.mapNotNull { it.meanings.firstOrNull() }
                .filter { it.isNotBlank() && it != "Makna belum diterjemahkan" && it != answer }
                .distinct()
                .shuffled()
                .take(3)
            val choices = (distractors + answer).distinct().shuffled()
            if (choices.size == 4 && answer in choices) {
                all += RandomQuestion(item.word, answer, choices, "Cara baca: ${item.reading} • ${item.romaji}")
            }
        }
        val kanji = StudyData.kanji(context, level)
        kanji.filter { it.meanings.isNotEmpty() && it.meanings.first() != "Makna belum diterjemahkan" }.forEach { item ->
            val answer = item.meanings.first()
            val distractors = kanji.mapNotNull { it.meanings.firstOrNull() }
                .filter { it.isNotBlank() && it != answer }
                .distinct()
                .shuffled()
                .take(3)
            val choices = (distractors + answer).distinct().shuffled()
            if (choices.size == 4 && answer in choices) {
                all += RandomQuestion(item.character, answer, choices, "Bacaan Onyomi: ${item.onyomi.take(2).joinToString()} • Kunyomi: ${item.kunyomi.take(2).joinToString()}")
            }
        }
        all.shuffled().take(10)
    }
    var index by remember(level) { mutableIntStateOf(0) }
    var selected by remember(level) { mutableStateOf<String?>(null) }
    var checked by remember(level) { mutableStateOf(false) }
    var score by remember(level) { mutableIntStateOf(0) }
    var finished by remember(level) { mutableStateOf(false) }
    val current = questions.getOrNull(index)
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { StudyHeader("Latihan Acak", "10 soal acak dari materi $level") }
        if (finished) {
            item {
                StudyCard {
                    Text("LATIHAN SELESAI", color = StudyPink, fontWeight = FontWeight.Bold)
                    Text("$score / ${questions.size}", color = StudyWhite, fontSize = 38.sp, fontWeight = FontWeight.Black)
                    Button(onClick = { onReward(score * 5); index = 0; selected = null; checked = false; score = 0; finished = false }) {
                        Text("Klaim hadiah • +${score * 5} EXP")
                    }
                    TextButton(onClick = { index = 0; selected = null; checked = false; score = 0; finished = false }) { Text("Buat soal acak baru") }
                }
            }
        } else if (current == null) {
            item { StudyCard { Text("Belum ada soal untuk tingkat ini. Periksa kembali paket materi offline.", color = StudyWhite) } }
        } else {
            item {
                StudyCard {
                    Text("SOAL ${index + 1} / ${questions.size}", color = StudyPink, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    Text("Pilih arti dalam bahasa Indonesia yang paling tepat", color = StudyMuted, fontSize = 12.sp)
                    Text(current.prompt, color = StudyWhite, fontSize = 38.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.CenterHorizontally).padding(17.dp))
                    Text(current.note, color = StudyMuted, fontSize = 10.sp)
                }
            }
            items(current.choices) { choice ->
                Surface(
                    modifier = Modifier.fillMaxWidth().clickable(enabled = !checked) { selected = choice },
                    color = if (selected == choice) Color(0x887C8CFF) else StudyPanel,
                    shape = RoundedCornerShape(15.dp),
                    border = BorderStroke(1.dp, if (selected == choice) StudyBlue else Color.White.copy(alpha = .14f))
                ) { Text(choice, color = StudyWhite, modifier = Modifier.padding(16.dp)) }
            }
            item {
                Button(onClick = {
                    if (!checked && selected != null) { checked = true; if (selected == current.answer) score++ }
                    else if (checked && index < questions.lastIndex) { index++; selected = null; checked = false }
                    else if (checked) finished = true
                }, enabled = selected != null || checked, modifier = Modifier.fillMaxWidth()) {
                    Text(if (!checked) "Periksa jawaban" else if (index < questions.lastIndex) "Soal berikutnya" else "Lihat hasil")
                }
                if (checked) Text(if (selected == current.answer) "Tepat! Jawabanmu benar." else "Jawaban: ${current.answer}", color = if (selected == current.answer) Color(0xFF8EE6B0) else StudyPink)
            }
        }
    }
}
