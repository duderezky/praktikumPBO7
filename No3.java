package TuPrakPbo7;

public class No3 {
    public static int hitungTrik(int bulan, int tanggal) {
        int total = bulan + tanggal;
        int hasilAkhir = total - 114;
        return hasilAkhir;
    }

    public static void main(String[] args) {
        int bulanLahir = 1;
        int tanggalLahir = 14; 
        
        int hasil = hitungTrik(bulanLahir, tanggalLahir);
        
        System.out.println("--- Program Angka Misteri ---");
        System.out.println("Lahir Bulan: " + bulanLahir + ", Tanggal: " + tanggalLahir);
        System.out.println("Hasil akhirnya adalah: " + hasil);
    }
}

