package Pertemuan08;

import java.util.Scanner;

class ffruits {
    String jenis; 

    public void tampilkannama() {
        System.out.println("jenis buah : " + jenis);
    }
}

class Durian extends ffruits {
    String warna;
    String rasa;

    public void infodurian() {
        System.out.println("warna      : " + warna);
        System.out.println("rasa       : " + rasa);
    }
}

class jeruk extends Durian {
    int harga;

    public void infojeruk() {
         System.out.println("harga     : " + harga);
        
    }
}

public class Fruits {
    public static void main (String[]args) {
        Scanner input = new Scanner(System.in);
        
        Durian D = new Durian();
        jeruk J = new jeruk();


        // input data buah durian 
        System.out.println(" ==== DATA DURIAN ==== ");
        System.out.print("jenis buah      :");
        D.jenis = input.nextLine();

        System.out.print("warna          :");
        D.warna = input.nextLine();

        System.out.print("rasa           :");
        D.rasa = input.nextLine();

        /// input data buah jeruk 
        System.out.println(" \n===BUAH JERUK ====");
        System.out.print("jenis buah      :");
        J.jenis = input.nextLine();

        System.out.print("warna          :");
        J.warna = input.nextLine();

        System.out.print("rasa           :");
        J.rasa = input.nextLine();
        System.out.print("harga          :");
        J.harga = input.nextInt();

        System.out.println("\n TAMPILKAN DATA DURIAN");
        D.tampilkannama();
        D.infodurian();

        System.out.println("\n TAMPILKAN DATA JERUK");
        J.tampilkannama();
        J.infodurian();
        J.infojeruk();
 
        input.close();
        
    }
    
}
