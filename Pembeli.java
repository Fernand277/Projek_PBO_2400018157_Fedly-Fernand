public class Pembeli {
    String username;
    String password;
    String nama;

    CartItem[] keranjang = new CartItem[50];
    int jumlahKeranjang = 0;

    LibraryItem[] library = new LibraryItem[100];
    int jumlahLibrary = 0;

    public Pembeli(String username, String password, String nama) {
        this.username = username;
        this.password = password;
        this.nama = nama;
    }
}
