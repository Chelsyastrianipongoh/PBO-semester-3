package Pertemuan10;

import java.util.Scanner;

public class mainanimal {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== JENIS HEWAN BERDASARKAN MAKAANNYA ===");
        System.out.println("1. Herbivora");
        System.out.println("2. Karnivora");
        System.out.println("3. Omnivora");

        System.out.print("Pilih jenis hewan: ");
        int pilihan = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan nama hewan: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan warna kulit: ");
        String warna = input.nextLine();

        animal hewan;

        switch (pilihan) {
            case 1:
            System.out.print("Masukkan jenis makanan: ");
            String makanan = input.nextLine();
            hewan = new herbivora(nama, umur, warna, makanan);
            break;

        case 2:
            System.out.print("Masukkan jenis mangsa: ");
            String mangsa = input.nextLine();
            hewan = new karnivora(nama, umur, warna, mangsa);
            break;

        case 3:
            System.out.print("Masukkan jenis makanan: ");
            String makananomnivora = input.nextLine();
            hewan = new omnivora(nama, umur, warna, makananomnivora);
            break;

        default:
            System.out.println("Pilihan tidak tersedia!");
            return;
        }
        
        System.out.println(" \n=== HASIL ====");
        hewan.tampilkanInfo();
        hewan.makan();
        input.close();
    }
    

}
        


    

