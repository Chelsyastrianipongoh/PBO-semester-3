package Pertemuan10;

public class karnivora extends animal {

    private String mangsa;

    public karnivora(String nama, int umur, String warnaKulit, String mangsa) {

        super(nama, umur, warnaKulit);
        this.mangsa = mangsa;
    }

    @Override
    public void makan() {
        System.out.println(nama + " termasuk hewan Karnivora.");
        System.out.println("Mangsanya" + mangsa);
    }
}

