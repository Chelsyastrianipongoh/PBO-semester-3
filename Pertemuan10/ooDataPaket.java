package Pertemuan10;

public class ooDataPaket {
    private String namaPaket;
    private int hargaTiketDewasa;
    private int hargaTiketAnak;
    private int hargaTiketAnakdiBawahUmur;

    public ooDataPaket (String namaPaket, int hargaTiketDewasa, int hargaTiketAnak, int hargaTiketAnakdiBawahUmur) {
        this.namaPaket = namaPaket;
        this.hargaTiketDewasa = hargaTiketDewasa;
        this.hargaTiketAnak = hargaTiketAnak;
        this.hargaTiketAnakdiBawahUmur = hargaTiketAnakdiBawahUmur;
    }

    public void setNamaPaket (String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public void setHargaTiketDewasa (int hargaTiketDewasa) {
        this.hargaTiketDewasa = hargaTiketDewasa;
    }

    public void setHargaTiketAnak (int hargaTiketAnak) {
        this.hargaTiketAnak = hargaTiketAnak;
    }

    public void setTiketAnakdiBawahUmur (int hargaTiketAnakdiBawahUmur) {
        this.hargaTiketAnakdiBawahUmur = hargaTiketAnakdiBawahUmur;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public int getHargaTiketDewasa() {
        return hargaTiketDewasa;
    }

    public int getHargaTiketAnak() {
        return hargaTiketAnak;
    }

    public int getHargaTiketAnakdiBawahUmur() {
        return hargaTiketAnakdiBawahUmur;
    }
    
    // Method untuk Polimorfisme
    public void TampilkanFasilitas() {
        System.out.println("Fasilitas Paket");
    }
}
