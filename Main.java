// Main.java
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Mahasiswa> listMahasiswa = new ArrayList<>();
        ArrayList<Dosen> listDosen = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nMenu SIAK:");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tambah Dosen dan Pilih Mahasiswa yang Dibimbing");
            System.out.println("3. Lihat Dosen yang Membimbing Mahasiswa Tertentu");
            System.out.println("4. Keluar");
            System.out.print("Pilih opsi: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                // Tambah Mahasiswa
                System.out.print("Masukkan Nama Mahasiswa: ");
                String nama = sc.nextLine();
                System.out.print("Masukkan NIM Mahasiswa: ");
                String nim = sc.nextLine();
                Mahasiswa m = new Mahasiswa(nama, nim);
                listMahasiswa.add(m);
                System.out.println("Mahasiswa berhasil ditambahkan: " + m);

            } else if (choice == 2) {
                // Tambah Dosen dan Assign Mahasiswa
                System.out.print("Masukkan Nama Dosen: ");
                String nama = sc.nextLine();
                System.out.print("Masukkan NIDN Dosen: ");
                String nidn = sc.nextLine();
                Dosen d = new Dosen(nama, nidn);

                System.out.println("Daftar Mahasiswa yang tersedia:");
                for (int i = 0; i < listMahasiswa.size(); i++) {
                    System.out.println((i + 1) + ". " + listMahasiswa.get(i));
                }

                System.out.print("Masukkan NIM mahasiswa yang ingin dibimbing (pisah dengan koma jika lebih dari satu): ");
                String nims = sc.nextLine();
                String[] nimArray = nims.split(",");
                for (String nim : nimArray) {
                    nim = nim.trim();
                    boolean found = false;
                    for (Mahasiswa m : listMahasiswa) {
                        if (m.getNim().equals(nim)) {
                            d.addMahasiswa(m);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
                    }
                }
                listDosen.add(d);
                System.out.println("Dosen berhasil ditambahkan: " + d);
                System.out.println("Mahasiswa yang dibimbing: " + d.getMahasiswaBimbingan());

            } else if (choice == 3) {
                // Cari Dosen untuk Mahasiswa
                System.out.print("Masukkan NIM Mahasiswa: ");
                String nim = sc.nextLine();
                Mahasiswa target = null;
                for (Mahasiswa m : listMahasiswa) {
                    if (m.getNim().equals(nim)) {
                        target = m;
                        break;
                    }
                }
                if (target == null) {
                    System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
                } else {
                    boolean found = false;
                    for (Dosen d : listDosen) {
                        if (d.getMahasiswaBimbingan().contains(target)) {
                            System.out.println("Dosen yang membimbing: " + d);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Tidak ada dosen yang membimbing mahasiswa ini.");
                    }
                }

            } else if (choice == 4) {
                System.out.println("Keluar dari program.");
                break;
            } else {
                System.out.println("Opsi tidak valid.");
            }
        }
        sc.close();
    }
}