package Pertemuan06;

import java.util.Scanner;

public class SistemTiketTamanBermain {
     public static int hitungTotal( int harga, int jumlah) {
        return jumlah * harga ;
    }
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        DataPelanggan data = new DataPelanggan();
        DataPaket paketData = new DataPaket();
        DataTransaksi transaksi = new DataTransaksi();

        System.out.print("Masukan nama pelanggan      : ");
        String namaPelanggan = input.nextLine();
        data.setNamaPelanggan(namaPelanggan);

        System.out.print("masukan Jumlah Tiket Dewasa : ");
        int tiketDewasa = input.nextInt();
        data.setTiketDewasa(tiketDewasa);

        System.out.print("Masukan Jumlah Tiket Anak(5- 15 tahun)   : ");
        int tiketAnak = input.nextInt();
        data.setTiketAnak(tiketAnak);
        System.out.print("Masukan jumlah Tiket Anak  di bawah (5 tahun)   : ");
        int tiketanakDibawah = input.nextInt();
        data.setTiketAnakDiBawah(tiketAnak);

        System.out.println("\n==== PILIHAN PAKET ====");
        System.out.println("1.REGULER \n2. VIP ");
        System.out.print("Pilihan paket              : ");
        int paket = input.nextInt();

        switch (paket) {
            case 1: 
            paketData.setNamaPaket("REGULER");
            paketData.setHargaTiketAnak(100000);
            paketData.setHargaTiketDewasa(150000);
            paketData.setHargaTiketAnakDiBawah(0);

            case 2: 
            paketData.setNamaPaket("VIP");
            paketData.setHargaTiketAnak(150000);
            paketData.setHargaTiketDewasa(200000);
            paketData.setHargaTiketAnakDiBawah(0);
            break;

            default:
            break;
        }

        if( paket == 1 || paket == 2) {
        int totalHargaAnak = hitungTotal(
           paketData.getHargaTiketAnak(), tiketAnak
        );

        int totalhargaDewasa = hitungTotal (
            paketData.getHargaTiketDewasa(), tiketDewasa
        );

        int totalBayar = totalHargaAnak + totalhargaDewasa;
        transaksi.setTotalBayar(totalBayar);

        System.out.println("\n==== TIKET TAMAN BERMAIN ====");
        System.out.println("Nama Pelanggan                     : " + data.getNamaPelanggan());
        System.out.println("Nama Pilihan Paket                 : " + paketData.getNamaPaket());
        System.out.println("Jumlah Tiket Dewasa                : " + data.getTiketDewasa());
        System.out.println("Jumlah Tiket Anak                  : " + data.getTiketAnak());
        System.out.println("Jumlah Tiket Anak di bawah 5 tahun : " + data.getTiketAnakdiBawah());
        System.out.println("Total Harga                        : Rp" + transaksi.getTotalBayar());    
        } else {
            System.out.println(" TIDAK TERSEDIA, TRANSAKSI TIDAK VALID");
        }
        input.close();

    }   

    
}
