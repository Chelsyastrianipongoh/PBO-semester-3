package Pertemuan10;

public class herbivora extends animal {
    private String makanan;
    
    public herbivora(String nama, int umur, String warnakulit, String makanan ) {
        super(nama, umur, warnakulit);
        this.makanan = makanan;
    }

    @Override 
    public void makan() {
        System.out.println(nama + " termasuk dalam jenis hewan herbivora.");
        System.out.println("makanannya " + makanan);

    }
    
}
