# Sistem Parkir & Kendaraan Kampus

## 👥 Identitas Kelompok

**Kelas:** A | **Kelompok:** 5 | **Prodi:** Sistem Informasi, Universitas Galuh Ciamis

| Anggota | NIM | Nama | Akun GitHub | Peran |
|---|---|---|---|---|
| 1 | [NIM] | Gustian [nama lengkap] | [gustianf](https://github.com/gustianf) | Arsitek DB & Auth |
| 2 | [NIM] | [Nama] | [tautan] | Navigasi & Master |
| 3 | [NIM] | [Nama] | [tautan] | Transaksi & JOIN |
| 4 | [NIM] | [Nama] | [tautan] | Pencarian & Validasi |
| 5 | [NIM] | [Nama] | [tautan] | Laporan & QA |

## 📝 Deskripsi Aplikasi

Aplikasi desktop berbasis Java dan MySQL untuk mengelola jenis kendaraan beserta tarif dan zona, mendata kendaraan masuk-keluar, mencari plat nomor, dan menyusun rekap harian di lingkungan kampus.

## 🗄️ Struktur Database & ERD

**Nama database:** `db_parkir_si`

### Tabel

| Tabel | Jenis | Keterangan |
|---|---|---|
| `tb_users` | Master | Data petugas dan login (`id_user`, `username`, `password`, `nama_lengkap`) |
| `tb_jenis_kendaraan` | Master | Data jenis kendaraan, zona, dan tarif |
| `tb_parkir` | Transaksional (FK) | Data parkir, terhubung ke `tb_jenis_kendaraan` dan `tb_users` |

### Entity Relationship Diagram (ERD)

```mermaid
erDiagram
    TB_USERS {
        int id_user PK
        string username
        string password
        string nama_lengkap
    }

    TB_JENIS_KENDARAAN {
        int id_jenis PK
        string nama_jenis
        string zona
        int tarif
    }

    TB_PARKIR {
        int id_parkir PK
        int id_jenis FK
        int id_user FK
        string plat_nomor
        datetime waktu_masuk
        datetime waktu_keluar
        int biaya
        string status
    }

    TB_JENIS_KENDARAAN ||--o{ TB_PARKIR : "dipakai pada"
    TB_USERS |o--o{ TB_PARKIR : "mencatat"
```

File SQL lengkap ada di folder [`database/`](database/).

## ⚙️ Cara Menjalankan Project

### Kebutuhan (Prerequisites)

- Apache NetBeans 25 dan JDK
- Laragon (MySQL dan phpMyAdmin)
- MySQL Connector/J (tersedia di folder `lib/`)

### Langkah-langkah

1. Clone repositori ini.
2. Jalankan Laragon, lalu klik **Start All**.
3. Di phpMyAdmin, pilih **Import** lalu file `database/db_parkir_si.sql`.
4. Buka proyek di NetBeans, lalu pastikan MySQL Connector ada di **Libraries**.
5. Jalankan `view/FormLogin.java` (Shift+F6).
6. Masuk dengan username `admin` dan password `admin123`.

## 📸 Screenshot Aplikasi

### Form Login
![Form Login](docs/screenshots/login.png)

### Form Utama
![Form Utama](docs/screenshots/dashboard.png)

### Form Master
![Form Master](docs/screenshots/master.png)

### Form Transaksi
![Form Transaksi](docs/screenshots/transaksi.png)

### Hasil Ekspor CSV & PDF
![Ekspor CSV](docs/screenshots/ekspor-csv.png)
![Ekspor PDF](docs/screenshots/ekspor-pdf.png)

## 📁 Struktur Folder Project

```
praktikum-pbo-si25a-kel5/
├── database/    # file SQL
├── docs/        # laporan dan screenshot
├── lib/         # MySQL Connector
├── nbproject/   # konfigurasi NetBeans
├── src/
│   ├── config/  # KoneksiDB
│   ├── model/   # UserSession
│   ├── dao/     # AuthDAO
│   └── view/    # FormLogin, FormUtama
├── build.xml
└── README.md
```

## 📄 Laporan

Laporan lengkap: [Laporan_Kelompok5.pdf](docs/Laporan_Kelompok5.pdf)

### Ringkasan Kode Inti

| Anggota | Kode Inti |
|---|---|
| 1 | `KoneksiDB` (koneksi), `AuthDAO` (login SHA-256), `UserSession`, `FormLogin` |
| 2 | [diisi] |
| 3 | [diisi] |
| 4 | [diisi] |
| 5 | [diisi] |

### Riwayat Commit

[Lihat riwayat commit](https://github.com/gustianf/praktikum-pbo-si25a-kel5/commits/main)

![Riwayat Commit](docs/screenshots/commit-history.png)
