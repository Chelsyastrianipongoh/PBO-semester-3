# Pertemuan 6 - Encapsulation

## Materi

Melanjutkan pembahasan mengenai Encapsulation dalam pemrograman Java, yaitu konsep untuk membatasi akses langsung terhadap atribut dalam sebuah class dengan menggunakan access modifier `private`. Untuk mengakses dan mengubah nilai atribut tersebut, digunakan method getter dan setter.

## Live Coding

### Implementasi Encapsulation pada Project Sistem Pemesanan Tiket Wahana Bermain

Pada pertemuan ini, saya mulai menerapkan konsep Encapsulation pada project Sistem Pemesanan Tiket Wahana Bermain. Penerapan dilakukan dengan membagi program menjadi tiga class yang memiliki fungsi masing-masing, yaitu class `DataPelanggan`, `DataPaket`, dan `DataTransaksi`.

Setiap class menggunakan access modifier `private` pada atributnya agar data tidak dapat diakses secara langsung dari class lain. Untuk mengambil dan mengubah nilai atribut tersebut, kami menggunakan method getter dan setter.

Pembagian class dilakukan sebagai berikut:

1. **Class DataPelanggan** digunakan untuk menyimpan data pelanggan, seperti nama pelanggan, jumlah tiket dewasa, anak dan juga anak di bawah umur.
2. **Class DataPaket** digunakan untuk menyimpan informasi paket tiket, seperti nama paket dan harga tiket berdasarkan kategori.
3. **Class DataTransaksi** digunakan untuk mengelola data transaksi pemesanan tiket, seperti jumlah tiket dan total pembayaran.

Dengan penerapan tersebut, program menjadi lebih terstruktur karena setiap class memiliki tanggung jawab masing-masing. Selain itu, penggunaan `private`, getter, dan setter membuat pengelolaan data menjadi lebih terkontrol sesuai dengan konsep Encapsulation.
