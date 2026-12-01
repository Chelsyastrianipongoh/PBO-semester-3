package pertemuan6;

public class DataPelanggan {
    private String namaPelanggan;
    private int tiketAnak;
    private int tiketDewasa;
    private int tiketAnakdiBawah;

    public DataPelanggan() {
        this.namaPelanggan = "";
        this.tiketAnak = 0;
        this.tiketDewasa = 0;
        this.tiketAnakdiBawah = 0;
    }

    public void setNamaPelanggan (String namapelanggan) {
        this.namaPelanggan = namapelanggan;
    }

     public void setTiketDewasa(int tiketDewasa) {
        this.tiketDewasa = tiketDewasa;
    }

    public void setTiketAnak(int tiketAnak) {
        this.tiketAnak = tiketAnak;
    }

    public void setTiketAnakDiBawah(int tiketAnakDiBawah) {
        this.tiketAnakdiBawah = tiketAnakDiBawah;
    }

    // Getter 
    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public int getTiketDewasa() {
        return tiketDewasa;
    }

    public int getTiketAnak() {
        return tiketAnak;
    }
    
    public int getTiketAnakdiBawah() {
        return tiketAnakdiBawah;
    }
    
}
