import java.util.Scanner;

public class NilaiMhs16 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (35 * kuis + 15 * uts + 30 * uas + 20 * rataTugas) / 100;
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    // Function tambahan agar validasi 0-100 tidak ditulis berulang
    public static double inputNilai(Scanner sc, String label) {
        System.out.print(label + ": ");
        double nilai = sc.nextDouble();

        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, ulangi!");
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
        }
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.println("\nMahasiswa ke-" + (jumlahMahasiswa + 1));
            System.out.print("Nama: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Nilai Kuis");
            double uts = inputNilai(sc, "Nilai UTS");
            double uas = inputNilai(sc, "Nilai UAS");

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < tugas.length; i++) {
                tugas[i] = inputNilai(sc, "Nilai Tugas " + (i + 1));
                totalTugas += tugas[i];
            }
            double rataTugas = totalTugas / tugas.length;
            sc.nextLine();

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println(nama + ": NA = " + nilaiAkhir + ", status " + status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.nextLine().trim();
        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\nJumlah mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);
    }
}