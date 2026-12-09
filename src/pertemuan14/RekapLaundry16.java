package pertemuan14;

import java.util.Locale;
import java.util.Scanner;


public class RekapLaundry16 {

    static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static String rupiah(int nilai) {
        return "Rp" + String.format(Locale.forLanguageTag("id-ID"), "%,d", nilai);
    }

    // Fungsi input: berat cucian setiap layanan untuk setiap hari
    static void inputData(int[][] data, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    // Pilihan praktis: mengisi data langsung dari tabel pada soal
    static void isiDataContoh(int[][] data) {
        int[][] contoh = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };
        for (int i = 0; i < contoh.length; i++) {
            data[i] = contoh[i].clone();
        }
    }

    // Tampilkan seluruh data dalam bentuk tabel
    static void tampilTabel(int[][] data) {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-8s", h);
        }
        System.out.printf("%s%n", "Total");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s%-10s", layanan[i], rupiah(harga[i]));
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.printf("%d%n", totalPerLayanan(data, i));
        }
    }

    // Total berat cucian satu layanan selama 6 hari
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    // Layanan dengan total berat tertinggi
    static void tampilLayananTertinggi(int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    // Indeks hari dengan total berat cucian (semua layanan) terbesar
    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    // Pendapatan tiap layanan dan total pendapatan
    static void hitungPendapatan(int[][] data) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.printf("%-14s: %s%n", layanan[i], rupiah(pendapatan));
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan 6 hari: " + rupiah(totalPendapatan));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[layanan.length][hari.length];

        System.out.print("Gunakan data contoh dari tabel soal? (y = ya, n = input manual): ");
        if (sc.next().equalsIgnoreCase("y")) {
            isiDataContoh(data);
        } else {
            inputData(data, sc);
        }

        System.out.println("\n=== REKAP CUCIAN (kg) ===");
        tampilTabel(data);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        System.out.println("\n=== PENDAPATAN ===");
        hitungPendapatan(data);

        
    }
}