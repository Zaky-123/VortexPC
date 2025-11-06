package PC;
import PC.base.KomponenPC;

import java.util.*;

public class PC {
    private List<KomponenPC> komponenList;

    public PC() {
        komponenList = new ArrayList<>();
    }

    public void tambahKomponen(KomponenPC k) {
        komponenList.add(k);
    }

    public double calculateTotalPrice() {
        double total = 0;
        for (KomponenPC k : komponenList) {
            total += k.getHarga();
        }
        return total;
    }

    public void tampilDetail() {
        System.out.println("=== Detail Rakit PC ===");
        for (KomponenPC k : komponenList) {
            k.tampilInfo();
        }
        System.out.println("-----------------------");
        System.out.println("Total Harga: Rp" + calculateTotalPrice());
        System.out.println("=======================");
    }

    public void generateReport() {
        System.out.println("--- PC Build Report ---");

        KomponenPC cpu = komponenList.stream()
                .filter(k -> k.getClass().getSimpleName().equals("CPU"))
                .findFirst()
                .orElse(null);

        KomponenPC motherboard = komponenList.stream()
                .filter(k -> k.getClass().getSimpleName().equals("Motherboard"))
                .findFirst()
                .orElse(null);

        long ramCount = komponenList.stream()
                .filter(k -> k.getClass().getSimpleName().equals("RAM"))
                .count();

        System.out.println("CPU: " + (cpu != null ? cpu.getNama() : "-"));
        System.out.println("Motherboard: " + (motherboard != null ? motherboard.getNama() : "-"));
        System.out.println("RAM Sticks: " + ramCount);
        System.out.println("-----------------------");
    }
}