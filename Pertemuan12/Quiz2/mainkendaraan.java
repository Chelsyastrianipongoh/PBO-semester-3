package Pertemuan12.Quiz2;

import java.util.Scanner;
import java.util.InputMismatchException;

public class mainkendaraan {
    public void main (String[]args ) {
        Scanner input = new Scanner(System.in);

        while(true) {

            try {
                kendaraan Kendaraan;
                System.out.println("=== BIAYA PARKIR KENDARAAN === ");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                System.out.print("Pilih jenis kendaraan: ");
                int pilihan = input.nextInt();

                if(pilihan == 1) {
                    Kendaraan = new motor();
                } else if (pilihan == 2) {
                    Kendaraan = new mobil();
                } else if (pilihan == 3) {
                    Kendaraan = new bus();
                } else {
                    throw new IllegalArgumentException ("Pilihan kendaraan tidak tersedia");
                }

                System.out.print("Masukan lama parkir : ");
                int jam = input.nextInt();

                if(jam <=0) {
                    throw new IllegalArgumentException ("lama parkir harus lebih dari 0");
                }

                int total = Kendaraan.hitungBiaya(jam);

                System.out.println("\n==== STRUK PARKIR ====");
                System.out.println("Jenis kendaraan : " + Kendaraan.jenisKendaraan);
                System.out.println("Tarif per jam:  Rp" + Kendaraan.tarif);
                System.out.println("Lama Parkir :" + jam + " Jam");
                System.out.println("Total biaya : Rp" + total);

                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();
                System.out.println("Silahkan masukan kembali data.");
            } catch (IllegalArgumentException e ) {
                System.out.println(e.getMessage());
                System.out.println("Silahkan masukan kembali data.");
            } finally {
                System.out.println("\nProses pengecakan parkir selesai.");
            }
        }

        input.close();
        
    }

    
}
