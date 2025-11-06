package PC.storage;
import PC.base.KomponenPC;
public class HDD extends KomponenPC {
    private int kapasitas;
    private int rpm;

    public HDD(String nama, double harga, int kapasitas, int rpm) {
        super(nama, harga);
        this.kapasitas = kapasitas;
        this.rpm = rpm;
    }

    @Override
    public void tampilInfo() {
        System.out.println("HDD: " + nama + " " + kapasitas + "GB " + rpm + "RPM - Rp" + harga);
    }
}
