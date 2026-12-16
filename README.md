# JapanGo 🇯🇵

JapanGo adalah aplikasi Android untuk belajar bahasa Jepang dengan desain dark Liquid Glass dan pendekatan offline-first. Setelah APK terpasang, materi belajar tersedia di dalam aplikasi tanpa koneksi internet, login, backend, atau database online.

## Versi 0.5

### Kurikulum JLPT N5–N1
- Bank Kanji, kosakata, dan grammar untuk lima level.
- Detail Kanji: arti, On-yomi, Kun-yomi, jumlah coretan, dan contoh gabungan kata.
- Kosakata: tulisan Jepang, bacaan, romaji, dan arti.
- Grammar: pola, penjelasan, bentuk penggunaan, dan contoh.
- Pencarian materi dan filter level/kategori.
- Kamus arti bahasa Indonesia diperluas dengan pencocokan beberapa variasi definisi dan penghilangan arti yang berulang.
- Kuis acak yang mengambil pertanyaan dari bank Kanji dan kosakata level terpilih.
- Daily quest: tiga misi dipilih secara acak setiap hari.

### Aplikasi
- Splash screen dan transisi halaman.
- Bottom navigation Liquid Glass dengan label bahasa Indonesia.
- Tipografi kustom Nunito yang dibundel agar tetap tersedia secara offline.
- Logo JapanGo digunakan pada splash screen dan area identitas aplikasi.
- Profil lokal dengan foto, nama, bio, XP, level, streak, dan statistik.
- Wallpaper dari galeri perangkat.
- Data profil dan progres tersimpan secara lokal.

## Cakupan data JLPT

JLPT tidak menerbitkan daftar resmi Kanji, kosakata, dan grammar per level setelah revisi 2010. Karena itu, angka target belajar yang sering dikutip hanyalah estimasi, bukan kuota resmi ujian. Penjelasan resmi tersedia di [FAQ JLPT](https://www.jlpt.jp/e/faq/).

Dataset OpenJLPT yang dibundel pada build ini memuat jumlah berikut per level (bukan jumlah kumulatif):

| Level | Kanji | Kosakata | Grammar |
| --- | ---: | ---: | ---: |
| N5 | 84 | 674 | 81 |
| N4 | 169 | 630 | 98 |
| N3 | 387 | 1.659 | 101 |
| N2 | 398 | 1.778 | 123 |
| N1 | 1.345 | 3.070 | 123 |
| **Total entri level** | **2.383** | **7.811** | **526** |

Satu karakter atau kata dapat muncul sebagai entri pada level yang berbeda sesuai pengelompokan dataset. Jumlah tersebut adalah hitungan dataset OpenJLPT, bukan jumlah resmi yang ditetapkan penyelenggara JLPT.

## Font dan lisensi

Antarmuka menggunakan **Nunito** dari Google Fonts, berlisensi SIL Open Font License 1.1. Salinan lisensi disertakan di `app/src/main/assets/fonts/OFL-Nunito.txt`.

## Sumber data dan lisensi

Materi JLPT berasal dari **OpenJLPT**: [evanclan/OpenJLPT](https://github.com/evanclan/OpenJLPT), berlisensi **Creative Commons Attribution-ShareAlike 4.0 International (CC BY-SA 4.0)**. Dataset ini merupakan karya turunan yang menggabungkan sumber seperti Jonathan Waller's JLPT resources, JMdict, KANJIDIC2, dan Tatoeba. File NOTICE dan LICENSE dari sumber disertakan di dalam APK pada `assets/jlpt/`.

JapanGo bukan produk resmi JLPT dan tidak berafiliasi dengan penyelenggara JLPT. Jika dataset dimodifikasi atau didistribusikan ulang, ketentuan atribusi dan ShareAlike dari lisensinya harus dipatuhi.

## Informasi aplikasi

| Item | Detail |
| --- | --- |
| Nama | JapanGo |
| Versi | 0.5 |
| Application ID | `com.japango.app` |
| Minimum Android | Android 7.0 (API 24) |
| Target SDK | 35 |
| Bahasa | Kotlin |
| UI | Jetpack Compose |
| Data belajar | JSON yang dibundel ke APK |
| Penyimpanan progres | SharedPreferences lokal |
| Backend / database online | Tidak ada |

## Download APK

APK dibangun melalui GitHub Actions pada setiap push ke branch `main`.

1. Buka tab Actions di repository.
2. Pilih workflow Android APK yang berhasil.
3. Buka workflow run terbaru.
4. Unduh artifact `JapanGo-debug-apk`.

## Build dari source

Persyaratan: JDK 17, Android SDK Platform 35, dan Gradle 8.9.

```bash
git clone https://github.com/Jetavie404/JapanGo.git
cd JapanGo
gradle --no-daemon assembleDebug
```

Workflow GitHub Actions mengunduh dataset OpenJLPT saat proses build, lalu mengemas JSON sebagai assets aplikasi. APK yang sudah terpasang tidak mengambil materi dari internet.

## Privasi

- Tidak ada login atau registrasi.
- Tidak ada backend atau database online.
- Materi belajar tersedia offline di APK.
- XP, streak, statistik, profil, dan pengaturan wallpaper disimpan di perangkat.
- Menghapus data aplikasi atau uninstall dapat menghapus progres lokal.

## Pengembangan berikutnya

- [ ] Sistem pengulangan terjadwal (spaced repetition).
- [ ] Progress tracking per item dan sinkronisasi lokal antarsesi.
- [ ] Quest dengan validasi penyelesaian dan hadiah yang tercatat.
- [ ] Achievement, kalender streak, dan statistik lebih lengkap.
- [ ] Audio pelafalan offline dan latihan listening.
- [ ] Latihan menulis Kanji dan Kana.
- [ ] Reading passage bertingkat dan latihan pemahaman.
- [ ] Pengaturan ukuran teks, daily goal, dan tema.
- [ ] Backup dan restore progres lokal.

## Kontribusi

Bug report, saran, dan kontribusi dapat diajukan melalui GitHub Issues atau Pull Requests.
