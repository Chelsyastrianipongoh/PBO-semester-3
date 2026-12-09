package Pertemuan06;

public class DataPaket {
    private String namaPaket;
    private int hargaTiketAnak;
    private int hargatiketdewasa;
    private int hargatiketanakdibawah;

    //constructor
    public DataPaket() {
        this.namaPaket = "";
        this.hargaTiketAnak = 0;
        this.hargatiketdewasa =  0;
        this.hargatiketanakdibawah = 0;
    }

    //setter
    public void setNamaPaket (String namaPaket ) {
        this.namaPaket = namaPaket;
    }

    public void setHargaTiketAnak (int hargaTiketAnak) {
        this.hargaTiketAnak = hargaTiketAnak;
    }

    public void setHargaTiketDewasa (int hargaTiketDewasa ) {
        this.hargatiketdewasa = hargaTiketDewasa;
    }

    public void setHargaTiketAnakDiBawah (int hargaTiketAnakDiBawah ) {
        this.hargatiketanakdibawah = hargaTiketAnakDiBawah;
    }

    public  String getNamaPaket() {
        return namaPaket;
    }

    public int getHargaTiketAnak() {
        return hargaTiketAnak;
    }

    public int getHargaTiketDewasa() {
        return hargatiketdewasa;
    }

    public int getHargaTiketAnakDiBawah() {
        return hargatiketanakdibawah;
    }

    
}
