package com.japango.app

import android.content.Context
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import kotlinx.coroutines.delay
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.LocalTextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import java.time.LocalDate
import kotlin.random.Random

private val Ink = Color(0xFF070910)
private val Panel = Color(0xB91B2030)
private val PanelStrong = Color(0xE6222939)
private val Accent = Color(0xFF7C8CFF)
private val Pink = Color(0xFFFF78B7)
private val Muted = Color(0xFFA6AEC2)
private val White = Color(0xFFF7F8FF)
private val JapanGoFont = FontFamily(Font(R.font.nunito))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(7, 9, 16)
        window.navigationBarColor = android.graphics.Color.rgb(7, 9, 16)
        window.decorView.systemUiVisibility = 0
        setContent { JapanGoApp(applicationContext) }
    }
}

@Composable
private fun JapanGoApp(context: Context) {
    val prefs = remember { context.getSharedPreferences("japango_local", Context.MODE_PRIVATE) }
    var tab by remember { mutableStateOf("Home") }
    var showSplash by remember { mutableStateOf(true) }
    var displayName by remember { mutableStateOf(prefs.getString("display_name", "Pelajar JapanGo") ?: "Pelajar JapanGo") }
    var bio by remember { mutableStateOf(prefs.getString("profile_bio", "Sedang memulai perjalanan belajar bahasa Jepang. 🇯🇵") ?: "") }
    var avatar by remember { mutableStateOf(prefs.getString("profile_avatar", null)) }
    var totalLessons by remember { mutableIntStateOf(prefs.getInt("total_lessons", 0)) }
    var totalStudyDays by remember { mutableIntStateOf(prefs.getInt("total_study_days", 0)) }
    var wallpaper by remember { mutableStateOf(prefs.getString("wallpaper", null)) }
    var streak by remember { mutableIntStateOf(prefs.getInt("streak", 0)) }
    var xp by remember { mutableIntStateOf(prefs.getInt("xp", 0)) }
    var lastStudy by remember { mutableStateOf(prefs.getString("last_study", "") ?: "") }
    var lesson by remember { mutableStateOf("Hiragana") }
    var studyLevel by remember { mutableStateOf("N5") }
    var studyCategory by remember { mutableStateOf("Kanji") }
    var searchOpen by remember { mutableStateOf(false) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            runCatching { context.contentResolver.takePersistableUriPermission(it, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            wallpaper = it.toString()
            prefs.edit().putString("wallpaper", it.toString()).apply()
        }
    }
    val avatarPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            runCatching { context.contentResolver.takePersistableUriPermission(it, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            avatar = it.toString()
            prefs.edit().putString("profile_avatar", it.toString()).apply()
        }
    }
    LaunchedEffect(Unit) { delay(1450); showSplash = false }

    fun reward(points: Int) {
        val today = LocalDate.now().toString()
        if (lastStudy != today) {
            val yesterday = LocalDate.now().minusDays(1).toString()
            streak = if (lastStudy == yesterday) streak + 1 else 1
            lastStudy = today
            totalStudyDays += 1
            prefs.edit().putInt("streak", streak).putString("last_study", today).putInt("total_study_days", totalStudyDays).apply()
        }
        xp += points
        totalLessons += 1
        prefs.edit().putInt("xp", xp).putInt("total_lessons", totalLessons).apply()
    }

    MaterialTheme(colorScheme = darkColorScheme(primary = Accent, background = Ink, surface = Panel, onSurface = White)) {
        androidx.compose.runtime.CompositionLocalProvider(LocalTextStyle provides LocalTextStyle.current.copy(fontFamily = JapanGoFont)) {
        Box(Modifier.fillMaxSize().background(Ink)) {
            if (wallpaper != null) {
                AsyncImage(model = wallpaper, contentDescription = "Wallpaper JapanGo", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Box(Modifier.fillMaxSize().background(Color(0xC9070910)))
            } else {
                Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Color(0xFF151B32), Ink, Color(0xFF241626)))))
            }
            Column(Modifier.fillMaxSize().statusBarsPadding()) {
                Box(Modifier.weight(1f)) {
                    AnimatedContent(
                        targetState = tab,
                        transitionSpec = {
                            (fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 18 }) togetherWith
                                (fadeOut(tween(160)) + slideOutHorizontally(tween(160)) { -it / 24 })
                        },
                        label = "JapanGoPageTransition"
                    ) { page ->
                        when (page) {
                            "Home" -> HomeScreen(streak, xp, lastStudy == LocalDate.now().toString(),
                                onLearn = { tab = "Learn" }, onPractice = { tab = "Practice" }, onReward = { reward(20) }, onQuests = { tab = "Quests" })
                            "Learn" -> LearnScreen(onOpen = { lesson = it; tab = "Lesson" })
                            "Lesson" -> LessonScreen(lesson, onBack = { tab = "Learn" }, onComplete = { reward(15); tab = "Learn" })
                            "Practice" -> RandomPracticeScreen(context, studyLevel, onReward = { reward(it) })
                            "JLPT" -> JlptCatalogScreen(onOpen = { level, category -> studyLevel = level; studyCategory = category; tab = "Library" })
                            "Library" -> StudyLibraryScreen(context, studyLevel, studyCategory, onLevel = { studyLevel = it }, onCategory = { studyCategory = it })
                            "Quests" -> DailyQuestScreen(onStudy = { tab = "Learn" }, onPractice = { tab = "Practice" })
                            "Search" -> SearchScreen(onOpen = { lesson = it; tab = "Lesson" })
                            "Pengaturan" -> SettingsScreen(wallpaper != null,
                                onPick = { picker.launch(arrayOf("image/*")) },
                                onReset = { wallpaper = null; prefs.edit().remove("wallpaper").apply() },
                                onBack = { tab = "Profile" })
                            else -> ProfileScreen(displayName, bio, avatar, streak, xp, totalLessons, totalStudyDays,
                                onEdit = { name, description ->
                                    displayName = name; bio = description
                                    prefs.edit().putString("display_name", name).putString("profile_bio", description).apply()
                                },
                                onAvatar = { avatarPicker.launch(arrayOf("image/*")) },
                                onSettings = { tab = "Pengaturan" })
                        }
                    }
                }
                BottomGlassNav(tab, onSelect = { tab = it }, onSearch = { tab = "Search" })
            }
            androidx.compose.animation.AnimatedVisibility(
                visible = showSplash,
                enter = fadeIn(tween(180)),
                exit = fadeOut(tween(380))
            ) { SplashScreen() }
        }
    }
}

@Composable
private fun BottomGlassNav(tab: String, onSelect: (String) -> Unit, onSearch: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().navigationBarsPadding().padding(start = 12.dp, end = 12.dp, bottom = 8.dp, top = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            modifier = Modifier.weight(1f),
            color = Color(0xA91D2332),
            shape = RoundedCornerShape(34.dp),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.34f)),
            shadowElevation = 16.dp
        ) {
            Row(Modifier.padding(horizontal = 4.dp, vertical = 5.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                NavItem("Home", "Beranda", Icons.Rounded.Home, tab == "Home", onSelect)
                NavItem("Learn", "Belajar", Icons.Rounded.MenuBook, tab == "Learn" || tab == "Lesson", onSelect)
                NavItem("Practice", "Latihan", Icons.Rounded.PlayCircle, tab == "Practice", onSelect)
                NavItem("JLPT", "JLPT", Icons.Rounded.School, tab == "JLPT", onSelect)
                NavItem("Profile", "Profil", Icons.Rounded.Person, tab == "Profile", onSelect)
            }
        }
        Surface(
            modifier = Modifier.size(54.dp).clickable { onSearch() },
            color = Color(0xA91D2332),
            shape = CircleShape,
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.34f)),
            shadowElevation = 16.dp
        ) {
            Box(contentAlignment = Alignment.Center) { Icon(Icons.Rounded.Search, "Search", tint = White, modifier = Modifier.size(23.dp)) }
        }
    }
}

@Composable
private fun RowScope.NavItem(key: String, label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onSelect: (String) -> Unit) {
    Column(
        Modifier.weight(1f).clip(RoundedCornerShape(25.dp))
            .background(if (selected) Brush.verticalGradient(listOf(Color(0x777D8CFF), Color(0x443B4B91))) else Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent)))
            .clickable { onSelect(key) }.padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(icon, null, tint = if (selected) White else Muted, modifier = Modifier.size(20.dp))
        Text(label, color = if (selected) White else Muted, fontSize = 9.sp, maxLines = 1)
    }
}

@Composable
private fun HomeScreen(streak: Int, xp: Int, completed: Boolean, onLearn: () -> Unit, onPractice: () -> Unit, onReward: () -> Unit, onQuests: () -> Unit) {
    LazyColumn(contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 22.dp), verticalArrangement = Arrangement.spacedBy(17.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("こんにちは！", color = Muted, fontSize = 14.sp)
                    Text("JapanGo", color = White, fontSize = 31.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Perjalanan belajarmu dimulai di sini.", color = Muted, fontSize = 12.sp)
                }
                GlassPill { AsyncImage(model = "file:///android_asset/images/japango_logo.webp", contentDescription = "Logo JapanGo", modifier = Modifier.size(42.dp), contentScale = ContentScale.Fit) }
            }
        }
        item {
            GlassCard {
                Text("PERJALANAN HARIAN", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(7.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Rounded.LocalFireDepartment, null, tint = Pink, modifier = Modifier.size(25.dp)); Spacer(Modifier.width(6.dp)); Text("$streak hari berturut-turut", color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold) }
                        Text("Terus jaga kebiasaan belajarmu", color = Muted, fontSize = 12.sp)
                    }
                    Text("✧  $xp XP", color = Pink, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Spacer(Modifier.height(14.dp))
                Row(Modifier.fillMaxWidth().height(7.dp).clip(CircleShape).background(Color.White.copy(alpha = .12f))) {
                    Box(Modifier.fillMaxWidth(if (completed) 1f else .62f).fillMaxHeight().clip(CircleShape).background(Brush.horizontalGradient(listOf(Accent, Pink))))
                }
                Text(if (completed) "Target belajar hari ini selesai" else "Target harian • 1 pelajaran singkat", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(11.dp)) {
                StatTile("TOTAL EXP", xp.toString(), "✧", Modifier.weight(1f))
                StatTile("STREAK", "$streak hari", "◷", Modifier.weight(1f))
            }
        }
        item {
            SectionHeading("Lanjutkan belajar", "Teruskan materi terakhirmu")
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(54.dp).clip(RoundedCornerShape(17.dp)).background(Color(0x447C8CFF)), contentAlignment = Alignment.Center) {
                        Text("あ", color = White, fontSize = 29.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                        Text("Dasar Hiragana", color = White, fontWeight = FontWeight.Bold)
                        Text("Aksara Jepang • Pemula", color = Muted, fontSize = 11.sp)
                    }
                    Icon(Icons.Rounded.ChevronRight, null, tint = White)
                }
                Spacer(Modifier.height(12.dp))
                GlassButton("Mulai belajar", onLearn)
            }
        }
        item {
            SectionHeading("Latihan cepat", "Asah kemampuanmu setiap hari")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SmallAction(Icons.Rounded.MenuBook, "Aksara", Modifier.weight(1f), onLearn)
                SmallAction(Icons.Rounded.Translate, "Tata Bahasa", Modifier.weight(1f), onLearn)
                SmallAction(Icons.Rounded.PlayCircle, "Kuis", Modifier.weight(1f), onPractice)
            }
        }
        item {
            GlassCard(Modifier.clickable { onQuests() }) {
                Text("Misi Harian", color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Tiga tantangan pilihan setiap hari", color = Muted, fontSize = 12.sp)
            }
        }
        item {
            GlassCard {
                Text("JLPT N5 → N1", color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Latihan acak dari bank Kanji dan kosakata", color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun LearnScreen(onOpen: (String) -> Unit) {
    val courses = listOf(
        listOf("Hiragana", "ひらがな", "46 karakter dasar beserta variasi bunyinya", "あ"),
        listOf("Katakana", "カタカナ", "Aksara untuk kata serapan dan nama asing", "ア"),
        listOf("Vocabulary", "語彙", "Kosakata sehari-hari beserta artinya", "語"),
        listOf("Grammar", "文法", "Pola kalimat dan contoh penggunaannya", "文"),
        listOf("Kanji", "漢字", "Arti dan cara baca Kanji yang sering digunakan", "漢")
    )
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item { PageTitle("Belajar Bahasa Jepang", "Pilih materi dan pelajari secara bertahap") }
        items(courses) { item ->
            GlassCard(Modifier.clickable { onOpen(item[0]) }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(56.dp).clip(RoundedCornerShape(17.dp)).background(Color(0x447C8CFF)), contentAlignment = Alignment.Center) {
                        Text(item[2].take(0) + item[3], color = White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f).padding(horizontal = 13.dp)) {
                        Text(item[0], color = White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(item[1], color = Pink, fontSize = 12.sp)
                        Text(item[2], color = Muted, fontSize = 11.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                    Icon(Icons.Rounded.ChevronRight, null, tint = Muted)
                }
            }
        }
    }
}

@Composable
private fun LessonScreen(title: String, onBack: () -> Unit, onComplete: () -> Unit) {
    val kana = listOf(
        "あ" to "a", "い" to "i", "う" to "u", "え" to "e", "お" to "o",
        "か" to "ka", "き" to "ki", "く" to "ku", "け" to "ke", "こ" to "ko",
        "さ" to "sa", "し" to "shi", "す" to "su", "せ" to "se", "そ" to "so",
        "た" to "ta", "ち" to "chi", "つ" to "tsu", "て" to "te", "と" to "to",
        "な" to "na", "に" to "ni", "ぬ" to "nu", "ね" to "ne", "の" to "no",
        "は" to "ha", "ひ" to "hi", "ふ" to "fu", "へ" to "he", "ほ" to "ho",
        "ま" to "ma", "み" to "mi", "む" to "mu", "め" to "me", "も" to "mo",
        "や" to "ya", "ゆ" to "yu", "よ" to "yo",
        "ら" to "ra", "り" to "ri", "る" to "ru", "れ" to "re", "ろ" to "ro",
        "わ" to "wa", "を" to "wo", "ん" to "n"
    )
    val isKana = title == "Hiragana" || title == "Katakana"
    val vocab = listOf("こんにちは" to "konnichiwa • halo", "ありがとう" to "arigatou • terima kasih", "水" to "みず / mizu • air", "猫" to "ねこ / neko • kucing", "学生" to "がくせい / gakusei • pelajar")
    val grammar = listOf("A は B です" to "Pola kalimat dasar: A adalah B.", "A の B" to "の menunjukkan kepemilikan atau hubungan.", "A を たべます" to "を menandai objek yang dikenai tindakan.")
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Rounded.ArrowBack, null, tint = White) }
                Column { Text(title, color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold); Text("Pelajaran pemula", color = Muted, fontSize = 12.sp) }
            }
        }
        item {
            GlassCard {
                Text(when (title) { "Hiragana" -> "ひらがな"; "Katakana" -> "カタカナ"; "Vocabulary" -> "単語"; "Grammar" -> "文法"; else -> "漢字" }, color = Pink, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text(when (title) {
                    "Hiragana" -> "Hiragana digunakan untuk menulis kata asli Jepang dan unsur tata bahasa."
                    "Katakana" -> "Katakana sering digunakan untuk kata serapan, nama asing, dan penekanan."
                    "Vocabulary" -> "Mulai dengan kosakata sederhana yang sering digunakan."
                    "Grammar" -> "Pelajari pola kalimat dasar untuk menyusun kalimat Jepang."
                    else -> "Kanji adalah karakter yang membawa makna. Pelajari satu per satu beserta bacaannya."
                }, color = Muted, fontSize = 13.sp)
            }
        }
        if (isKana) {
            item { Text("Tabel karakter", color = White, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
            val chart = if (title == "Hiragana") kana else listOf("ア" to "a", "イ" to "i", "ウ" to "u", "エ" to "e", "オ" to "o", "カ" to "ka", "キ" to "ki", "ク" to "ku", "ケ" to "ke", "コ" to "ko", "サ" to "sa", "シ" to "shi", "ス" to "su", "セ" to "se", "ソ" to "so", "タ" to "ta", "チ" to "chi", "ツ" to "tsu", "テ" to "te", "ト" to "to")
            items(chart.chunked(5)) { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    row.forEach { (char, sound) ->
                        GlassCard(Modifier.weight(1f)) {
                            Text(char, color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text(sound, color = Pink, fontSize = 10.sp)
                        }
                    }
                    repeat(5 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        } else {
            val entries = if (title == "Grammar") grammar else if (title == "Vocabulary") vocab else listOf("日" to "にち / nichi • hari", "月" to "つき / tsuki • bulan", "山" to "やま / yama • gunung", "川" to "かわ / kawa • sungai")
            items(entries) { (word, meaning) ->
                GlassCard { Text(word, color = White, fontSize = 23.sp, fontWeight = FontWeight.Bold); Text(meaning, color = Muted, fontSize = 12.sp) }
            }
        }
        item { GlassButton("Selesaikan pelajaran  +15 EXP", onComplete) }
    }
}

@Composable
private fun PracticeScreen(onReward: (Int) -> Unit) {
    var question by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<String?>(null) }
    var checked by remember { mutableStateOf(false) }
    val questions = listOf(
        Triple("あ", "a", listOf("a", "i", "u", "e")),
        Triple("き", "ki", listOf("ka", "ki", "ku", "ko")),
        Triple("ねこ", "kucing", listOf("anjing", "kucing", "burung", "ikan"))
    )
    val current = questions[question.coerceAtMost(questions.lastIndex)]
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageTitle("Latihan", "Kuis singkat • kumpulkan EXP sambil belajar") }
        item {
            GlassCard {
                Text("SOAL ${question + 1} / ${questions.size}", color = Pink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                Text(if (question == 2) "Apa arti kata ini?" else "Bagaimana cara membaca karakter ini?", color = Muted, fontSize = 13.sp)
                Text(current.first, color = White, fontSize = 48.sp, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.CenterHorizontally).padding(18.dp))
            }
        }
        items(current.third) { option ->
            Surface(
                modifier = Modifier.fillMaxWidth().clickable(enabled = !checked) { selected = option },
                color = if (selected == option) Color(0x887C8CFF) else Panel,
                shape = RoundedCornerShape(17.dp),
                border = BorderStroke(1.dp, if (selected == option) Accent else Color.White.copy(alpha = .12f))
            ) { Text(option, color = White, modifier = Modifier.padding(17.dp), fontSize = 15.sp) }
        }
        item {
            GlassButton(if (!checked) "Periksa jawaban" else if (question < questions.lastIndex) "Soal berikutnya" else "Selesaikan kuis",
                onClick = {
                    if (!checked && selected != null) checked = true
                    else if (checked && question < questions.lastIndex) { question++; selected = null; checked = false }
                    else if (checked) { onReward(25); question = 0; selected = null; checked = false }
                }, enabled = selected != null || checked)
            if (checked) {
                val correct = selected == current.second
                Text(if (correct) "Benar! EXP akan diberikan setelah selesai." else "Jawaban yang benar: ${current.second}", color = if (correct) Color(0xFF8EE6B0) else Pink, modifier = Modifier.padding(top = 10.dp), fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun JlptScreen(onOpen: (String) -> Unit) {
    val levels = listOf("N5" to "Beginner • Basic words and grammar", "N4" to "Elementary • Everyday Japanese", "N3" to "Intermediate • Daily communication", "N2" to "Upper intermediate • Complex texts", "N1" to "Advanced • High-level Japanese")
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("Jalur JLPT", "Pilih tingkat kemampuan yang ingin kamu capai") }
        items(levels) { (level, description) ->
            GlassCard(Modifier.clickable { onOpen("Vocabulary") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(level, color = Pink, fontSize = 28.sp, fontWeight = FontWeight.Black, modifier = Modifier.width(62.dp))
                    Column(Modifier.weight(1f)) { Text(description, color = White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp); Text("Kanji • Kosakata • Tata Bahasa", color = Muted, fontSize = 10.sp) }
                    Icon(Icons.Rounded.ChevronRight, null, tint = Muted)
                }
            }
        }
    }
}

@Composable
private fun SearchScreen(onOpen: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    val topics = listOf("Hiragana", "Katakana", "Vocabulary", "Grammar", "Kanji")
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("Cari Materi", "Temukan topik yang ingin dipelajari") }
        item {
            OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Cari materi bahasa Jepang...") }, singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = White, unfocusedTextColor = White, focusedBorderColor = Accent, unfocusedBorderColor = Muted))
        }
        items(topics.filter { it.contains(query, true) }) { topic ->
            GlassCard(Modifier.clickable { onOpen(topic) }) { Text(topic, color = White, fontWeight = FontWeight.Bold) }
        }
    }
}

@Composable
private fun ProfileScreen(
    displayName: String, bio: String, avatar: String?, streak: Int, xp: Int,
    totalLessons: Int, totalStudyDays: Int,
    onEdit: (String, String) -> Unit, onAvatar: () -> Unit, onSettings: () -> Unit
) {
    var editOpen by remember { mutableStateOf(false) }
    var draftName by remember(displayName) { mutableStateOf(displayName) }
    var draftBio by remember(bio) { mutableStateOf(bio) }
    val level = xp / 100 + 1
    val levelProgress = (xp % 100) / 100f
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageTitle("Profil Saya", "Perjalanan belajarmu mempelajari bahasa Jepang") }
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(84.dp).clip(CircleShape).background(Color(0x447C8CFF)).clickable { onAvatar() }, contentAlignment = Alignment.Center) {
                        if (avatar != null) AsyncImage(model = avatar, contentDescription = "Foto profil", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                        else Text(displayName.take(1).uppercase(), color = White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f).padding(horizontal = 13.dp)) {
                        Text(displayName, color = White, fontWeight = FontWeight.Bold, fontSize = 18.sp, maxLines = 2)
                        Text("Pelajar JapanGo • Level $level", color = Pink, fontSize = 12.sp)
                        Text(bio, color = Muted, fontSize = 11.sp, maxLines = 3, overflow = TextOverflow.Ellipsis)
                    }
                    IconButton(onClick = { editOpen = true }) { Icon(Icons.Rounded.Edit, "Ubah profil", tint = White) }
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(onClick = onAvatar, modifier = Modifier.fillMaxWidth(), border = BorderStroke(1.dp, Color.White.copy(alpha = .2f))) {
                    Icon(Icons.Rounded.AddAPhoto, null, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Ganti foto profil")
                }
            }
        }
        item {
            GlassCard {
                Text("TINGKAT BELAJAR", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Level $level", color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("Total $xp EXP", color = Pink, fontWeight = FontWeight.Bold)
                }
                Row(Modifier.fillMaxWidth().height(9.dp).clip(CircleShape).background(Color.White.copy(alpha = .12f))) {
                    Box(Modifier.fillMaxWidth(levelProgress).fillMaxHeight().background(Brush.horizontalGradient(listOf(Accent, Pink))))
                }
                Text("${xp % 100}/100 EXP menuju level berikutnya", color = Muted, fontSize = 11.sp)
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                StatTile("STREAK", "$streak hari", "◷", Modifier.weight(1f))
                StatTile("TOTAL XP", "$xp", "✦", Modifier.weight(1f))
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                StatTile("PELAJARAN", "$totalLessons", "▤", Modifier.weight(1f))
                StatTile("HARI BELAJAR", "$totalStudyDays", "◷", Modifier.weight(1f))
            }
        }
        item {
            GlassCard(Modifier.clickable { onSettings() }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(Color(0x447C8CFF)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Rounded.Settings, null, tint = White)
                    }
                    Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                        Text("Pengaturan", color = White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Latar, tampilan, dan preferensi", color = Muted, fontSize = 11.sp)
                    }
                    Icon(Icons.Rounded.ChevronRight, null, tint = Muted)
                }
            }
        }
        item {
            GlassCard {
                Text("Offline & privasi", color = White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text("Profil, foto, streak, XP, dan progres tersimpan secara lokal di perangkat. JapanGo tidak memerlukan akun atau database online.", color = Muted, fontSize = 12.sp)
            }
        }
    }
    if (editOpen) {
        AlertDialog(
            onDismissRequest = { editOpen = false },
            containerColor = PanelStrong,
            title = { Text("Ubah profil", color = White) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = draftName, onValueChange = { draftName = it.take(32) }, label = { Text("Nama tampilan") }, singleLine = true)
                    OutlinedTextField(value = draftBio, onValueChange = { draftBio = it.take(120) }, label = { Text("Deskripsi / bio") }, minLines = 2)
                }
            },
            confirmButton = { TextButton(onClick = { onEdit(draftName.ifBlank { "Pelajar JapanGo" }, draftBio); editOpen = false }) { Text("Simpan", color = Pink) } },
            dismissButton = { TextButton(onClick = { editOpen = false }) { Text("Batal", color = Muted) } }
        )
    }
}

@Composable
private fun SettingsScreen(hasWallpaper: Boolean, onPick: () -> Unit, onReset: () -> Unit, onBack: () -> Unit) {
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Rounded.ArrowBack, null, tint = White) }
                Column {
                    Text("Pengaturan", color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("Atur tampilan aplikasi JapanGo", color = Muted, fontSize = 12.sp)
                }
            }
        }
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Wallpaper, null, tint = Pink)
                    Text("Latar belakang", color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 10.dp))
                }
                Text("Pilih gambar dari galeri ponsel untuk latar aplikasi. Gambar tetap tersimpan di perangkat.", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(12.dp))
                GlassButton(if (hasWallpaper) "Ganti wallpaper" else "Pilih wallpaper", onPick)
                if (hasWallpaper) TextButton(onClick = onReset) { Text("Gunakan latar bawaan", color = Pink) }
            }
        }
        item {
            GlassCard {
                Text("Tampilan", color = White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("Tema Liquid Glass gelap sedang aktif. Pengaturan warna dan efek dapat dikembangkan pada pembaruan berikutnya.", color = Muted, fontSize = 12.sp)
            }
        }
        item {
            GlassCard {
                Text("Penyimpanan", color = White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("Data profil dan progres disimpan di perangkat. Menghapus data aplikasi dapat menghapus progres.", color = Muted, fontSize = 12.sp)
            }
        }
        item { Text("JapanGo • Versi 0.4", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(8.dp)) }
    }
}

@Composable
private fun SplashScreen() {
    Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Color(0xFF171D36), Ink, Color(0xFF29172B)))), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(112.dp).clip(RoundedCornerShape(34.dp)).background(Color(0x337C8CFF)), contentAlignment = Alignment.Center) {
                AsyncImage(model = "file:///android_asset/images/japango_logo.webp", contentDescription = "Logo JapanGo",
                    modifier = Modifier.size(88.dp), contentScale = ContentScale.Fit)
            }
            Spacer(Modifier.height(20.dp))
            Text("JapanGo", color = White, fontSize = 34.sp, fontWeight = FontWeight.ExtraBold)
            Text("Perjalanan belajar bahasa Jepang", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(28.dp))
            CircularProgressIndicator(color = Accent, strokeWidth = 2.dp, modifier = Modifier.size(22.dp))
        }
    }
}

@Composable
private fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Panel,
        shape = RoundedCornerShape(23.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = .13f)),
        shadowElevation = 7.dp
    ) { Column(Modifier.padding(16.dp), content = content) }
}

@Composable
private fun GlassPill(content: @Composable () -> Unit) {
    Surface(color = PanelStrong, shape = CircleShape, border = BorderStroke(1.dp, Color.White.copy(alpha = .18f))) {
        Box(Modifier.padding(horizontal = 16.dp, vertical = 10.dp), contentAlignment = Alignment.Center) { content() }
    }
}

@Composable
private fun GlassButton(text: String, onClick: () -> Unit, enabled: Boolean = true) {
    Surface(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(17.dp)).clickable(enabled = enabled, onClick = onClick),
        color = if (enabled) Color(0xCC6578F5) else Panel,
        shape = RoundedCornerShape(17.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = .2f))
    ) {
        Text(text, color = White.copy(alpha = if (enabled) 1f else .45f), fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 15.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}

@Composable
private fun StatTile(title: String, value: String, icon: String, modifier: Modifier = Modifier) {
    GlassCard(modifier) {
        Text("$icon  $title", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Text(value, color = White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun SmallAction(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    GlassCard(modifier.clickable { onClick() }) {
        Icon(icon, contentDescription = null, tint = Pink, modifier = Modifier.size(25.dp))
        Spacer(Modifier.height(5.dp))
        Text(title, color = White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun SectionHeading(title: String, subtitle: String) {
    Column(Modifier.padding(bottom = 9.dp)) {
        Text(title, color = White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun PageTitle(title: String, subtitle: String) {
    Column(Modifier.padding(bottom = 7.dp)) {
        Text(title, color = White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 12.sp)
    }
}
