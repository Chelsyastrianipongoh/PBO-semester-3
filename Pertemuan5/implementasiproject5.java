package Pertemuan5;

import java.util.Scanner;

public class implementasiproject5 {
    public static double hitungtotal (double harga, int jumlah) {
            return jumlah * harga;
    }
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Nama Pelanggan           : ");
        String namaPelanggan = input.nextLine();

        System.out.print("Masukan Jumlah tiket Dewasa        : ");
        int jumlahDewasa = input.nextInt();
        System.out.print("Masukan Jumlah tiket Anak (5-15 tahun)      : ");
        int jumlahAnak = input.nextInt();

        System.out.print("Masukan Jumlah tiket Anak di bawah (5 tahun)      : ");
        int jumlahAnakdibawah = input.nextInt();

        System.out.println(" ==== \nPILIH PAKET TIKET ====");
        System.out.println("1.REGULER \n2.VIP");
        System.out.print("Masukan Pilihan Paket           : ");
        int paket = input.nextInt();

        String namaPaket = "";
        double hargatiketAnak = 0;
        double hargatiketDewasa = 0;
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

            default:
                namaPaket = "TIDAK TERSEDIA";
                break;
        }

        if(paket == 1 || paket == 2) {
            double totalAnak = hitungtotal(hargatiketAnak, jumlahAnak);
            double totalDewasa = hitungtotal(hargatiketDewasa, jumlahDewasa);
            double totalHarga = totalAnak + totalDewasa;
           

            System.out.println("\n==== PEMBELIAN TIKET TAMAN BERMAIN ====");
            System.out.println("Nama pelanggan                              : " + namaPelanggan);
            System.out.println("paket yang di pilih                         : " + namaPaket);
            System.out.println("Jumlah Tiket Anak                           : " + jumlahAnak);
<<<<<<< HEAD
            System.out.println("Jumlah Tiket Anak dibawah 5 thn             : " + jumlahAnakdiBawah);
=======
            System.out.println("Jumlah Tiket Anak dibawah 5 thn             : " + jumlahAnakdibawah);
>>>>>>> d6e5e3d (Update)
            System.out.println("Jumlah Tiket Dewasa                         : " + jumlahDewasa);
            System.out.println("Total Harga                             : Rp" + totalHarga);
        } else {
            System.out.print("TIDAK TERSEDIA, TRANSAKSI DI BATALKAN");
        }
        input.close();
    }
    
}



