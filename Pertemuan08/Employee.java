package Pertemuan08;

import java.util.Scanner;

class Employe {
    int salery;
}

class lecturer extends Employe {
    int benefits;
}

class Manager extends lecturer{
    int jumlahTim;
}

public class Employee {
    public static void main (String [] args ) {
        Scanner input = new Scanner(System.in);

        lecturer LE = new lecturer();

        System.out.println(" lecturer in kampus ");
        System.out.print(" Salery   : ");
        LE.salery = input.nextInt();

        System.out.print(" Benefits : ");
        LE.benefits = input.nextInt();

        Manager M = new Manager();
        System.out.println(" \nManager ");
        
        System.out.print(" Salary    : ");
        M.salery = input.nextInt();

        System.out.print(" Benefits  : ");
        M.benefits = input.nextInt();

        System.out.print(" JumlahTim : ");
        M.jumlahTim = input.nextInt();

        input.close();
    }
    
    
}
