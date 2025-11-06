package PC.base;
public abstract class KomponenPC {
    protected String nama;
    protected double harga;

    public KomponenPC(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public double getHarga() {
        return harga;
    }

    public String getNama() {
        return nama;
    }

    public abstract void tampilInfo();
}