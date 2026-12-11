import java.util.Scanner;

public class Pegawai16 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jamKerja[i][j] = sc.nextInt();

                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                }

                totalJam += jamKerja[i][j];
                totalHari[j] += jamKerja[i][j];
            }
            sc.nextLine();

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println(nama[i] + ": total " + totalJam + " jam, terbanyak "
                    + terbanyak + " jam, status " + status);
        }

        System.out.println("\nTotal jam kerja seluruh pegawai per hari");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalHari[j] + " jam");
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari " + (hariTertinggi + 1)
                + " (" + totalHari[hariTertinggi] + " jam)");
    }
}