# JapanGo 🇯🇵

JapanGo adalah aplikasi Android untuk belajar bahasa Jepang dengan pendekatan offline-first. Aplikasi dirancang agar materi dan progres belajar dapat digunakan tanpa akun, server, atau koneksi internet.

> Belajar bahasa Jepang, kapan saja dan di mana saja.

## Fitur versi 0.3

- **Home:** ringkasan streak, XP, dan pintasan materi.
- **Learn:** jalur belajar Hiragana, Katakana, Kanji, kosakata, dan tata bahasa.
- **Practice:** kerangka halaman latihan flashcards, kuis, listening, reading, dan catatan kesalahan.
- **JLPT Path:** jalur level N5 sampai N1.
- **Profile:** melihat progres dan mengatur tampilan.
- **Custom wallpaper:** memilih latar dari galeri perangkat.
- **Local progress:** streak dan XP disimpan secara lokal.

**Status pengembangan:** beberapa halaman belajar dan latihan masih berupa kerangka tampilan/navigasi. Materi interaktif, audio, kuis, evaluasi, dan achievement akan ditambahkan secara bertahap.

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
| Penyimpanan progres | SharedPreferences |
| Backend / database online | Tidak ada |

## Download APK

Build APK otomatis dijalankan oleh GitHub Actions setiap ada push ke branch `main`.

1. Buka tab **Actions** di repository.
2. Pilih workflow **Android APK** dengan status berhasil.
3. Buka workflow run terbaru.
4. Unduh artifact **JapanGo-v0.3** pada bagian Artifacts.

Nama file APK: `JapanGo-v0.3.apk`.

## Build dari source

### Persyaratan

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

Hasil build standar tersedia di:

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

## Privasi dan penyimpanan

- Tidak ada login atau registrasi.
- Tidak ada backend maupun database online.
- Progres belajar disimpan pada perangkat.
- Wallpaper berasal dari gambar yang dipilih pengguna.
- Menghapus data aplikasi atau uninstall dapat menghapus progres lokal.

## Roadmap

- [ ] Materi Hiragana dan Katakana interaktif.
- [ ] Latihan menulis dan pengenalan karakter.
- [ ] Kosakata dan Kanji berdasarkan JLPT.
- [ ] Materi tata bahasa dengan contoh kalimat.
- [ ] Flashcards dan pengulangan terjadwal.
- [ ] Kuis dengan penilaian dan pembahasan.
- [ ] Listening dengan audio lokal.
- [ ] Reading dan pemahaman bacaan.
- [ ] Statistik belajar yang lebih lengkap.
- [ ] Achievement dan sistem level.

## Kontribusi

Bug report, saran, dan kontribusi dapat dikirim melalui GitHub Issues atau Pull Requests.

## Lisensi

Lisensi proyek belum ditetapkan. Pastikan izin penggunaan aset pihak ketiga sebelum mendistribusikannya kembali.
