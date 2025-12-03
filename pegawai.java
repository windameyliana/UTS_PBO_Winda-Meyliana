package pegawai;

public abstract class pegawai {
    protected String nama;
    protected String idPegawai;
    protected String posisi;

    public pegawai(String nama, String idPegawai, String posisi) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.posisi = posisi;
    }

    public String getNama() {
        return nama;
    }

    public String getIdPegawai() {
        return idPegawai;
    }

    public String getPosisi() {
        return posisi;
    }

    public abstract double hitungGaji();
}
