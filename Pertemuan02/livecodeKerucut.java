package Pertemuan02;

import java.util.Scanner;

public class livecodeKerucut {
    public static void main(String[]args) {
        Scanner kbd = new Scanner(System.in);

        double jariJari;
        double S;

        System.out.print("masukan jari jari = ");
        jariJari = kbd.nextDouble();
        System.out.print("masukan garis = ");
        S = kbd.nextDouble();
        double luas = Math.PI * jariJari * (jariJari + S);
        System.out.println("Luas Kerucut = " + Math.ceil(luas));
        kbd.close();
    }
}
