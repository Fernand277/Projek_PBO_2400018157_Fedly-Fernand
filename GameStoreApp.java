import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class GameStoreApp {

    static Scanner sc = new Scanner(System.in);

    static Game[] games = new Game[100];
    static int gameCount = 0;

    static User[] users = new User[50];
    static int userCount = 0;

    static Transaksi[] transaksi = new Transaksi[500];
    static int transaksiCount = 0;

    // ================= START =================
    public static void start() {
        initGame();

        while (true) {
            System.out.println("\n=== GAME STORE ===");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Pembeli");
            System.out.println("3. Register");
            System.out.println("4. Lupa Password");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");

            int p = sc.nextInt();
            sc.nextLine();

            if (p == 1) loginAdmin();
            else if (p == 2) loginPembeli();
            else if (p == 3) register();
            else if (p == 4) lupaPassword();
            else break;
        }
    }

    // ================= ADMIN =================
    static void loginAdmin() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        if (u.equals("admin") && p.equals("123")) menuAdmin();
        else System.out.println("Login admin gagal!");
    }

    static void menuAdmin() {
        while (true) {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Lihat Game");
            System.out.println("2. Search Harga");
            System.out.println("3. Search Genre");
            System.out.println("4. Riwayat Transaksi");
            System.out.println("5. Statistik & Rating");
            System.out.println("6. Logout");
            System.out.print("Pilih: ");

            int p = sc.nextInt();
            sc.nextLine();

            if (p == 1) lihatGame();
            else if (p == 2) searchHarga();
            else if (p == 3) searchGenre();
            else if (p == 4) lihatTransaksi();
            else if (p == 5) statistik();
            else break;
        }
    }

    // ================= USER =================
    static void register() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        users[userCount++] = new User(u, p);

        try {
            FileWriter fw = new FileWriter("users.txt", true);
            fw.write(u + "," + p + "\n");
            fw.close();
        } catch (IOException e) {}

        System.out.println("Registrasi berhasil!");
    }

    static void loginPembeli() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        for (int i = 0; i < userCount; i++) {
            if (users[i].username.equals(u) && users[i].password.equals(p)) {
                menuPembeli(users[i]);
                return;
            }
        }
        System.out.println("Login gagal!");
    }

    static void lupaPassword() {
        System.out.print("Username: ");
        String u = sc.nextLine();

        for (int i = 0; i < userCount; i++) {
            if (users[i].username.equals(u)) {
                System.out.print("Password baru: ");
                users[i].password = sc.nextLine();
                System.out.println("Password direset!");
                return;
            }
        }
        System.out.println("User tidak ditemukan.");
    }

    // ================= PEMBELI =================
    static void menuPembeli(User user) {
        while (true) {
            System.out.println("\n=== MENU PEMBELI ===");
            System.out.println("1. Lihat Game");
            System.out.println("2. Search Harga");
            System.out.println("3. Search Genre");
            System.out.println("4. Tambah ke Keranjang");
            System.out.println("5. Keranjang & Checkout");
            System.out.println("6. Library");
            System.out.println("7. Logout");
            System.out.print("Pilih: ");

            int p = sc.nextInt();
            sc.nextLine();

            if (p == 1) lihatGame();
            else if (p == 2) searchHarga();
            else if (p == 3) searchGenre();
            else if (p == 4) tambahKeranjang(user);
            else if (p == 5) keranjangDanCheckout(user);
            else if (p == 6) library(user);
            else break;
        }
    }

    // ================= FITUR =================
    static void lihatGame() {
        for (int i = 0; i < gameCount; i++) {
            Game g = games[i];
            System.out.println((i + 1) + ". " + g.nama +
                    " | " + g.genre +
                    " | Rp" + (int) g.harga +
                    " | Rating " + String.format("%.1f", g.getRating()));
        }
    }

    static void searchHarga() {
        System.out.print("Min: ");
        double min = sc.nextDouble();
        System.out.print("Max: ");
        double max = sc.nextDouble();
        sc.nextLine();

        for (int i = 0; i < gameCount; i++) {
            if (games[i].harga >= min && games[i].harga <= max) {
                System.out.println(games[i].nama + " | Rp" + (int) games[i].harga);
            }
        }
    }

    static void searchGenre() {
        System.out.print("Genre: ");
        String g = sc.nextLine();

        for (int i = 0; i < gameCount; i++) {
            if (games[i].genre.equalsIgnoreCase(g)) {
                System.out.println(games[i].nama + " | Rp" + (int) games[i].harga);
            }
        }
    }

    static void tambahKeranjang(User user) {
        lihatGame();
        System.out.print("Nomor game: ");
        int i = sc.nextInt() - 1;
        sc.nextLine();

        if (i >= 0 && i < gameCount) {
            user.cart[user.cartCount++] = games[i];
            System.out.println("Masuk keranjang!");
        }
    }

    // 🔥 KERANJANG + CHECKOUT RAPI
    static void keranjangDanCheckout(User user) {
        while (true) {
            if (user.cartCount == 0) {
                System.out.println("Keranjang kosong.");
                return;
            }

            System.out.println("\n=== KERANJANG ===");
            double total = 0;
            for (int i = 0; i < user.cartCount; i++) {
                Game g = user.cart[i];
                total += g.harga;
                System.out.println((i + 1) + ". " + g.nama + " | Rp" + (int) g.harga);
            }
            System.out.println("Total: Rp" + (int) total);

            System.out.println("\n1. Hapus Item");
            System.out.println("2. Checkout");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            int p = sc.nextInt();
            sc.nextLine();

            if (p == 1) {
                System.out.print("Nomor: ");
                int h = sc.nextInt() - 1;
                sc.nextLine();
                if (h >= 0 && h < user.cartCount) {
                    for (int i = h; i < user.cartCount - 1; i++)
                        user.cart[i] = user.cart[i + 1];
                    user.cartCount--;
                }
            } else if (p == 2) {
                checkout(user);
                return;
            } else break;
        }
    }

    static void checkout(User user) {
        try {
            FileWriter fw = new FileWriter("library_" + user.username + ".txt", true);

            for (int i = 0; i < user.cartCount; i++) {
                Game g = user.cart[i];
                user.library[user.libraryCount++] = g;
                g.totalTerjual++;

                fw.write(g.nama + "\n");

                transaksi[transaksiCount++] =
                        new Transaksi(user.username, g.nama, g.genre, g.harga);
            }
            fw.close();
        } catch (IOException e) {}

        user.cartCount = 0;
        System.out.println("Checkout berhasil!");
    }

    // 🔥 LIBRARY DENGAN DOWNLOAD & RATING
    static void library(User user) {
        while (true) {
            System.out.println("\n=== LIBRARY ===");
            for (int i = 0; i < user.libraryCount; i++) {
                Game g = user.library[i];
                System.out.println((i + 1) + ". " + g.nama +
                        " | Download: " + (g.downloaded ? "YA" : "BELUM") +
                        " | Rating: " + String.format("%.1f", g.getRating()));
            }

            System.out.println("1. Download");
            System.out.println("2. Rating");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");

            int p = sc.nextInt();
            sc.nextLine();

            if (p == 1) {
                System.out.print("Nomor: ");
                int i = sc.nextInt() - 1;
                sc.nextLine();
                user.library[i].downloaded = true;
            }
            else if (p == 2) {
                System.out.print("Nomor: ");
                int i = sc.nextInt() - 1;
                System.out.print("Rating (1-5): ");
                int r = sc.nextInt();
                sc.nextLine();
                if (r >= 1 && r <= 5) {
                    user.library[i].totalRating += r;
                    user.library[i].jumlahRating++;
                }
            }
            else break;
        }
    }

    // ================= ADMIN DATA =================
    static void lihatTransaksi() {
        for (int i = 0; i < transaksiCount; i++) {
            System.out.println((i + 1) + ". " +
                    transaksi[i].pembeli + " membeli " +
                    transaksi[i].namaGame);
        }
    }

    static void statistik() {
        Game best = null;
        Game rating = null;

        for (int i = 0; i < gameCount; i++) {
            if (best == null || games[i].totalTerjual > best.totalTerjual)
                best = games[i];
            if (games[i].jumlahRating > 0 &&
                    (rating == null || games[i].getRating() > rating.getRating()))
                rating = games[i];
        }

        System.out.println("Game terlaris: " + best.nama);
        if (rating != null)
            System.out.println("Rating tertinggi: " + rating.nama +
                    " (" + String.format("%.1f", rating.getRating()) + ")");
    }

    // ================= DATA GAME =================
    static void initGame() {
        String[] nama = {
                "Shadow Rift","Neon Strike","Sky Legends","Pixel Farm","Turbo Racer",
                "Iron Valor","Mystic Woods","Cyber Assault","Dragon Fall","Night Hunter",
                "Star Odyssey","Blade Arena","Galaxy Siege","Dungeon Echo","Quantum Rush",
                "Street Fury","Ocean Quest","Desert Storm","Frozen Realm","Robo Clash",
                "Magic Academy","Zombie Protocol","Final Bastion","Speed Horizon",
                "Lost Kingdom","Mecha Wars","Dark Signal","Island Survival",
                "Phantom Ops","Solar Frontier"
        };

        String[] genre = {"Action","RPG","FPS","Indie","Simulation","Sports"};

        for (int i = 0; i < nama.length; i++) {
            games[gameCount++] = new Game(
                    nama[i],
                    genre[i % genre.length],
                    Math.random() * 300000,
                    10
            );
        }
    }
}
