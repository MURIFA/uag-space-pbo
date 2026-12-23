# UAG SPACE — Campus Room Reservation System

**UAG SPACE** adalah aplikasi desktop peminjaman ruangan kampus berbasis **Java (Java Swing)** dengan penyimpanan database **PostgreSQL (JDBC)** yang dirancang menggunakan prinsip **Object-Oriented Programming (OOP)**.

Proyek ini dibuat untuk memenuhi tugas Final Project mata kuliah **KKPR106 - Pemrograman Berorientasi Objek**.

---

## Latar Belakang & Permasalahan
Proses peminjaman ruangan kampus yang belum terintegrasi sering menimbulkan pencatatan ganda dan rawan bentrok jadwal. **UAG SPACE** hadir sebagai sistem reservasi terpusat untuk mempermudah pengecekan ketersediaan ruang, pengajuan peminjaman oleh mahasiswa, serta validasi dan manajemen ruangan oleh admin.

---

## Fitur Utama
1. **Login dan Registrasi** — Autentikasi akun berdasarkan peran (`MAHASISWA` dan `ADMIN`).
2. **Daftar Ruangan** — Menampilkan seluruh ruangan kampus beserta kapasitas dan fasilitasnya.
3. **Pencarian Ruangan** — Mencari ruangan berdasarkan nama, kode, atau gedung.
4. **Cek Ketersediaan Ruangan** — Memastikan ruangan tidak memiliki jadwal yang bentrok pada tanggal dan jam tertentu.
5. **Pengajuan Peminjaman** — Formulir peminjaman ruangan oleh pengguna.
6. **Riwayat Peminjaman** — Memantau status pengajuan (`PENDING`, `APPROVED`, `REJECTED`).
7. **Persetujuan Peminjaman** — Fitur khusus Admin untuk menyetujui atau menolak pengajuan.
8. **Manajemen Ruangan** — CRUD data ruangan kampus oleh Admin.

---

## Teknologi yang Digunakan
* **Bahasa Pemrograman:** Java (Maven)
* **Antarmuka (GUI):** Java Swing (Apache NetBeans)
* **Database:** PostgreSQL (pgAdmin 4)
* **Konektor Database:** PostgreSQL JDBC Driver
* **Version Control:** Git & GitHub

---

## Penerapan Konsep PBO (OOP)
* **Class & Object:** Entitas utama (`User`, `Ruangan`, `Peminjaman`).
* **Encapsulation:** Penggunaan atribut `private` dengan *getter*, *setter*, dan validasi input.
* **Inheritance & Polymorphism:** Pewarisan dari kelas `User` ke `Mahasiswa` dan `Admin` dengan *override* method sesuai peran.
* **Abstraction:** Penggunaan *Abstract Class* dan *Interface* (kontrak DAO).
* **Static, Final, & Enum:** Konfigurasi koneksi database (`static final`), serta `Enum` untuk `Role` dan `StatusPeminjaman`.

---

## Struktur Package
```text
src/main/java/com/uagspace/
├── config/      # Konfigurasi koneksi PostgreSQL via JDBC
├── model/       # Kelas entitas (POJO), pewarisan, dan Enum
├── dao/         # Data Access Object (query CRUD & cek bentrok jadwal)
└── view/        # Form GUI Java Swing (Login, Dashboard Mahasiswa & Admin)