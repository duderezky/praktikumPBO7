package TuPrakPbo7;
class Hewan {
    String jenis; 
    
    public Hewan(String jenis) {
        this.jenis = jenis;
    }
    
    public void bersuara() {
        System.out.println(jenis + " sedang bersuara.");
    }
}

public class No1 {
    public static void main(String[] args) {
        System.out.println("--- Mekanisme Kelas menjadi Objek ---");
        
        Hewan kucing = new Hewan("Kucing"); 
        Hewan anjing = new Hewan("Anjing"); 
        
        System.out.println("Objek 1: " + kucing.jenis);
        kucing.bersuara(); 
        
        System.out.println("Objek 2: " + anjing.jenis);
        anjing.bersuara(); 
    }
}

