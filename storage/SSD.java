package PC.storage;
import PC.base.KomponenPC;
public class SSD extends KomponenPC {
    private int kapasitas;

    public SSD(String nama, double harga, int kapasitas) {
        super(nama, harga);
        this.kapasitas = kapasitas;
    }

    @Override
    public void tampilInfo() {
        System.out.println("SSD: " + nama + " " + kapasitas + "GB - Rp" + harga);
    }
}