package pertemuan14;
import java.util.Scanner;
public class kafe16 {


    public static void menu(String namapelanggan, boolean isMember) {
        System.out.println("selamat data, "+ namapelanggan +" !");
        
        if (isMember){
            System.out.println("anda adalah member, dapatkan diskon 10% untu setiap pembelian");
        }
        
    
    System.out.println("===== MENU RESTO KAFE =====");
    System.out.println("1. Kopi Hitam - Rp 15,000");
    System.out.println("2. Cappuccino - Rp 20,000");
    System.out.println("3. Latte - Rp 22,000");
    System.out.println("4. Teh Tarik - Rp 12,000");
    System.out.println("5. Roti Bakar javier - Rp 10,000");
    System.out.println("6. Mie Goreng - Rp 18,000");
    System.out.println("===========================");
    System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static int hitungtotalharganoabsen(int pilihanmenu, int banyakitem) {
        int[] hargaitems={15000, 20000, 22000, 12000, 10000, 18000};
    
        int hargatotal=hargaitems[pilihanmenu - 1]*banyakitem;
        return hargatotal;
    }
    
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int totalHarga = 0;
            while (true) {
            System.out.print("\nNomor menu (0 = selesai): ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Jumlah item: ");
            int banyakItem = sc.nextInt();
            if (banyakItem <= 0) {
                System.out.println("Jumlah item harus lebih dari 0");
                continue;
            }
            totalHarga += hitungtotalharganoabsen(pilihanMenu, banyakItem);
        }

        }
    }


