package pegawai;

public class pegawaiHarian extends pegawai {
    private int jamKerja;
    private double upahPerJam;

    public pegawaiHarian(String nama, String idPegawai, String posisi, int jamKerja, double upahPerJam) {
        super(nama, idPegawai, posisi);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double hitungGaji() {
        return jamKerja * upahPerJam;
    }
}
