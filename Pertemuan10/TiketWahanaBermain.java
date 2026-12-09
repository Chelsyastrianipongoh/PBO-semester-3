package Pertemuan10;

import java.util.Scanner;

import Pertemuan09.Transkasi;

public class TiketWahanaBermain {
    public static int HitungTotal (int harga, int jumlah) {
        return harga * jumlah;
    }
    public static void main (String[]args) {
        Scanner input = new Scanner(System.in);

        System.out.print(" Masukan Nama Pelanggan         : ");
        String namaPelanggan = input.nextLine();
        System.out.print(" Masukan Jumlah Tiket Dewasa    : ");
        int tiketDewasa = input.nextInt();
        System.out.print(" Masukan Jumlah Tiket Anak (5 - 15 thn)      : ");
        int tiketAnak = input.nextInt();
        System.out.print(" Masukan Jumlah Tiket Anak diBawah Umur (0 - 5 thn) : ");
        int tiketAnakdiBawahUmur = input.nextInt();

        Pelanggan pelanggan = new Pelanggan(namaPelanggan, tiketDewasa, tiketAnak, tiketAnakdiBawahUmur);

        System.out.println(" \n === PILIHAN PAKET === ");
        System.out.println(" 1.REGULER  \n 2.VIP");
        System.out.print(" Pilih paket    : ");

        int pilihan = input.nextInt();

        // deklarasi object paket 
        ooDataPaket datapaket;

        switch (pilihan) {
            case 1: 
                datapaket = new PaketReguler();
                break;

            case 2:
                datapaket = new PaketVIP();
                break;

            default:
                System.out.println(" PILIHAN TIDAK TERSEDIA ");
                input.close();
                return;
        }

        // pemamgilan method polimorfisme
        datapaket.TampilkanFasilitas();

        int TotalDewasa = HitungTotal(
            datapaket.getHargaTiketDewasa(), pelanggan.getTiketDewasa()
        );

        int TotalAnak = HitungTotal(
            datapaket.getHargaTiketAnak(), pelanggan.getTiketAnak()
        );

        int TotalBayar = TotalDewasa + TotalAnak;

        Transkasi transaksi = new Transkasi();
        transaksi.setTotalBayar(TotalBayar);
        CetakTiket(pelanggan, datapaket, transaksi);
        input.close();
    }

    public static void CetakTiket(Pelanggan pelanggan, ooDataPaket dataPaket, Transkasi Transaksi) {
        System.out.println(" \n === CETAK TIKET ===");
        System.out.println(" Nama Pelanggan         : " + pelanggan.getNamaPelanggan());
        System.out.println(" Pilihan Paket          : " + dataPaket.getNamaPaket());
        System.out.println(" Jumlah Tiket Dewasa    : " + pelanggan.getTiketDewasa());
        System.out.println(" Jumlah Tiket Anak      : " + pelanggan.getTiketAnak());
        System.out.println(" Jumlah Tiket Anak diBawah Umur : " + pelanggan.getTiketAnakdiBawahUmur());
        System.out.println(" Total Harga            :Rp " + Transaksi.getTotalBayar());
    }
}
