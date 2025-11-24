package TuPrakPbo7;

public class No2 {
    public static int hitungKelilingPersegi(int sisi) {
        int keliling = 4 * sisi;
        return keliling;
    }

    public static void main(String[] args) {
        int panjangSisi = 12;
        
        int hasilKeliling = hitungKelilingPersegi(panjangSisi); 
        
        System.out.println("--- Hitung Keliling Persegi ---");
        System.out.println("Sisi persegi: " + panjangSisi);
        System.out.println("Keliling persegi adalah: " + hasilKeliling);
    }
}

