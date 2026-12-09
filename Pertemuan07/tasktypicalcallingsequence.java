package Pertemuan07;

public class tasktypicalcallingsequence {
    public static void mulaiBelajar() {
        System.out.println("Mulai belajar");
        System.out.println("Menyiapkan buku");

        siapkanBuku();

        System.out.println("Membaca materi");

        bacaMateri();

        System.out.println("Selesai belajar");

        return;
    }

    public static void siapkanBuku() {

        System.out.println("Buku sudah disiapkan");

        return;
    }

    public static void bacaMateri() {

        System.out.println("Materi sudah dibaca");
        
        return;
    }
    public static void main(String args[]) {

        System.out.println("Program dimulai");

        mulaiBelajar();

        System.out.println("Program selesai");
    }
    
}
