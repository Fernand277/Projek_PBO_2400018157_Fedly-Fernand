public class User {
    String username;
    String password;

    Game[] cart = new Game[50];
    int cartCount = 0;

    Game[] library = new Game[100];
    int libraryCount = 0;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
