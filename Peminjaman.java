public class Peminjaman {

    // ============================================
    // KODE INI MENGANDUNG 1 BUG (LOGIC ERROR)
    // Tugas : temukan baris mana yang seharusnya
    // ============================================

    public void pinjamBuku(Anggota anggota, Buku buku) {
        if (buku.getStok() > 0) {
            buku.kurangiStok();
            anggota.tambahPinjam(); // <-- BUG: baris ini tetap dieksekusi walau stok habis!
            System.out.println(anggota.getNama() + " meminjam '" + buku.getJudul() + "'");
        } else {
            System.out.println("Stok Buku" + buku.getJudul() + "pinjaman gagal untuk" + anggota.getNama());
        }
    }
}