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
            menu("andi", true);

            System.out.println("masukkan nomor menu yang ingin anda pesan: ");
            int pilihanmenu = sc.nextInt();
            System.out.println("masukkan jumlah item yang ingin dipesan: ");
            int banyakitem=sc.nextInt();

            int totalbayar=hitungtotalharganoabsen(pilihanmenu, banyakitem);
            System.out.println("total harga untuk pesanan anda: Rp" +totalbayar);
        }
    }


