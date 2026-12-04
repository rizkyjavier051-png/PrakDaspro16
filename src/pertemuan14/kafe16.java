package pertemuan14;

public class kafe16 {



public class KafeNoAbsen {

    public static void menu(String namapelanggan, boolean isMember) {
        System.out.println("Selamat daatang, "+namapelanggan+" !");

        if (isMember){
            System.out.println("anda adalah member. daptkan diskon 10% untuk setiap pembelian!");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        menu("andi", true);
    }
}
}