package Pertemuan12.Quiz2;

public class bus extends kendaraan {
    public bus() {
        jenisKendaraan = "Bus";
        tarif = 10000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return jam * tarif;
    }
    
}
