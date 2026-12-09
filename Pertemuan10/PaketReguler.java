package Pertemuan10;

public class PaketReguler extends ooDataPaket {
    public PaketReguler() {
        super("REGULER", 150000,100000,0 );        
    }

    @Override 
    public void TampilkanFasilitas() {
        System.out.println("\n === FASILITAS PAKET REGULER ===");
        System.out.println(" All akses wahana");
        System.out.println(" Parade");
    }
    
}
