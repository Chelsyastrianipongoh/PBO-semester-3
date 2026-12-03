package SistemPesananTiketWahanaBermain;

public class PaketVIP extends DataPaket {
    public PaketVIP() {
        super("VIP", 200000,150000,0);
    }
 
    public void TampilkanFasilitas() {
       System.out.println(" \n=== FASILITAS PAKET VIP === ");
       System.out.println(" all akses wahana ");
       System.out.println(" Jalur cepta (fast strack) ");
       System.out.println(" VIP lounge ");
       System.out.println(" Parade");
    }
    
    
}
