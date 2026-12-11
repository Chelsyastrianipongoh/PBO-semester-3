
package Pertemuan11;

import java.util.Scanner;
import java.util.InputMismatchException;

public class TiketWahanaBermain {

    public static int HitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print(" Masukan Nama Pelanggan         : ");
        String namaPelanggan = input.nextLine();

        int tiketDewasa;
        while (true) {
            try {
                System.out.print(" Masukan Jumlah Tiket Dewasa    : ");
                tiketDewasa = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println(" Input harus berupa angka! Silakan coba lagi.");
                input.nextLine();
            }
        }

        int tiketAnak;
        while (true) {
            try {
                System.out.print(" Masukan Jumlah Tiket Anak (5 - 15 thn) : ");
                tiketAnak = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println(" Input harus berupa angka! Silakan coba lagi.");
                input.nextLine();
            }
        }

        int tiketAnakdiBawahUmur;
        while (true) {
            try {
                System.out.print(" Masukan Jumlah Tiket Anak diBawah Umur (0 - 5 thn) : ");
                tiketAnakdiBawahUmur = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println(" Input harus berupa angka! Silakan coba lagi.");
                input.nextLine();
            }
        }

        Pelanggan pelanggan = new Pelanggan(
            namaPelanggan, tiketDewasa, tiketAnak, tiketAnakdiBawahUmur
        );

        System.out.println(" \n === PILIHAN PAKET === ");
        System.out.println(" 1.REGULER  \n 2.VIP");
        System.out.print(" Pilih paket    : ");

        int pilihan = input.nextInt();

        // Deklarasi object paket
        DataPaket datapaket;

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

        // Pemanggilan method polimorfisme
        datapaket.TampilkanFasilitas();

        int TotalDewasa = HitungTotal(
            datapaket.getHargaTiketDewasa(), pelanggan.getTiketDewasa()
        );

        int TotalAnak = HitungTotal(
            datapaket.getHargaTiketAnak(), pelanggan.getTiketAnak()
        );

        int TotalBayar = TotalDewasa + TotalAnak;

        Transaksi transaksi = new Transaksi();
        transaksi.setTotalBayar(TotalBayar);

        CetakTiket(pelanggan, datapaket, transaksi);

        input.close();
    }

    public static void CetakTiket(
        Pelanggan pelanggan, DataPaket dataPaket, Transaksi transaksi
    ) {
        System.out.println(" \n === CETAK TIKET ===");
        System.out.println(" Nama Pelanggan         : " + pelanggan.getNamaPelanggan());
        System.out.println(" Pilihan Paket          : " + dataPaket.getNamaPaket());
        System.out.println(" Jumlah Tiket Dewasa    : " + pelanggan.getTiketDewasa());
        System.out.println(" Jumlah Tiket Anak      : " + pelanggan.getTiketAnak());
        System.out.println(" Jumlah Tiket Anak diBawah Umur : " + pelanggan.getTiketAnakdiBawahUmur());
        System.out.println(" Total Harga            :Rp " + transaksi.getTotalBayar());
    }
}
