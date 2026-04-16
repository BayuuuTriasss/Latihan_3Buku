public class BukuMain {
    public static void main(String[] args) {
        Buku book1 = new Buku("Matahari ", "Tere Liye ", 2024 );
        Buku book2 = new Buku("Bulan ", "Tere Liye ", 2020 );

        book1.LihatInformasi();
        System.out.println("");
        book2.LihatInformasi();
    }
}
