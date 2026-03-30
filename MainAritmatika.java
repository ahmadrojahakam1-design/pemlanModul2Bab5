package pemlanModul2Bab5.StaticMethod;
import java.util.Scanner;
public class MainAritmatika {
    public static void main(String[] args) {
         Scanner ms = new Scanner(System.in);

        System.out.print("masukkan nilai 1 : ");
        int nil1 = ms.nextInt();
        System.out.print("masukkan nilai 2 : ");
        int nil2 = ms.nextInt();
        Aritmatika.hitungPenjumlahan(nil1, nil2);

        System.out.print("masukkan nilai 1 : ");
        nil1 = ms.nextInt();
        System.out.print("masukkan nilai 2 : ");
        nil2 = ms.nextInt();
        Aritmatika.hitungPengurangan(nil1, nil2);

        System.out.print("masukkan nilai 1 : ");
        int value1 = ms.nextInt();
        System.out.print("masukkan nilai 2 : ");
        int value2 = ms.nextInt();
        Aritmatika.hitungPerkalian(value1, value2); 

        Aritmatika hitung = new Aritmatika();
        System.out.print("Masukkan pembilang (String): ");
        String str1 = ms.next();
        System.out.print("Masukkan penyebut (String): ");
        String str2 = ms.next();
        
        double hasilBagi = hitung.hitungPembagian(str1, str2);
        System.out.println("Hasil Pembagian adalah: " + hasilBagi);

    }
}
