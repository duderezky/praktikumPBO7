package TuPrakPbo7;
    import java.util.Scanner;

class DataCivitas {
    String nama;
    String npm;
    String kelas;

    
    public DataCivitas(String nama, String npm, String kelas) {
        this.nama = nama; 
        this.npm = npm;
        this.kelas = kelas;
    }

    public void tampilkanData() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class No7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Input Data Civitas & Keyword 'this' ---");
        
        System.out.print("Masukkan Nama: ");
        String inputNama = scanner.nextLine();
        
        System.out.print("Masukkan NPM: ");
        String inputNpm = scanner.nextLine();
        
        System.out.print("Masukkan Kelas: ");
        String inputKelas = scanner.nextLine();
        
        DataCivitas dataBaru = new DataCivitas(inputNama, inputNpm, inputKelas);
        
        System.out.println(" Data Yang Tersimpan ");
        dataBaru.tampilkanData();
        
        scanner.close();
    }
}
