package PC.core;
import PC.base.KomponenPC;

public class CPU extends KomponenPC {
    private int core;
    private double speed;

    public CPU(String nama, double harga, int core, double speed) {
        super(nama, harga);
        this.core = core;
        this.speed = speed;
    }

    @Override
    public void tampilInfo() {
        System.out.println("CPU: " + nama + " (" + core + " core, " + speed + "GHz) - Rp" + harga);
    }
}