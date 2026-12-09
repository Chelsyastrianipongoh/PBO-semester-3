package Pertemuan07;

import java.util.Scanner;

public class mahasiswamain {
    public static void main(String[]args) {
        Scanner msk = new Scanner(System.in);

        System.out.println("=== MASUKAN DATA MAHASISWA ===");
        System.out.print("Masukan Nama Mahasiswa         : ");
        String Nama = msk.nextLine();

        System.out.print("Masukan NIM Mahasasiswa        : ");
        int NIM = msk.nextInt();

        System.out.print("Masukan Nilai Tugas Mahasiswa  : " );
        double NilaiTugas = msk.nextDouble();

        System.out.print("Masukan Nilai UTS              : ");
        double NilaiUTS = msk.nextDouble();

        System.out.print("Masukan Nilai UAS              : ");
        double NilaiUAS = msk.nextDouble();

        mahasiswa mhs = new mahasiswa(NIM, Nama, NilaiTugas, NilaiUTS, NilaiUAS);

        System.out.println("==== HASIL PENILAIAN MAHASISWA ====");
        System.out.println("NIM                             : " + mhs.getNim());
        System.out.println("Nama                            : " + mhs.getNama());
        System.out.println("Nilai Tugas                     : " + mhs.getNilaiTugas());
        System.out.println("Nilai UTS                       : " + mhs.getNilaiUTS());
        System.out.println("Nilia UAS                       : " + mhs.getnilaiUAS());
        System.out.println("\nNilai AKhir                   : " + mhs.hitungNilaiAkhir());
        System.out.println("Status                          : " + mhs.tampilkanStatus());

        msk.close();
    }
    
}
