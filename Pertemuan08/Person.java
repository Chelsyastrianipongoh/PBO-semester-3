package Pertemuan08;

import java.util.Scanner;

class pperson {
    String nama;
    int umur;
    String alamat;
}

class Student extends pperson {
    String nim;
    String jurusan;
}

class Dosen extends pperson {
    String mataKuliah;
}

public class Person {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Student S = new Student();
        Dosen D = new Dosen();
        
        System.out.println("=== DATA STUDENT ===");
        System.out.print("Nama       : ");
        S.nama = input.nextLine();

        System.out.print("Umur       : ");
        S.umur = Integer.parseInt(input.nextLine());

        System.out.print("Alamat     : ");
        S.alamat = input.nextLine();

        System.out.print("NIM        : ");
        S.nim = input.nextLine();

        System.out.print("Jurusan    : ");
        S.jurusan = input.nextLine();

        System.out.println("\n=== DATA TEACHER ===");
        System.out.print("Nama       : ");
        D.nama = input.nextLine();

        System.out.print("Umur       : ");
        D.umur = Integer.parseInt(input.nextLine());

        System.out.print("Alamat     : ");
        D.alamat = input.nextLine();

        System.out.print("Mata Kuliah: ");
        D.mataKuliah = input.nextLine();

        System.out.println("\n===== DATA PERSON =====");

        System.out.println("\nSTUDENT");
        System.out.println("Nama    : " + S.nama);
        System.out.println("Umur    : " + S.umur);
        System.out.println("Alamat  : " + S.alamat);
        System.out.println("NIM     : " + S.nim);
        System.out.println("Jurusan : " + S.jurusan);

        System.out.println("\nTEACHER");
        System.out.println("Nama        : " + D.nama);
        System.out.println("Umur        : " + D.umur);
        System.out.println("Alamat      : " + D.alamat);
        System.out.println("Mata Kuliah : " + D.mataKuliah);

        input.close();
    }
    
    
}
