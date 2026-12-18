package Pertemuan12.Quiz2;

public class mobil extends kendaraan {
    public mobil() {
        jenisKendaraan = "Mobil";
        tarif = 5000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}
