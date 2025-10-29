Tentu, ini adalah *README* untuk program Java `HitungUmurApp` Anda.

## 📄 README: HitungUmurApp

### 💡 Deskripsi Proyek

**HitungUmurApp** adalah aplikasi konsol sederhana berbasis Java yang berfungsi untuk menghitung **umur seseorang** secara akurat berdasarkan tanggal lahir yang diinputkan pengguna. Program ini menghitung usia dalam satuan **tahun, bulan, dan hari**. Selain itu, program ini juga dilengkapi fitur untuk memprediksi **sisa hari** menuju ulang tahun berikutnya.

-----

### ✨ Fitur Utama

* **Perhitungan Umur Akurat:** Menghitung usia lengkap dalam tahun, bulan, dan hari.
* **Prediksi Ulang Tahun:** Menampilkan jumlah hari tersisa hingga ulang tahun berikutnya.
* **Loop Berulang:** Memungkinkan pengguna untuk melakukan perhitungan usia berkali-kali tanpa harus menjalankan ulang program.

-----

### 💻 Teknologi yang Digunakan

* **Bahasa Pemrograman:** Java
* **API:** `java.time.LocalDate` (untuk manipulasi tanggal) dan `java.util.Scanner` (untuk input pengguna).

-----

### 🚀 Cara Menjalankan Program

#### Prasyarat

Pastikan Anda telah menginstal **Java Development Kit (JDK)** di sistem Anda.

#### Kompilasi dan Eksekusi

1.  **Simpan Kode:** Simpan kode program di atas dalam sebuah berkas bernama `HitungUmurApp.java`.
2.  **Buka Terminal/Command Prompt:** Navigasi ke direktori tempat Anda menyimpan berkas tersebut.
3.  **Kompilasi:** Gunakan perintah `javac` untuk mengompilasi berkas sumber:
    ```bash
    javac HitungUmurApp.java
    ```
4.  **Jalankan:** Gunakan perintah `java` untuk menjalankan program:
    ```bash
    java HitungUmurApp
    ```

#### Interaksi dengan Program

1.  Program akan meminta Anda untuk memasukkan **nama**.
2.  Selanjutnya, masukkan **tahun lahir, bulan lahir (1-12), dan hari lahir (1-31)**.
3.  Program akan menampilkan usia Anda dan sisa hari menuju ulang tahun berikutnya.
4.  Di akhir, Anda akan ditanya **"Apakah ingin menghitung lagi? (y/n)"**. Ketik `y` untuk mengulang atau `n` untuk keluar dari program.

-----

### 📝 Contoh Penggunaan

```
=== PROGRAM MENGHITUNG UMUR SESEORANG ===
Masukkan nama: Budi
Masukkan tahun lahir: 1995
Masukkan bulan lahir (1-12): 10
Masukkan hari lahir (1-31): 29

Halo, Budi!
Umur kamu sekarang: 30 tahun, 0 bulan, dan 0 hari.
Ulang tahun kamu berikutnya dalam 365 hari.

Apakah ingin menghitung lagi? (y/n): n

Terima kasih sudah menggunakan program ini!
```

-----

### 🛠️ Catatan Implementasi

Perhitungan umur menggunakan logika sederhana untuk penyesuaian hari dan bulan (jika hasilnya negatif), dengan asumsi 1 bulan $\approx$ 30 hari dalam penyesuaian hari. Perhitungan sisa hari menuju ulang tahun berikutnya dilakukan secara lebih akurat menggunakan `java.time.temporal.ChronoUnit.DAYS.between`.

-----

### 🤝 Kontribusi

Jika Anda menemukan *bug* atau memiliki saran untuk perbaikan, silakan modifikasi kode tersebut sesuai kebutuhan Anda.

-----

### ✒️ Penulis

**(Nama Anda/Pembuat Program)**