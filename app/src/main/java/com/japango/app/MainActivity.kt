package com.japango.app

import android.content.Context
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import java.time.LocalDate

private val Ink = Color(0xFF080B12)
private val Glass = Color(0xB8202938)
private val Accent = Color(0xFFFF5268)
private val Muted = Color(0xFF9AA8BC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 11, 18)
        window.navigationBarColor = android.graphics.Color.rgb(8, 11, 18)
        setContent { JapanGoApp(applicationContext) }
    }
}

@Composable
private fun JapanGoApp(context: Context) {
    val prefs = remember { context.getSharedPreferences("japango_local", Context.MODE_PRIVATE) }
    var selectedTab by remember { mutableStateOf("Home") }
    var wallpaper by remember { mutableStateOf(prefs.getString("wallpaper", null)) }
    var streak by remember { mutableIntStateOf(prefs.getInt("streak", 0)) }
    var xp by remember { mutableIntStateOf(prefs.getInt("xp", 0)) }
    var lastStudy by remember { mutableStateOf(prefs.getString("last_study", "") ?: "") }
    val wallpaperPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            runCatching { context.contentResolver.takePersistableUriPermission(it, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            wallpaper = it.toString()
            prefs.edit().putString("wallpaper", it.toString()).apply()
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Accent, background = Ink, surface = Glass,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Box(Modifier.fillMaxSize().background(Ink)) {
            if (wallpaper != null) {
                AsyncImage(model = wallpaper, contentDescription = "Wallpaper",
                    modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.68f)))
            } else {
                Box(Modifier.fillMaxSize().background(
                    Brush.linearGradient(listOf(Color(0xFF111B2B), Ink, Color(0xFF25121C)))
                ))
            }
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                when (selectedTab) {
                    "Home" -> HomeScreen(streak, xp, lastStudy) {
                        val today = LocalDate.now().toString()
                        if (lastStudy != today) {
                            val yesterday = LocalDate.now().minusDays(1).toString()
                            streak = if (lastStudy == yesterday) streak + 1 else 1
                            xp += 20
                            lastStudy = today
                            prefs.edit().putInt("streak", streak).putInt("xp", xp)
                                .putString("last_study", today).apply()
                        }
                    }
                    "Learn" -> LearnScreen()
                    "Practice" -> PracticeScreen()
                    "JLPT" -> JlptScreen()
                    else -> ProfileScreen(streak, xp, wallpaper != null,
                        onPick = { wallpaperPicker.launch(arrayOf("image/*")) },
                        onReset = {
                            wallpaper = null
                            prefs.edit().remove("wallpaper").apply()
                        })
                }
                Spacer(Modifier.weight(1f))
                NavigationBar(
                    containerColor = Color(0xCC111925),
                    tonalElevation = 0.dp,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(28.dp))
                ) {
                    listOf(
                        "Home" to Icons.Rounded.Home,
                        "Learn" to Icons.Rounded.MenuBook,
                        "Practice" to Icons.Rounded.FitnessCenter,
                        "JLPT" to Icons.Rounded.School,
                        "Profile" to Icons.Rounded.Person
                    ).forEach { (label, icon) ->
                        NavigationBarItem(
                            selected = selectedTab == label,
                            onClick = { selectedTab = label },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent,
                                selectedTextColor = Color.White,
                                indicatorColor = Color(0x44FF5268),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(streak: Int, xp: Int, lastStudy: String, onStudy: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth().weightlessPadding(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("こんにちは！", color = Muted, fontSize = 14.sp)
                    Text("Ready to learn?", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                }
                Surface(color = Glass, shape = CircleShape) {
                    Text("日", modifier = Modifier.padding(14.dp), color = Accent, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        item {
            GlassCard {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("DAILY STREAK", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                        Text("🔥  $streak days", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.Bold)
                        Text("Keep your Japanese journey alive", color = Muted, fontSize = 12.sp)
                    }
                    Text("日本", color = Accent, fontSize = 30.sp, fontWeight = FontWeight.Black)
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("TOTAL XP", "$xp", "✦", Modifier.weight(1f))
                StatCard("STUDY DAYS", "$streak", "📅", Modifier.weight(1f))
            }
        }
        item {
            GlassCard {
                Text("Today's learning", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Complete a short lesson to earn XP and continue your streak.", color = Muted, fontSize = 13.sp)
                Spacer(Modifier.height(14.dp))
                Button(onClick = onStudy, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Accent),
                    shape = RoundedCornerShape(16.dp)) {
                    Icon(Icons.Rounded.CheckCircle, null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (lastStudy == LocalDate.now().toString()) "Today's goal completed" else "Complete daily goal")
                }
            }
        }
        item {
            Text("Start learning", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickTile("あ", "Hiragana", Modifier.weight(1f))
                QuickTile("ア", "Katakana", Modifier.weight(1f))
                QuickTile("漢", "Kanji", Modifier.weight(1f))
            }
        }
        item {
            GlassCard {
                Text("Your journey starts here", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("Learn characters, build vocabulary, understand grammar, and prepare for JLPT N5–N1.", color = Muted, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun Modifier.weightlessPadding() = this

@Composable
private fun GlassCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        color = Glass,
        shape = RoundedCornerShape(24.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.10f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(18.dp), content = content)
    }
}

@Composable
private fun StatCard(title: String, value: String, symbol: String, modifier: Modifier = Modifier) {
    GlassCard {
        Text("$symbol  $title", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Text(value, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun QuickTile(character: String, label: String, modifier: Modifier = Modifier) {
    Surface(color = Glass, shape = RoundedCornerShape(20.dp), modifier = modifier) {
        Column(Modifier.padding(vertical = 17.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(character, color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun LearnScreen() {
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("Learn", "Build your Japanese foundation") }
        listOf("あ  Hiragana" to "46 basic characters and combinations",
            "ア  Katakana" to "Learn sounds used in foreign words",
            "漢  Kanji" to "Kanji pathways from N5 to N1",
            "語  Vocabulary" to "Useful words grouped by JLPT level",
            "文  Grammar" to "Understand Japanese sentence patterns").forEach { (title, desc) ->
            item { GlassCard { Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold); Text(desc, color = Muted, fontSize = 12.sp) } }
        }
    }
}

@Composable
private fun PracticeScreen() {
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("Practice", "Train a little every day") }
        listOf("Flashcards" to "Review vocabulary with spaced repetition",
            "Quick Quiz" to "Test your knowledge",
            "Listening" to "Train your Japanese listening",
            "Reading" to "Practice reading short passages",
            "Mistake Notebook" to "Review questions you missed").forEach { (title, desc) ->
            item { GlassCard { Text(title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold); Text(desc, color = Muted, fontSize = 12.sp) } }
        }
    }
}

@Composable
private fun JlptScreen() {
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageTitle("JLPT Path", "Choose your learning level") }
        listOf("N5" to "Beginner", "N4" to "Elementary", "N3" to "Intermediate", "N2" to "Upper intermediate", "N1" to "Advanced").forEach { (level, desc) ->
            item { GlassCard { Row(verticalAlignment = Alignment.CenterVertically) {
                Text(level, color = Accent, fontSize = 27.sp, fontWeight = FontWeight.Black, modifier = Modifier.width(64.dp))
                Column { Text(desc, color = Color.White, fontWeight = FontWeight.Bold); Text("Kanji • Vocabulary • Grammar • Reading", color = Muted, fontSize = 11.sp) }
            } } }
        }
    }
}

@Composable
private fun ProfileScreen(streak: Int, xp: Int, hasWallpaper: Boolean, onPick: () -> Unit, onReset: () -> Unit) {
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { PageTitle("Profile & appearance", "Your progress stays on this device") }
        item { GlassCard {
            Text("学習者", color = Accent, fontSize = 32.sp, fontWeight = FontWeight.Black)
            Text("JapanGo learner", color = Color.White, fontWeight = FontWeight.Bold)
            Text("$streak day streak  •  $xp XP", color = Muted, fontSize = 13.sp)
        } }
        item { GlassCard {
            Text("Custom background", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Choose an image from your gallery. Your choice is stored locally.", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(12.dp))
            Button(onClick = onPick, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                Icon(Icons.Rounded.Wallpaper, null); Spacer(Modifier.width(8.dp)); Text(if (hasWallpaper) "Change wallpaper" else "Choose wallpaper")
            }
            if (hasWallpaper) TextButton(onClick = onReset) { Text("Reset to default background", color = Muted) }
        } }
        item { GlassCard {
            Text("Offline by design", color = Color.White, fontWeight = FontWeight.Bold)
            Text("No account, no online database, and no server required. Learning data is stored on your phone.", color = Muted, fontSize = 12.sp)
        } }
    }
}

@Composable
private fun PageTitle(title: String, subtitle: String) {
    Column(Modifier.padding(bottom = 8.dp)) {
        Text(title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}
