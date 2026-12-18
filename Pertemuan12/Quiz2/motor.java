package Pertemuan12.Quiz2;

public class motor extends kendaraan {
    public motor() {
        jenisKendaraan = "Motor";
        tarif = 2000;
    }

    @Override
    public int hitungBiaya(int jam ) {
        return tarif * jam;
    }
    
}
