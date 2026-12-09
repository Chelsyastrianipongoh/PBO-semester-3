package Pertemuan07;

public class tasksimplevariables {
    //luas persegi panjang
    public static double hitungLuas(double sisi) {

        double luas;

        luas = sisi * sisi;

        return luas;
    }
    public static void main(String[] args) {
        double angka = 6.0;
        double hasil;

        hasil = hitungLuas(angka);

        System.out.println("Luas persegi dengan sisi " + angka + " adalah " + hasil);
        return;

    
    }
}
