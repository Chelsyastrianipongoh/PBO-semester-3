package Pertemuan10;

public class omnivora extends animal {

    private String makanan;

    public omnivora(String nama, int umur,String warnaKulit, String makanan) {

        super(nama, umur, warnaKulit);
        this.makanan = makanan;
    }

    @Override
    public void makan() {
        System.out.println(nama + " termasuk hewan Omnivora.");
        System.out.println("Memakan " + makanan);
    }
}

