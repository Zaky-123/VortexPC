package PC.core;
import PC.base.KomponenPC;

public class Motherboard extends KomponenPC {
    private int jumlahSlotRam;
    private int jumlahSlotPenyimpanan;

    public Motherboard(String nama, double harga, int jumlahSlotPenyimpanan, int jumlahSlotRAM) {
        super(nama, harga);
        this.jumlahSlotPenyimpanan = jumlahSlotPenyimpanan;
        this.jumlahSlotRam = jumlahSlotRAM; 
    }

    public void tampilInfo() {
        System.out.println("Motherboard: " + nama + " (" + jumlahSlotRam + " slot RAM, " + 
                           jumlahSlotPenyimpanan + " slot penyimpanan) - Rp" + harga);
    }
}