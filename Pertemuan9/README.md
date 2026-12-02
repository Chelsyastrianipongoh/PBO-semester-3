# Pertemuan 9 - Inheritance

## Materi

Melanjutkan pembahasan mengenai Inheritance dalam pemrograman Java, yaitu konsep pewarisan yang memungkinkan sebuah class mewarisi atribut dan method dari class lainnya. Pada pertemuan ini, materi Inheritance dipelajari dan diterapkan menggunakan jenis Hierarchical Inheritance, yaitu satu superclass yang memiliki lebih dari satu subclass.

## Live Coding

### Implementasi Inheritance pada Project Sistem Pemesanan Tiket Wahana Bermain

Pada pertemuan ini, saya melanjutkan pengembangan project Sistem Pemesanan Tiket Wahana Bermain dengan mengimplementasikan materi yang telah dipelajari dari pertemuan 1 sampai pertemuan 8. Dalam pengembangan ini, saya tidak hanya menerapkan konsep Inheritance, tetapi juga tetap menggunakan konsep Encapsulation dan Memory Management yang telah dipelajari sebelumnya.

Penerapan Inheritance dilakukan dengan menggunakan class `DataPaket` sebagai superclass yang menjadi induk dari dua class turunan, yaitu `PaketReguler` dan `PaketVIP`. Kedua class tersebut menggunakan keyword `extends` untuk mewarisi atribut dan method dari class `DataPaket`. Selain itu, masing-masing class turunan memiliki method `TampilkanFasilitas()` untuk menampilkan fasilitas sesuai dengan jenis paket yang dipilih.

Pada class `DataPaket`, informasi mengenai nama paket dan harga tiket disimpan menggunakan atribut `private`. Untuk mengakses data tersebut, digunakan method getter dan setter. Konsep Encapsulation juga diterapkan pada class `Pelanggan` dan `Transkasi` agar pengelolaan data pelanggan dan transaksi menjadi lebih terstruktur.

Selain itu, penerapan Memory Management dapat dilihat dari penggunaan object dan pemanggilan method dalam program. Contohnya, pembuatan object `Pelanggan`, `PaketReguler`, `PaketVIP`, dan `Transkasi`, serta pengiriman object sebagai parameter pada method `CetakTiket()`. Dengan demikian, program menggunakan variabel referensi untuk mengakses object dan mengelola data selama program dijalankan.

Program ini kemudian dikembangkan agar pengguna dapat memasukkan data pelanggan, menentukan jumlah tiket dewasa dan anak-anak, memilih paket Reguler atau VIP, melihat fasilitas paket, serta mengetahui total pembayaran. Setelah seluruh proses selesai, program akan menampilkan hasil pemesanan melalui bagian cetak tiket.

Melalui pengembangan ini, saya dapat menggabungkan materi pemrograman Java dari pertemuan sebelumnya ke dalam satu project yang lebih terstruktur.
