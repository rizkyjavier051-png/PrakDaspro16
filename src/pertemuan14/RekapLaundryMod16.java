package pertemuan14;

import java.util.Locale;
import java.util.Scanner;


public class RekapLaundryMod16 {

    static String rupiah(int nilai) {
        return "Rp" + String.format(Locale.forLanguageTag("id-ID"), "%,d", nilai);
    }

    // Membaca bilangan bulat (minimal 'min'), ulangi jika salah
    static int bacaInt(Scanner sc, String pesan, int min) {
        while (true) {
            System.out.print(pesan);
            try {
                int nilai = Integer.parseInt(sc.nextLine().trim());
                if (nilai >= min) {
                    return nilai;
                }
                System.out.println("  Nilai minimal " + min + ", ulangi.");
            } catch (NumberFormatException e) {
                System.out.println("  Masukkan bilangan bulat yang valid.");
            }
        }
    }

    static void inputLayanan(String[] layanan, int[] harga, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + "     : ");
            layanan[i] = sc.nextLine().trim();
            harga[i] = bacaInt(sc, "Harga per kg " + layanan[i] + " : ", 0);
        }
    }

    static void inputData(int[][] data, String[] layanan, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = bacaInt(sc,
                        "Berat " + layanan[i] + " Hari ke-" + (j + 1) + " (kg): ", 0);
            }
        }
    }

    static void tampilTabel(String[] layanan, int[] harga, int[][] data) {
        System.out.printf("%-16s%-11s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-10s", "Hari ke-" + (j + 1));
        }
        System.out.printf("%s%n", "Total");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s%-11s", layanan[i], rupiah(harga[i]));
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.printf("%d%n", totalPerLayanan(data, i));
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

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

    static void hitungPendapatan(String[] layanan, int[] harga, int[][] data) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.printf("%-16s: %s%n", layanan[i], rupiah(pendapatan));
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan " + data[0].length + " hari: " + rupiah(totalPendapatan));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahLayanan = bacaInt(sc, "Masukkan jumlah layanan: ", 1);
        int jumlahHari = bacaInt(sc, "Masukkan jumlah hari   : ", 1);

        // Ukuran array mengikuti input pengguna
        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        System.out.println();
        inputLayanan(layanan, harga, sc);

        System.out.println();
        inputData(data, layanan, sc);

        System.out.println("\n=== REKAP CUCIAN (kg) ===");
        tampilTabel(layanan, harga, data);

        System.out.println();
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(layanan, data);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));

        System.out.println("\n=== PENDAPATAN ===");
        hitungPendapatan(layanan, harga, data);

        
    }
}