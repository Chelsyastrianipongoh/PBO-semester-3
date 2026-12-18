package Pertemuan12.Quiz1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class mainhewan {
    public static void main (String[]args) {
        Scanner input = new Scanner(System.in);

        hewan Hewan;

        System.out.println(" === PILIHAN HEWAN ===");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
            System.out.print("masukan pilihan :");
            int pilihan = input.nextInt();

            if(pilihan == 1) {
                Hewan = new kucing();
                System.out.println("Hewan yang di pilih : kucing ");
                System.out.print("Suara hewan : ");
                Hewan.suara();

            } else if (pilihan == 2) {
                Hewan = new anjing();
                System.out.println("Hewan yang di pilih : Anjing");
                System.out.print("Suara hewan  : ");
                Hewan.suara();;
            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka");
        }

        input.close();;
    }
    
}
