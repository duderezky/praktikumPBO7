package TuPrakPbo7;
   
class CivitasAkademika {
    String nama;

    public CivitasAkademika(String nama) {
        this.nama = nama;
    }

    public void tampilkanStatus(String status) {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
        System.out.println("Hubungan: Kelas " + status + " mewarisi dari CivitasAkademika.");
    }
}

class Dosen extends CivitasAkademika {
    public Dosen(String nama) {
        super(nama);
    }
    public void info() {
        super.tampilkanStatus("Dosen (Class Dosen)");
    }
}

class Mahasiswa extends CivitasAkademika {
    public Mahasiswa(String nama) {
        super(nama);
    }
    public void info() {
        super.tampilkanStatus("Mahasiswa (Class Mahasiswa)");
    }
}

class Staff extends CivitasAkademika {
    public Staff(String nama) {
        super(nama);
    }
    public void info() {
        super.tampilkanStatus("Staff (Class Staff)");
    }
}

public class No6 {
    public static void main(String[] args) {
        System.out.println("--- Civitas Akademika Fakultas Teknik ---");
        
        Dosen dsn = new Dosen("Dr. Fatimah");
        Mahasiswa mhs = new Mahasiswa("Rio Pratama");
        Staff stf = new Staff("Pak Slamet");

        dsn.info();
        System.out.println("--------------------");
        mhs.info();
        System.out.println("--------------------");
        stf.info();
    }
}
