# Pertemuan 5 - Encapsulation

## Materi

Pembahasan mengenai Encapsulation dalam pemrograman Java, yaitu konsep untuk membatasi akses langsung terhadap data dalam sebuah class sehingga data dapat dikelola dengan lebih terstruktur.

## Live Coding

### Pengembangan Project Sistem Pemesanan Tiket Wahana Bermain

Pada pertemuan ini, kami melakukan live coding dengan mengembangkan kembali project Sistem Pemesanan Tiket Wahana Bermain yang telah dibuat dan diimplementasikan berdasarkan materi pertemuan 1 sampai pertemuan 4. Dalam pengembangan ini, dosen memberikan tambahan fitur pada program, yaitu membagi kategori tiket anak menjadi dua kelompok usia.

Sebelumnya, kategori tiket hanya terdiri dari tiket dewasa dan tiket anak. Setelah dikembangkan, tiket anak dibagi menjadi dua kategori, yaitu anak di bawah 5 tahun (usia 0–5 tahun) dan anak usia 5–15 tahun.

Berikut beberapa penambahan kode pada program:

**1. Menambahkan Input Jumlah Tiket Anak di Bawah 5 Tahun**

Penambahan variabel `jumlahAnakdibawah` untuk menyimpan jumlah tiket anak di bawah usia 5 tahun yang dipesan oleh pelanggan.

```java
System.out.print("Masukan Jumlah tiket Anak di bawah (5 tahun) : ");
int jumlahAnakdibawah = input.nextInt();
```

**2. Menambahkan Harga Tiket Anak di Bawah 5 Tahun pada Switch Case**

Menambahkan variabel `hargatiketanakdibawah` untuk menyimpan harga tiket anak di bawah 5 tahun. Pada pilihan paket Reguler maupun VIP, harga tiket anak di bawah 5 tahun ditetapkan sebesar 0 atau gratis.

```java
double hargatiketanakdibawah = 0;

switch (paket) {
    case 1:
        namaPaket = "REGULER";
        hargatiketAnak = 100000;
        hargatiketDewasa = 150000;
        hargatiketanakdibawah = 0;
        break;

    case 2:
        namaPaket = "VIP";
        hargatiketAnak = 150000;
        hargatiketDewasa = 200000;
        hargatiketanakdibawah = 0;
        break;
}
```

**3. Menambahkan Jumlah Tiket Anak di Bawah 5 Tahun pada Output**

Bagian output diperbarui agar informasi jumlah tiket anak di bawah 5 tahun dapat ditampilkan pada hasil transaksi.

```java
System.out.println("Jumlah Tiket Anak dibawah 5 thn : " + jumlahAnakdibawah);
```

Dengan penambahan tersebut, program dapat menerima dan menampilkan jumlah tiket anak di bawah 5 tahun secara terpisah dari kategori tiket anak usia 5–15 tahun.
