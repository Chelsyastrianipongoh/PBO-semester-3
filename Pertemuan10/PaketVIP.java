package Pertemuan10;

public class PaketVIP extends ooDataPaket {
    public PaketVIP() {
        super("VIP", 200000,150000,0);
    }
 
    @Override 
    public void TampilkanFasilitas() {
       System.out.println(" \n=== FASILITAS PAKET VIP === ");
       System.out.println(" all akses wahana ");
       System.out.println(" Jalur cepta (fast strack) ");
       System.out.println(" VIP lounge ");
       System.out.println(" Parade");
    }
    
}
