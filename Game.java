public class Game {
    String nama;
    String genre;
    double harga;
    int stok;

    int totalTerjual = 0;
    int totalRating = 0;
    int jumlahRating = 0;

    boolean downloaded = false;

    public Game(String nama, String genre, double harga, int stok) {
        this.nama = nama;
        this.genre = genre;
        this.harga = harga;
        this.stok = stok;
    }

    public double getRating() {
        if (jumlahRating == 0) return 0;
        return (double) totalRating / jumlahRating;
    }
}
