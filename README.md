# HN Tiket

Aplikasi Android untuk pemesanan tiket film dan event di Indonesia. Dibangun menggunakan Kotlin, SQLite, dan Material Design.

## Fitur

- **Landing Page**: Halaman pembuka aplikasi.
- **Register & Login**: Daftar dan masuk menggunakan nomor telepon dan password.
- **Home**: Lihat daftar film dan event yang sedang berlangsung.
- **Detail Movie/Event**: Lihat detail film/event, termasuk gambar, deskripsi, dan harga tiket.
- **Booking Ticket**: Pesan tiket dengan mengisi nama dan nomor telepon, pilih metode pembayaran.
- **Profile**: Lihat profil user dan daftar tiket yang sudah dibeli, bisa hapus tiket.
- **Logout**: Keluar dari aplikasi dan hapus sesi user.

## Struktur Database

- **User**: Disimpan di `users.db` (SQLite)
  - Kolom: id, fullname, phone, password
- **Ticket**: Disimpan di `tickets.db` (SQLite)
  - Kolom: id, name, phone, title, created_at

## Instalasi & Build

1. Clone repo ini.
2. Buka di Android Studio / VS Code.
3. Sync Gradle dan build project.
4. Jalankan di emulator atau perangkat Android (minSdk 24).

## Struktur Folder

- `app/src/main/java/com/example/hntiket/` : Source code utama (Activity, Adapter, Database Helper, Model)
- `app/src/main/res/layout/` : Layout XML untuk UI
- `app/src/main/res/drawable/` : Asset gambar dan shape
- `app/src/main/res/values/` : Resource values (color, string, theme)
- `app/src/main/AndroidManifest.xml` : Konfigurasi manifest aplikasi

## Library & Tools

- Kotlin
- AndroidX
- Material Components
- SQLite (manual, tanpa Room)
- Gradle

## Cara Penggunaan

1. Buka aplikasi, mulai dari Landing Page.
2. Register akun baru, lalu login.
3. Jelajahi film/event, klik untuk detail.
4. Pesan tiket, isi data, pilih metode pembayaran.
5. Lihat tiket di halaman Profile.
6. Logout jika selesai.

## Kontributor

- Muhammad Habil Aswad
- Muhammad Nabil Maulana

---

**Catatan:**  
Aplikasi ini menggunakan database lokal (SQLite), sehingga data user dan tiket hanya tersimpan di perangkat.
