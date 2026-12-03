package SistemPesananTiketWahanaBermain;

public class Pelanggan {
    private String namaPelanggan;
    private int tiketDewasa;
    private int tiketAnak;
    private int tiketAnakdiBawahUmur;

    public Pelanggan (String namaPelanggan, int tiketDewasa, int tiketAnak, int tiketAnakdiBawahUmur ) {
        this.namaPelanggan = namaPelanggan;
        this.tiketDewasa = tiketDewasa;
        this.tiketAnak = tiketAnak;
        this.tiketAnakdiBawahUmur = tiketAnakdiBawahUmur;
    }

    public void setNamaPelanggan (String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public void setTiketDewasa (int tiketDewasa) {
        this.tiketDewasa = tiketDewasa;
    }

    public void setTiketAnak (int tiketAnak) {
        this.tiketAnak = tiketAnak;
    }

    public void setTiketAnakdiBawahUmur (int tiketAnakdiBawahUmur) {
        this.tiketAnakdiBawahUmur = tiketAnakdiBawahUmur;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public int getTiketDewasa() {
        return tiketDewasa;
    }

    public int getTiketAnak() {
        return tiketAnak;
    }

    public int getTiketAnakdiBawahUmur() {
        return tiketAnakdiBawahUmur;
    }
    
}
