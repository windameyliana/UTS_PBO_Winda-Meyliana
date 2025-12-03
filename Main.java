package app;

import pegawai.*;

public class Main {

    public static void main(String[] args) {

        // Membuat objek dengan polimorfisme
        pegawai p1 = new pegawaiTetap("Revalina", "T001", "Kasir", 5000000);
        pegawai p2 = new pegawaiHarian("Anshor", "H002", "Pramuniaga", 120, 20000);

        // Menyimpan objek dalam array polymorphism
        pegawai[] daftarPegawai = {p1, p2};

        // Menampilkan data semua pegawai
        System.out.println("===== DATA PEGAWAI TOKO =====");
        for (pegawai p : daftarPegawai) {
            System.out.println("-----------------------------");
            System.out.println("Nama Pegawai  : " + p.getNama());
            System.out.println("ID Pegawai    : " + p.getIdPegawai());
            System.out.println("Posisi        : " + p.getPosisi());
            System.out.println("Total Gaji    : Rp " + p.hitungGaji());
        }
    }
}
