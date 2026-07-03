public class LatihanDebug_0_ADABUG {
    public static void main(String[] args) {
        int[] stokBuku = {5, 3, 0, 8};
        String judul = "Jisoo"; //(null nya diganti "Jisoo" atau diberi judul)

        for (int i = 0; i < stokBuku.length; i++) {          //bug 1  (di = karena kalau <= itu hasil akhirnya tidak terbaca karena jumlah index hanya 3 jika kita tetep pakai <= codenya memanggil sampai 4) padahal di bacanya iyu mulai 0,1,2,3.        
            System.out.println("Stok ke-" + i + ": " + stokBuku[i]);    //bug 2  (kurang titik koma)
        }

        boolean stokHabis = false;
        if (stokHabis) {                            //bug 3    (untuk membandingkan nilai)   bisa pakai "==" dua atau duhapus "= true"  
            System.out.println("Stok habis");
        } else {
            System.out.println("Stok tersedia");
        }

        System.out.println(judul.length());  // BONUS: akan NullPointerException (null nya diganti "Jisoo" atau diberi judul)
    }
}