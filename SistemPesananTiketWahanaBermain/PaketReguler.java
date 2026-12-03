package SistemPesananTiketWahanaBermain;

public class PaketReguler extends DataPaket {
    public PaketReguler() {
        super("REGULER", 150000,100000,0 );        
    }

    public void TampilkanFasilitas() {
        System.out.println("\n === FASILITAS PAKET REGULER ===");
        System.out.println(" All akses wahana");
        System.out.println(" Parade");
    }
    
    
}
