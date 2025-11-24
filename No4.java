package TuPrakPbo7;

    class SumpahPemuda {
    String kalimatAwal; 

    public SumpahPemuda() {
        this.kalimatAwal = "Kami putra dan putri Indonesia"; 
    }

    public void tampilkanLanjutan() {
        String kalimatLanjutan = " menjunjung bahasa persatuan, bahasa Indonesia.";
        System.out.println(this.kalimatAwal + kalimatLanjutan); 
    }
}

public class No4 {
    public static void main(String[] args) {
        System.out.println("--- Program Teks Sumpah Pemuda ---");
        SumpahPemuda sumpah = new SumpahPemuda(); 
        
        sumpah.tampilkanLanjutan();
    }
}
