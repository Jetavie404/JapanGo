# JapanGo 🇯🇵

JapanGo adalah aplikasi Android belajar bahasa Jepang dengan desain dark Liquid Glass dan pendekatan offline-first. Tidak membutuhkan akun, backend, atau database online.

## Fitur versi 0.3

- Splash screen brand JapanGo dan transisi halaman yang halus.
- Bottom navigation Liquid Glass dengan menu Home, Learn, Practice, JLPT, Profile, dan Search.
- Materi pengantar Hiragana, Katakana, Vocabulary, Grammar, dan Kanji.
- Latihan pilihan ganda sederhana.
- Jalur pengenalan JLPT N5–N1.
- Profil lokal dengan foto, nama tampilan, dan deskripsi yang dapat diedit.
- Ringkasan level, XP, streak, jumlah penyelesaian belajar, dan hari belajar.
- Pengaturan wallpaper dari galeri perangkat dan opsi mengembalikan latar bawaan.
- Data profil dan progres disimpan lokal.

> Catatan cakupan: versi 0.3 adalah fondasi aplikasi dan belum berisi kurikulum lengkap JLPT. Materi kosakata, kanji, tata bahasa, audio pelafalan, listening, reading, latihan menulis, serta evaluasi bertingkat akan terus diperluas pada update berikutnya.

## Informasi aplikasi

| Item | Detail |
| --- | --- |
| Nama aplikasi | JapanGo |
| Versi | 0.3 |
| Application ID | `com.japango.app` |
| Minimum Android | Android 7.0 (API 24) |
| Target SDK | 35 |
| Bahasa | Kotlin |
| UI | Jetpack Compose |
| Penyimpanan | SharedPreferences dan URI media lokal |
| Backend / database online | Tidak ada |

## Download APK

APK dibuat melalui GitHub Actions pada setiap push ke branch `main`.

1. Buka tab Actions di repository.
2. Pilih workflow Android APK dengan status berhasil.
3. Buka workflow run terbaru.
4. Unduh artifact `JapanGo-v0.3`.

Nama file APK di artifact: `JapanGo-v0.3.apk`.

## Build dari source

Persyaratan:
- JDK 17
- Android SDK Platform 35
- Gradle 8.9

```bash
git clone https://github.com/Jetavie404/JapanGo.git
cd JapanGo
gradle --no-daemon assembleDebug
```

APK debug standar dihasilkan pada `app/build/outputs/apk/debug/app-debug.apk`.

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

- Tidak ada login dan registrasi.
- Tidak menggunakan server atau database online.
- Nama profil, bio, XP, streak, statistik belajar, dan pengaturan wallpaper disimpan di perangkat.
- Foto profil dan wallpaper dipilih melalui pemilih file Android.
- Menghapus data aplikasi atau uninstall dapat menghapus data lokal.

## Roadmap

- [ ] Seluruh 46 Hiragana dan Katakana, dakuten, handakuten, dan kombinasi.
- [ ] Audio pelafalan offline untuk karakter dan kosakata.
- [ ] Latihan menulis dan pengenalan bentuk karakter.
- [ ] Bank kosakata dan Kanji bertingkat JLPT N5–N1.
- [ ] Materi tata bahasa N5–N1 beserta contoh dan latihan.
- [ ] Listening dan reading dengan materi offline.
- [ ] Flashcards dengan pengulangan terjadwal.
- [ ] Riwayat belajar, achievement, dan statistik lebih lengkap.
- [ ] Backup dan restore progres lokal.

## Kontribusi

Bug report, saran, dan kontribusi dapat diajukan melalui GitHub Issues atau Pull Requests.

## Lisensi

Lisensi proyek belum ditetapkan. Pastikan izin penggunaan aset pihak ketiga sebelum mendistribusikannya kembali.
