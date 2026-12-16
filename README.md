# JapanGo 🇯🇵

JapanGo adalah aplikasi Android untuk belajar bahasa Jepang dengan antarmuka dark Liquid Glass. Aplikasi dirancang offline-first: tanpa akun, backend, atau database online.

> Belajar bahasa Jepang, kapan saja dan di mana saja.

## Fitur versi 0.3

- **Liquid Glass UI:** kartu transparan, border halus, dan navigasi bawah berbentuk pill seperti referensi desain.
- **Home:** ringkasan XP, streak harian, dan pintasan belajar.
- **Learn:** materi dasar Hiragana, Katakana, kosakata, tata bahasa, dan pengenalan Kanji.
- **Character chart:** tabel karakter Hiragana dan Katakana dasar beserta cara bacanya.
- **Practice:** kuis pilihan ganda sederhana untuk latihan membaca karakter dan kosakata.
- **JLPT Path:** pilihan jalur N5 sampai N1.
- **Search:** pencarian kategori materi belajar.
- **Profile & Settings:** memilih wallpaper dari galeri atau mengembalikan latar default.
- **Local progress:** XP, streak, dan wallpaper disimpan di perangkat.

**Catatan:** versi 0.3 merupakan fondasi pembelajaran. Materi Kanji, grammar, dan kosakata masih berupa contoh pengantar; belum merupakan kurikulum lengkap JLPT. Audio, latihan menulis, listening, reading, flashcards adaptif, dan achievement lanjutan masih dalam roadmap.

## Informasi aplikasi

| Item | Detail |
| --- | --- |
| Nama | JapanGo |
| Versi | 0.3 |
| Application ID | `com.japango.app` |
| Minimum Android | Android 7.0 (API 24) |
| Target SDK | 35 |
| Bahasa | Kotlin |
| UI | Jetpack Compose |
| Penyimpanan | SharedPreferences dan URI wallpaper lokal |
| Backend / database online | Tidak ada |

## Download APK

APK dibangun otomatis melalui GitHub Actions setiap ada push ke branch `main`.

1. Buka tab **Actions** di repository.
2. Pilih workflow **Android APK** yang berhasil.
3. Buka workflow run terbaru.
4. Unduh artifact **JapanGo-v0.3** pada bagian Artifacts.

Nama file artifact: `JapanGo-v0.3.apk`.

## Build dari source

Persyaratan:
- JDK 17
- Android SDK Platform 35
- Gradle 8.9

Clone repository:

```bash
git clone https://github.com/Jetavie404/JapanGo.git
cd JapanGo
```

Build APK debug:

```bash
gradle --no-daemon assembleDebug
```

APK standar tersedia di:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Struktur proyek

```
JapanGo/
├── .github/workflows/android.yml
├── app/
│   ├── src/main/
│   │   ├── assets/
│   │   ├── java/com/japango/app/
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Privasi & penyimpanan

- Tidak memerlukan login atau registrasi.
- Tidak menggunakan backend atau database online.
- XP dan streak disimpan di penyimpanan lokal aplikasi.
- Wallpaper dipilih melalui pemilih dokumen Android dan disimpan sebagai URI lokal.
- Menghapus data aplikasi atau uninstall dapat menghapus progres lokal.

## Roadmap

- [ ] Kurikulum Hiragana dan Katakana lengkap dengan dakuten, handakuten, dan kombinasi.
- [ ] Audio pelafalan offline.
- [ ] Latihan menulis karakter.
- [ ] Vocabulary dan Kanji bertingkat JLPT dengan contoh.
- [ ] Grammar N5–N1 yang terstruktur.
- [ ] Kuis dengan skor, pembahasan, dan bank soal.
- [ ] Flashcards dengan pengulangan terjadwal.
- [ ] Listening dan reading dengan materi offline.
- [ ] Achievement, level, dan statistik belajar.
- [ ] Backup dan restore progres lokal.

## Kontribusi

Saran, laporan bug, dan kontribusi dapat diajukan melalui GitHub Issues atau Pull Requests.

## Lisensi

Lisensi proyek belum ditetapkan. Pastikan izin penggunaan aset pihak ketiga sebelum mendistribusikannya kembali.
