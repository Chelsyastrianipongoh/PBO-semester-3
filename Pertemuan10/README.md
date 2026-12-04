# Pertemuan 10 - Polimorfisme

## Materi

Mempelajari Polimorfisme (Polymorphism) dalam pemrograman Java, yaitu konsep yang memungkinkan sebuah object memiliki berbagai bentuk atau perilaku yang berbeda. Pada pertemuan ini, materi Polimorfisme dipelajari sebagai salah satu konsep dalam Object-Oriented Programming (OOP), khususnya melalui penggunaan method overriding pada class turunan.

Selain itu, dipelajari juga penggunaan access modifier `public`, `private`, dan `protected` untuk mengatur hak akses atribut dan method di dalam sebuah class.

## Live Coding

### Implementasi Polimorfisme pada Program Klasifikasi Hewan Berdasarkan Jenis Makanan

Pada pertemuan ini, saya diberikan tugas untuk membuat program sederhana yang menerapkan konsep Polimorfisme serta penggunaan access modifier `public`, `private`, dan `protected`. Dalam tugas ini, saya membuat program Klasifikasi Hewan Berdasarkan Jenis Makanan menggunakan bahasa pemrograman Java.

Penerapan Inheritance dilakukan dengan menggunakan class `animal` sebagai superclass yang menjadi induk dari tiga class turunan, yaitu `herbivora`, `karnivora`, dan `omnivora`. Ketiga class tersebut menggunakan keyword `extends` untuk mewarisi atribut dan method dari class `animal`.

Pada class `animal`, terdapat beberapa atribut dengan access modifier yang berbeda, yaitu atribut `nama` menggunakan `public`, atribut `umur` menggunakan `private`, dan atribut `warnaKulit` menggunakan `protected`. Untuk mengakses atribut `umur` yang bersifat private, digunakan method getter `getUmur()`.

Penerapan Polimorfisme dilakukan dengan menggunakan method `makan()` yang terdapat pada superclass `animal`. Method tersebut kemudian di-override pada masing-masing class turunan menggunakan anotasi `@Override`. Setiap class memiliki perilaku yang berbeda sesuai dengan jenis makanannya. Class `herbivora` menampilkan informasi hewan pemakan tumbuh-tumbuhan, class `karnivora` menampilkan informasi hewan pemakan daging, sedangkan class `omnivora` menampilkan informasi hewan pemakan tumbuhan dan daging.

Selain itu, penerapan Polimorfisme juga dapat dilihat pada class `mainanimal`, yaitu dengan menggunakan variabel bertipe `animal` untuk menampung object dari class `herbivora`, `karnivora`, dan `omnivora`. Object dibuat sesuai dengan pilihan jenis hewan yang dimasukkan oleh pengguna melalui menu program. Dengan demikian, pemanggilan method `makan()` dapat menghasilkan output yang berbeda sesuai dengan object yang digunakan.

Program ini kemudian dikembangkan agar pengguna dapat memilih jenis hewan, memasukkan nama hewan, umur, warna kulit, serta jenis makanan atau mangsa. Setelah seluruh data dimasukkan, program akan menampilkan informasi hewan beserta klasifikasi dan perilaku makannya.

Melalui pengerjaan tugas ini, saya dapat memahami penerapan Polimorfisme melalui method overriding, penggunaan inheritance untuk menghubungkan superclass dan subclass, serta perbedaan hak akses atribut menggunakan `public`, `private`, dan `protected` dalam pemrograman Java.
