package Pertemuan07;

public class buku {
    String Judul;
    String Penulis;
    int TahunTerbit;
    
    public buku (String judul, String penulis, int TahunTerbit) {
        this.Judul = judul;
        this.Penulis = penulis;
        this.TahunTerbit = TahunTerbit;
    }

    public void tampilkanInfo () {
        System.out.println(" ==== DATA BUKU ==== ");
        System.out.println(" Judul           : " + Judul);
        System.out.println(" Penulis         : " + Penulis); 
        System.out.println(" Tahun Terbit    : " + TahunTerbit);
    }
    
}
