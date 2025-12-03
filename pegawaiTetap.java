package pegawai;

public class pegawaiTetap extends pegawai {

    private double gajiBulanan;

    public pegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {
        super(nama, idPegawai, posisi);
        this.gajiBulanan = gajiBulanan;
    }

    @Override
    public double hitungGaji() {
        return gajiBulanan;
    }
}
