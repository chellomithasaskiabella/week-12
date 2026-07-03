import java.util.ArrayList;
import java.util.List;


public class Main{

    public static void main(String[] args) {

        List<Buku> daftarBuku = new ArrayList<>();
        daftarBuku.add(new Buku("Pemrograman 2 ", 4));
        daftarBuku.add(new Buku("Dongeng ", 2));
        daftarBuku.add(new Buku("Jurnal ", 5));
        
        BukuFileIO.simpanKeFile(daftarBuku, "Data_buku.txt");

        List<Buku> hasilBacaBuku = BukuFileIO.bacaDariFile("Data_buku.txt");
        for(Buku b : hasilBacaBuku) {
            System.out.println("Judul " + b.getJudul() + " - " + "Stok " + b.getStok());
        }
    }
}