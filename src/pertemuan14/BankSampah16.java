package pertemuan14;

import java.util.Locale;
import java.util.Scanner;


public class BankSampah16 {

    static final double HARGA_PER_KG = 3000;
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    // Format angka rupiah ala Indonesia: 6.000
    static String rupiah(double nilai) {
        return "Rp" + String.format(Locale.forLanguageTag("id-ID"), "%,.0f", nilai);
    }

    static String kg(double nilai) {
        return String.format(Locale.US, "%.2f kg", nilai);
    }

    // a. Membaca setoran n nasabah, mengembalikan double[]
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            double berat;
            do {
                System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
                berat = sc.nextDouble();
                if (berat < 0) {
                    System.out.println("  Berat tidak boleh negatif, ulangi.");
                }
            } while (berat < 0);
            setoran[i] = berat;
        }
        return setoran;
    }

    // b. Menampilkan setoran tiap nasabah
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Data Setoran ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + kg(setoran[i]));
        }
    }

    // c. Total berat seluruh setoran
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    // d. Saldo (Rp) = berat x harga per kg
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    // e. Indeks nasabah dengan setoran terbesar
    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    // f. main
    public static void main(String[] args) {
        int n;
        do {
            System.out.print("Masukkan jumlah nasabah (N): ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("  Jumlah nasabah harus lebih dari 0.");
            }
        } while (n <= 0);

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        double total = totalSetoran(setoran);
        System.out.println("\nTotal setoran seluruh nasabah: " + kg(total));

        System.out.println("\n--- Saldo Nasabah (" + rupiah(HARGA_PER_KG) + " per kg) ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : "
                    + rupiah(hitungSaldo(setoran[i], HARGA_PER_KG)));
        }
        System.out.println("Total saldo semua nasabah: "
                + rupiah(hitungSaldo(total, HARGA_PER_KG)));

        int idx = nasabahTerbanyak(setoran);
        System.out.println("\nNasabah dengan setoran terbanyak: nasabah ke-" + (idx + 1)
                + " (indeks " + idx + ") sebesar " + kg(setoran[idx]));

    
    }
}