public class Anggota {
    private String nama;
    private int jumlahPinjam = 0;

    public Anggota(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void tambahPinjam() {
        jumlahPinjam++;
    }

    public int getJumlahPinjam() {
        return jumlahPinjam;
    }
}
