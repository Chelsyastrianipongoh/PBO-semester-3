# SISTEM PEMESANAN TIKET WAHANA BERMAIN

## Deskripsi

Sistem Pemesanan Tiket Wahana Bermain merupakan program sederhana berbasis Java yang dibuat untuk membantu proses pemesanan tiket masuk taman bermain.



Program ini dirancang untuk menggambarkan proses pembelian tiket, mulai dari memasukkan data pelanggan, menentukan jumlah tiket berdasarkan kategori usia, memilih paket yang tersedia, hingga menghitung total biaya yang harus dibayarkan.



Program menyediakan dua pilihan paket, yaitu Reguler dan VIP, yang memiliki harga tiket serta fasilitas berbeda.

## Fitur Program

- **Pendataan Pelanggan:** Memasukkan dan menyimpan informasi nama pelanggan.
- **Pendataan Jumlah Tiket:** Memasukkan jumlah tiket dewasa, anak usia 5–15 tahun, dan anak di bawah 5 tahun.
- **Pilihan Paket:** Menyediakan dua jenis paket tiket, yaitu Reguler dan VIP.
- **Informasi Fasilitas:** Menampilkan fasilitas sesuai dengan paket yang dipilih pelanggan.
- **Perhitungan Harga Tiket:** Menghitung biaya tiket berdasarkan jumlah tiket dewasa dan anak usia 5–15 tahun.
- **Tiket Anak di Bawah 5 Tahun:** Tidak dikenakan biaya atau gratis.
- **Cetak Tiket:** Menampilkan informasi pemesanan, pilihan paket, jumlah tiket berdasarkan kategori usia, serta total pembayaran.

## Jenis Paket

| **Jenis Paket** | **Tiket Dewasa** | **Tiket Anak (5–15 Tahun)** |
| --------------- | ---------------- | --------------------------- |
| Reguler         | Rp150.000        | Rp100.000                   |
| VIP             | Rp200.000        | Rp150.000                   |

**Keterangan:** Tiket anak di bawah 5 tahun (usia 0–5 tahun) tidak dikenakan biaya untuk kedua jenis paket.

## Fasilitas Paket

**1. Paket Reguler**

- All akses wahana.
- Parade.

**2. Paket VIP**

- All akses wahana.
- Jalur cepat (Fast Track).
- VIP Lounge.
- Parade.

## Struktur Program

Program Sistem Pemesanan Tiket Wahana Bermain terdiri dari beberapa class yang memiliki fungsi masing-masing:

- **DataPaket:** Merupakan superclass yang menyimpan informasi paket dan harga tiket.
- **PaketReguler:** Merupakan subclass dari `DataPaket` yang mengatur harga serta fasilitas paket Reguler.
- **PaketVIP:** Merupakan subclass dari `DataPaket` yang mengatur harga serta fasilitas paket VIP.
- **Pelanggan:** Mengelola data pelanggan dan jumlah tiket berdasarkan kategori usia.
- **Transaksi:** Mengelola total pembayaran dari pemesanan tiket.
- **SistemPemesananTiketWahanaBermain:** Merupakan class utama yang menjalankan program, menerima input pelanggan, memproses pemilihan paket, menghitung pembayaran, dan menampilkan hasil pemesanan tiket.

## Alur Kerja Program

1. Pengguna memasukkan nama sebagai identitas pemesanan.
2. Pengguna memasukkan jumlah tiket dewasa.
3. Pengguna memasukkan jumlah tiket anak usia 5–15 tahun.
4. Pengguna memasukkan jumlah tiket anak di bawah 5 tahun.
5. Pengguna memilih jenis paket, yaitu Reguler atau VIP.
6. Program menampilkan fasilitas sesuai paket yang dipilih.
7. Program menghitung total harga tiket dewasa dan tiket anak usia 5–15 tahun.
8. Program menyimpan total pembayaran ke dalam data transaksi.
9. Program menampilkan hasil pemesanan melalui cetak tiket.

## Konsep OOP yang Diterapkan

Program Sistem Pemesanan Tiket Wahana Bermain dikembangkan dengan menerapkan materi pemrograman Java yang telah dipelajari dari pertemuan 1 sampai pertemuan 9, yaitu:

- **Tipe Data dan Variabel:** Digunakan untuk menyimpan data pelanggan, jumlah tiket, serta harga tiket sesuai dengan tipe data yang dibutuhkan.
- **Method dan Expression:** Menggunakan method `HitungTotal()` untuk menghitung biaya tiket berdasarkan harga dan jumlah tiket yang dipesan.
- **Control Statement:** Menggunakan `switch-case` untuk menentukan pilihan paket serta `if-else` untuk memeriksa pilihan paket yang dimasukkan pelanggan.
- **Encapsulation:** Menggunakan access modifier `private` pada atribut class serta method getter dan setter untuk mengatur akses dan perubahan data.
- **Memory Management:** Menerapkan penggunaan object, variabel referensi, dan pemanggilan method dalam program, seperti saat membuat object pelanggan, paket, dan transaksi.
- **Inheritance:** Menerapkan konsep Hierarchical Inheritance dengan class `DataPaket` sebagai superclass yang diwariskan kepada dua subclass, yaitu `PaketReguler` dan `PaketVIP`.

Melalui penerapan materi tersebut, program menjadi lebih terstruktur karena setiap class memiliki fungsi masing-masing dan dapat saling berhubungan untuk menjalankan proses pemesanan tiket.





