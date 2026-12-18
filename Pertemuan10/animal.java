package Pertemuan10;

public class animal {
    public String nama;
    private int umur;
    protected String warnaKulit;

    public animal (String nama, int umur, String warnaKulit) {
        this.nama = nama;
        this.umur = umur;
        this.warnaKulit = warnaKulit;
    }
    public int getUmur() {
        return umur;
    }
    public void tampilkanInfo() {
        System.out.println("Nama Hewan: " + nama);
        System.out.println("Umur Hewan: " + getUmur());
        System.out.println("Warna Kulit: " + warnaKulit);
    }
  
    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

    

