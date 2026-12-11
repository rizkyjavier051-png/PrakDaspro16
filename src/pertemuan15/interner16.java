package pertemuan15;
import java.util.Scanner;
public class interner16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double[] uji=new double[5];
        int gagal=0;
        double rata;
        String status;

        for (int i = 0; i < 5; i++) {
            System.out.println("hasil uji ke-"+(i+1)+ ":");
            uji[i]=sc.nextInt();
            
            if (uji[i]==0) {
                gagal++;
            }
        }
        rata=hitungratarata(uji, gagal);
        status=tentukanstatus(rata);

        System.out.println("uji gagal :"+gagal);
        System.out.println("rata-rata :"+rata);
        System.out.println("status :"+status);
    }

    static double hitungratarata(double[] uji,int gagal){
        double total=0, hasil=0;
        for (int i = 0; i < 5; i++) {
            total += uji[i];   
        }
        if (gagal<5) {
            hasil= total / (5-gagal);
        }
        return hasil;
    }
    static String tentukanstatus(double rata) {
        if (rata>=20) {
            return"layak";
        } else {
            return"tidaklayak";
        }
    }
}
