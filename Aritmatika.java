package pemlanModul2Bab5.StaticMethod;

public class Aritmatika {
    public static void hitungPenjumlahan (int a, int b) {

        hitungPerkalian(a, b);
        int nilai = a+b;
        System.out.println("Nilai Penjumlahan adalah: " + nilai);
    }

    public static void hitungPerkalian(int a, int b) {

        int nilai = a*b;
        System.out.println("Nilai Perkalian adalah: " + nilai);
    }

    public static void hitungPengurangan(int a, int b) {
        
        int nilai = a-b;
        System.out.println("Nilai Pengurangan adalah: " + nilai);
    }

    public double hitungPembagian(String nil, String nil2) {
        
        double angka1 = Double.parseDouble(nil);
        double angka2 = Double.parseDouble(nil2);
        
        return angka1 / angka2;
    }
}
