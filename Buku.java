
class Buku {
   String judul;
   String penulis;
   int tahun; 

    public Buku(String judul, String penulis, int tahun) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
    }

   public void LihatInformasi() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Tahun   : " + tahun);
    }
}
