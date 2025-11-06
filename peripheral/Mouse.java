package PC.peripheral;
import PC.base.KomponenPC;
public class Mouse extends KomponenPC {
    private int dpi;
    private String tipe;

    public Mouse(String nama, double harga, int dpi, String tipe) {
        super(nama, harga);
        this.dpi = dpi;
        this.tipe = tipe;
    }

    public void tampilInfo() {
        System.out.println("Mouse: " + nama + " " + dpi + "DPI (" + tipe + ") - Rp" + harga);
    }
}