# PRAKTIKUM 11 - EXCEPTION HANDLING 

## soal 1 - Tebak Output 

### Output Program 
PS D:\semester 3\PBO>  & 'c:\Users\HYPE AMD\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\HYPE AMD\AppData\Roaming\Code\User\workspaceStorage\9d7eef2e500ee2119fca086f993f296c\redhat.java\jdt_ws\PBO_4c825a92\bin' 'Pertemuan11.soal1' 
```text 
A
C
D
E
```
### Penjelasanya 
Baris "B" tidak ikut tercetak karena terjadi exception saat program mencoba mengakses indeks array yang berada di luar batas ukuran array. Ketika exception terjadi, program akan langsung menghentikan eksekusi perintah di dalam blok try dan berpindah ke blok catch untuk menangani kesalahan tersebut. Oleh karena itu, perintah untuk mencetak "B" dilewati. Setelah itu, program menjalankan blok finally yang mencetak "D", kemudian melanjutkan program dan mencetak "E".

## soal 2 - Identifikasi Jenis Exception
1. int hasil = 15 / 0;
   ```text 
   ArithmeticException
    ```
   Karena melakukan pembagian bilangan dengan nol.

2. String nama = null; System.out.println(nama.length());
    ```text 
    NullPointerException
    ```
    Karena memanggil method length() pada variabel yang bernilai null.

3. int nilai = Integer.parseInt("sepuluh");
    ```text 
    NumberFormatException
    ```
    Karena mencoba mengubah teks "sepuluh" menjadi integer, padahal teks tersebut bukan angka yang valid.

4. int[] data = {1, 2}; System.out.println(data[5]);
    ```text 
    ArrayIndexOutOfBoundsException
    ```
   Karena mencoba mengakses indeks array ke-5, padahal array hanya memiliki indeks 0 dan 1.


## Soal 3 — Cari dan Perbaiki Bug (Debugging)

### Code program yang salah
```text
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```
### Penjelasan 
Pada kode tersebut terdapat 2 kesalahan, yaitu **kesalahan urutan catch** dan **kesalahan penanganan input yang tidak valid.**

Pada kesalahan urutan catch, Exception merupakan superclass dari InputMismatchException, yang artinya Exception sudah bisa menangkap semua jenis exception yang termasuk turunannya, termasuk InputMismatchException. Oleh karena itu, ketika Java menemukan catch (Exception e) terlebih dahulu, bagian catch (InputMismatchException e) tidak akan pernah dijalankan.

Pada kesalahan penanganan input yang tidak valid, ketika pengguna memasukkan huruf, misalnya abc, Scanner tidak bisa mengubah input tersebut menjadi integer. Masalahnya, input abc masih tersimpan di dalam Scanner karena belum dibaca atau dibuang. Akibatnya, ketika perulangan while kembali ke awal, program akan membaca input abc yang sama dan menghasilkan exception lagi. Hal ini menyebabkan program terus mengalami error tanpa meminta input baru dari pengguna.

### Code program yang benar 
```text 
package Pertemuan11;

import java.util.Scanner;
import java.util.InputMismatchException;

public class soal3 {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();
            } catch (Exception e) { 
                System.out.println("Terjadi error lain.");
            }
    
        }
        sc.close();
    }
}
```

### Penjelasan 
Perbaikan dilakukan dengan mengubah urutan catch, yaitu meletakkan InputMismatchException terlebih dahulu sebelum Exception. Selain itu, ditambahkan sc.next() pada bagian catch (InputMismatchException e) untuk membuang input yang tidak valid agar program dapat meminta input baru dari pengguna.

### Output code yang benar 
PS D:\semester 3\PBO>  d:; cd 'd:\semester 3\PBO'; & 'c:\Users\HYPE AMD\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\HYPE AMD\AppData\Roaming\Code\User\workspaceStorage\9d7eef2e500ee2119fca086f993f296c\redhat.java\jdt_ws\PBO_4c825a92\bin' 'Pertemuan11.soal3' 
```text
Masukkan umur: tiga belas
Harus berupa angka!
Masukkan umur: Harus berupa angka!
Masukkan umur: 13
Umur: 13
```

## Soal 4 — Penggunaan throw dan throws

### Code Program 
```text
package Pertemuan11;

import java.io.EOFException;

public class soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
                throw new Exception("Jumlah penarikan harus lebih dari 0");
            }

        if (jumlah > saldo) {
                throw new Exception("Saldo tidak mencukupi");
            }

            System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
        }
    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Terjadi Exception: " + e.getMessage());
        }
    }
}
```

### Outputnya 
PS D:\semester 3\PBO>  & 'c:\Users\HYPE AMD\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\HYPE AMD\AppData\Roaming\Code\User\workspaceStorage\9d7eef2e500ee2119fca086f993f296c\redhat.java\jdt_ws\PBO_4c825a92\bin' 'Pertemuan11.soal4' 
```text
Terjadi Exception: Saldo tidak mencukupi
```
### Penjelasan 
Program ini menggunakan konsep throw dan throws untuk menangani exception pada proses penarikan saldo. Method tarikSaldo() memiliki parameter saldo dan jumlah untuk mengecek apakah penarikan dapat dilakukan. Jika jumlah penarikan kurang dari atau sama dengan 0 atau melebihi saldo yang tersedia, program akan melemparkan exception menggunakan throw. Sementara itu, throws Exception digunakan untuk menyatakan bahwa method dapat melemparkan exception.

Pada method main(), exception ditangkap menggunakan blok try-catch, kemudian pesan kesalahan ditampilkan dengan e.getMessage(). Jika tidak terjadi exception, program akan menampilkan pesan penarikan berhasil beserta sisa saldo.

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)

### Code Program 
```text 
package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Tidak dapat membagi dengan nol!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```
### Outputnya 
```text 
java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\HYPE AMD\AppData\Roaming\Code\User\workspaceStorage\9d7eef2e500ee2119fca086f993f296c\redhat.java\jdt_ws\PBO_4c825a92\bin' 'Pertemuan11.soal5' 
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak dapat membagi dengan nol!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 20
Masukkan bilangan b: 10
Hasil pembagian: 2
--- Proses pengecekan selesai ---
```
### Penjelsanya 
Program ini menggunakan while (true) untuk mengulang proses input sampai pembagian berhasil. Pengguna diminta memasukkan dua bilangan bulat melalui Scanner, kemudian program menghitung hasil pembagian menggunakan a / b. Jika input bukan angka, program akan menangkap InputMismatchException. Jika nilai b adalah 0, program akan menangkap ArithmeticException. Kedua exception tersebut ditangani menggunakan blok catch yang berbeda agar pesan kesalahannya sesuai.

Jika pembagian berhasil, hasilnya akan ditampilkan dan break digunakan untuk menghentikan perulangan. Sementara itu, blok finally akan selalu dijalankan pada setiap percobaan untuk menampilkan pesan "--- Proses pengecekan selesai ---".

        
   

