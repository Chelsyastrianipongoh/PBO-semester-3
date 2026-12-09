package Pertemuan03;

import java.util.Scanner;;

public class sysmbolcode {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);

        System.out.print("masukan kode hari (0-6) : ");
        int kode = input.nextInt();

        if(kode == 0) {
            System.out.println("hari minggu");
        } else if (kode == 1) {
            System.out.println("hari senin");
        } else if (kode == 2) {
            System.out.println("hari selasa");
        } else if (kode == 3) {
            System.out.println("hari rabu");
        } else if (kode == 4) {
            System.out.println("hari kamis");
        } else if (kode == 5) {
            System.out.println("hari jumat");
        } else if (kode == 6) {
            System.out.println("hari sabtu");
        } else {
            System.out.println("kode hari tidak tersedia");
        }
            input.close();
    }
    
}
