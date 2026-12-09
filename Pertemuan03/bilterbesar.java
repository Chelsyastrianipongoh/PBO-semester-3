package Pertemuan03;

import java.util.Scanner;

public class bilterbesar {
    public static void main(String[]args) {
        Scanner inpt = new Scanner(System.in);

        System.out.print("masukan bilangan pertama : ");
        int bilangan1 = inpt.nextInt();

        System.out.print("masukan bilangan ke dua : ");
        int bilangan2 = inpt.nextInt();

        if(bilangan1 > bilangan2 ) {
            System.out.println("bilangan terbesar adalah : " + bilangan1);
        } else {
            System.out.println("bilangan terbesar adalah : " + bilangan2);

        }
        inpt.close();
    } 
        
}
    

