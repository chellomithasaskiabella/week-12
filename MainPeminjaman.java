public class MainPeminjaman {
    public static void main(String[] args) {
        Buku buku = new Buku("Algoritma Pemrograman", 1); // stok cuma 1
        Anggota andi = new Anggota("Andi");
        Anggota budi = new Anggota("Budi");

        Peminjaman transaksi = new Peminjaman();

        System.out.println("Stok awal '" + buku.getJudul() + "': " + buku.getStok());
        System.out.println();

        transaksi.pinjamBuku(andi, buku); // berhasil, stok jadi 0
        transaksi.pinjamBuku(budi, buku); // seharusnya GAGAL karena stok sudah habis

        System.out.println();
        System.out.println("=== Hasil Akhir ===");
        System.out.println("Stok akhir: " + buku.getStok());
        System.out.println("Jumlah pinjam Andi: " + andi.getJumlahPinjam());
        System.out.println("Jumlah pinjam Budi: " + budi.getJumlahPinjam()+ "  <-- seharusnya 0, karena stok sudah habis saat Budi coba pinjam!");
    }
}