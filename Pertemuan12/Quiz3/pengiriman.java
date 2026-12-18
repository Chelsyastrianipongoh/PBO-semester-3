package Pertemuan12.Quiz3;

public class pengiriman {
    public String namaLayanan;
    public int berat;
    public int tarifPerKg;
    public int biayaTambahan;
    
    public pengiriman(String namaLayanan, int berat, int tarifPerKg, int biayaTambahan) {
        this.namaLayanan = namaLayanan;
        this.berat = berat;
        this.tarifPerKg = tarifPerKg;
        this.biayaTambahan = biayaTambahan;
    }

    public int hitungBiaya(int berat) throws Exception {
        return berat * tarifPerKg  + biayaTambahan;
    }
}
