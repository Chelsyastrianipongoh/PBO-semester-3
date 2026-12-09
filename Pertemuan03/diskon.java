package Pertemuan03;

import java.util.Scanner;

public class diskon {
    public static void main(String[]args) {
        Scanner input = new Scanner (System.in);

        System.out.print("masukan jumlah pembelian : Rp");
        double pembelian = input.nextDouble();

        if(pembelian >= 100000) {
            double diskon = pembelian * 0.05;
            double total = pembelian - diskon;

            System.out.println("diskon: Rp " + diskon);
            System.out.println("Total pembayaran : Rp " + total);
        } else {
            System.out.println ("tidak mendapat diskon");
             System.out.println ("total pembayaran : Rp " + pembelian);
        }
        input.close();
    }
    
}
