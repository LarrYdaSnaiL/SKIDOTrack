<div align="center">
  <img src="app/src/main/res/drawable/app_logo.png" alt="SKiDOTrack Logo" width="130" />

  <h1>SKiDOTrack</h1>
  <p><strong>Smart Kids Development Tracking System</strong></p>
  <p>Aplikasi Android pemantauan tumbuh kembang dan gizi anak (usia 0–5 tahun) berbasis standar WHO untuk membantu orang tua dan tenaga kesehatan mencegah stunting sejak dini.</p>

  <p>
    <img src="https://img.shields.io/badge/Platform-Android%20(SDK%2024%E2%80%9334)-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android" />
    <img src="https://img.shields.io/badge/Kotlin-2.3-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
    <img src="https://img.shields.io/badge/Backend-Express.js-000000?style=for-the-badge&logo=express&logoColor=white" alt="Express.js" />
    <img src="https://img.shields.io/badge/Database-PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
    <img src="https://img.shields.io/badge/HKI%20DJKI-000772852-8E7358?style=for-the-badge" alt="HKI DJKI 000772852" />
    <img src="https://img.shields.io/badge/License-All%20Rights%20Reserved-C62828?style=for-the-badge" alt="All Rights Reserved" />
  </p>
</div>

---

> [!IMPORTANT]
> **SKiDOTrack** adalah Aplikasi Pemantauan Gizi Anak yang dibuat oleh **Tim PKM-PM Universitas Sumatera Utara** dan ditargetkan kepada **Ibu-Ibu PKK di Kelurahan Limau Sundai, Binjai Barat, Kota Binjai, Sumatera Utara**.

## ✨ Fitur Utama

### 👩‍👧 Untuk Orang Tua (Bunda)
- **Grafik Tumbuh Kembang Standar WHO (Gaya Buku KIA / Posyandu)**
  - Perhitungan otomatis Z-Score pada 4 indikator utama: **Tinggi Menurut Umur (TB/U)**, **Berat Menurut Umur (BB/U)**, **Berat Menurut Tinggi (BB/TB)**, dan **IMT Menurut Umur (IMT/U)**.
  - Tampilan ringkasan **2×2** sehingga keempat status gizi langsung terlihat dalam sekali pandang, lengkap dengan **zona warna KIA** (*Zona Normal*, *Perlu Pantau*, *Konsultasi*), tooltip interaktif saat titik diketuk, delta pertumbuhan (`▲ Naik`), serta saran gizi dalam bahasa yang mudah dipahami.
- **Navigasi Ramah Ibu & Tema Adaptif**
  - Tema otomatis menyesuaikan konteks: **Broken White & Warm Brown** (Netral), **Calm Blue** (Anak Laki-Laki), dan **Calm Pink** (Anak Perempuan).
  - *Smart Auto-Open* langsung menuju profil anak terakhir, dilengkapi tombol **Ganti Anak** satu ketuk dan unggah foto opsional.
- **Edukasi Gizi & Resep Hemat (*Healthy Under Budget / HUB*)**
  - Panduan praktis pencegahan **Stunting**, **ASI Eksklusif**, **Syarat MPASI**, serta katalog bahan makanan bergizi terjangkau lengkap dengan tabel kandungan gizi dan video resep.
- **Forum Diskusi Komunitas**
  - Ruang tanya jawab antar orang tua dan tenaga kesehatan (terverifikasi) dengan pencarian topik, lampiran foto, balasan komentar, dan fitur simpan (*bookmark*).
- **Keamanan Akun & Lupa Kata Sandi**
  - Autentikasi berbasis JWT dan pemulihan kata sandi menggunakan **OTP 6 digit via email**.

### 🩺 Untuk Tenaga Kesehatan / Admin
- **Pemantauan Data Orang Tua & Anak:** Melihat daftar orang tua terdaftar, profil buah hati, grafik tumbuh kembang WHO, serta riwayat pengukuran secara *real-time*.
- **Manajemen Konten HUB:** Menambah, mengubah, dan menghapus bahan pangan bergizi, tabel nutrisi, dan daftar resep hemat.

---

## 🛠️ Tech Stack

| Layer | Teknologi |
| :--- | :--- |
| **Android App** | Kotlin, AndroidX, Material Components, ViewBinding, Coroutines |
| **Charts & Media** | MPAndroidChart (custom KIA-zoned `GrowthLineChart` & `GrowthMarkerView`), Glide, `TextureView` + `MediaPlayer` |
| **Networking** | Retrofit 2, OkHttp 4, Gson, JWT Bearer Authentication |
| **WHO Calculations** | Local WHO Child Growth Standards CSV reference tables (`0–5 tahun`) & ThreeTenABP |
| **Backend & DB** | Express.js (Node.js), PostgreSQL, Multer (media uploads), Nodemailer (SMTP OTP) |

---

## 📂 Project Structure

```text
SKIDOTrack/
├── app/
│   ├── build.gradle.kts                 # Konfigurasi modul, dependensi, dan API_BASE_URL
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/skidotrack/skidotrack/
│       │   ├── activities/              # Auth, onboarding, home, forum, edukasi, HUB, admin
│       │   ├── adapters/                # RecyclerView adapters (anak, ortu, riwayat, forum, HUB)
│       │   ├── datas/                   # Model data UI
│       │   ├── fragments/               # Beranda grafik, edukasi, forum, profil, daftar ortu
│       │   ├── functions/               # Kalkulator Z-Score WHO, umur, pembaca CSV, utilitas
│       │   ├── network/                 # Retrofit ApiService, DTO, mapper, SessionManager
│       │   └── ui/                      # AppTheme, AppNavigator, ChartUtils, GrowthLineChart, GrowthMarkerView
│       └── res/
│           ├── drawable/                # Ikon, ilustrasi edukasi, dan aset vektor
│           ├── font/                    # Font Poppins & SF Pro
│           ├── layout/                  # Layout activity, fragment, dialog, dan item list
│           ├── menu/                    # Bottom navigation menu (orang tua & admin)
│           ├── raw/                     # Tabel referensi CSV WHO dan video splash
│           └── values/                  # Palet warna, tema adaptif, dan strings
├── gradle/
│   └── libs.versions.toml               # Gradle version catalog
├── build.gradle.kts
└── settings.gradle.kts
```

---

## 👥 Tim PKM-PM Universitas Sumatera Utara

### Dosen Pendamping
- **Dewi Sartika Br. Ginting S.Kom, M.Kom**

### Anggota Tim

| Peran | Nama | Program Studi | Angkatan |
| :--- | :--- | :--- | :---: |
| **Ketua Tim** | Siti Nur Salsabila | Ilmu Komputer | 2023 |
| **Anggota** | Daffa Prawira Akbar | Ilmu Komputer | 2023 |
| **Anggota** | Dona Lorenza | Kesehatan Masyarakat | 2021 |
| **Anggota** | Rafi Fauzan Tsany Lubis | Ilmu Komputer | 2023 |
| **Anggota** | Tiara Bella Dwiyanti Sitepu | Ilmu Komputer | 2023 |

---

## 📜 Hak Kekayaan Intelektual (HKI) & Lisensi

Aplikasi **SKiDOTrack** telah terdaftar resmi sebagai **Hak Cipta Program Komputer** di Direktorat Jenderal Kekayaan Intelektual (DJKI), Kementerian Hukum dan Hak Asasi Manusia Republik Indonesia berdasarkan **UU No. 28 Tahun 2014 tentang Hak Cipta**.

| Keterangan | Detail |
| :--- | :--- |
| **Judul Ciptaan** | Aplikasi Mobile Berbasis Android Untuk Screening Dan Pencegahan Stunting |
| **Jenis Ciptaan** | Program Komputer |
| **Nomor Pencatatan** | `000772852` |
| **Nomor Permohonan** | `EC002024200414` (4 Oktober 2024) |
| **Pemegang Hak Cipta** | Lembaga Inovasi Penulisan Ilmiah dan Hak Kekayaan Intelektual - Universitas Sumatera Utara |
| **Masa Pelindungan** | 50 tahun sejak pengumuman pertama (4 Oktober 2024) |

> [!CAUTION]
> **All Rights Reserved.** Repositori ini dipublikasikan hanya untuk keperluan peninjauan dan evaluasi akademik. **Dilarang keras menyalin, memodifikasi, mendistribusikan, atau membuat karya turunan** dari sebagian maupun seluruh kode sumber tanpa izin tertulis dari Pemegang Hak Cipta. Lihat berkas [LICENSE](LICENSE) untuk ketentuan lengkap.
