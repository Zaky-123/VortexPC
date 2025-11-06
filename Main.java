package PC;

import PC.base.KomponenPC;
import PC.core.*;
import PC.peripheral.*;
import PC.storage.*;
import PC.reporting.PCReportGenerator;

public class Main {
    public static void main(String[] args) {
        PC rakitan = new PC();

        rakitan.tambahKomponen(new Motherboard("ASUS ROG Dominus Extreme", 30078000, 2, 4));
        rakitan.tambahKomponen(new CPU("Intel Core i9-14900K", 9020000, 24, 6.0));
        rakitan.tambahKomponen(new RAM("Corsair Vengeance", 1200000, 16, "DDR4"));
        rakitan.tambahKomponen(new SSD("Apacer SSD 1TB PP3480-R", 1350000, 1000));
        rakitan.tambahKomponen(new HDD("Seagate Barracuda", 900000, 1000, 7200));
        rakitan.tambahKomponen(new Keyboard("Logitech K120", 150000, "Wired"));
        rakitan.tambahKomponen(new Monitor("ASUS 24\"", 2000000, 24, "1080p"));
        rakitan.tambahKomponen(new Mouse("Logitech G102", 300000, 8000, "Optical"));

        rakitan.tampilDetail();

        PCReportGenerator reporter = new PCReportGenerator();
        reporter.generateReport(rakitan);
    }
}