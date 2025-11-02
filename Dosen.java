// Dosen.java
import java.util.ArrayList;

public class Dosen {
    private String nama;
    private String nidn;
    private ArrayList<Mahasiswa> mahasiswaBimbingan;

    public Dosen(String nama, String nidn) {
        this.nama = nama;
        this.nidn = nidn;
        this.mahasiswaBimbingan = new ArrayList<>();
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public ArrayList<Mahasiswa> getMahasiswaBimbingan() {
        return mahasiswaBimbingan;
    }

    public void addMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswaBimbingan.add(mahasiswa);
    }

    @Override
    public String toString() {
        return "Nama: " + nama + ", NIDN: " + nidn;
    }
}