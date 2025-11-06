package PC.peripheral;
import PC.base.KomponenPC;
public class Monitor extends KomponenPC {
    private double ukuran;
    private String resolusi;

    public Monitor(String nama, double harga, double ukuran, String resolusi) {
        super(nama, harga);
        this.ukuran = ukuran;
        this.resolusi = resolusi;
    }

    public void tampilInfo() {
        System.out.println("Monitor: " + nama + " " + ukuran + "\" " + resolusi + " - Rp" + harga);
    }
}