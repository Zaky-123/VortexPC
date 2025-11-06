package PC.peripheral;
import PC.base.KomponenPC;
public class Keyboard extends KomponenPC {
    private String tipe;

    public Keyboard(String nama, double harga, String tipe) {
        super(nama, harga);
        this.tipe = tipe;
    }

    public void tampilInfo() {
        System.out.println("Keyboard: " + nama + " (" + tipe + ") - Rp" + harga);
    }
}

