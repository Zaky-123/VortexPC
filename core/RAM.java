package PC.core;
import PC.base.KomponenPC;
public class RAM extends KomponenPC {
    private int kapasitas;
    private String jenis;

    public RAM(String nama, double harga, int kapasitas, String jenis) {
        super(nama, harga);
        this.kapasitas = kapasitas;
        this.jenis = jenis;
    }

    @Override
    public void tampilInfo() {
        System.out.println("RAM: " + nama + " " + kapasitas + "GB " + jenis + " - Rp" + harga);
    }
}