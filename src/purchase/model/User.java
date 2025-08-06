package purchase.model;

public class User {
    private String username;
    private String password;

    public User(String name, String password) {
        this.username = name;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String toCSV() {
        return username + "," + password;
    }

    public static User fromCSV(String line) {
        String[] parts = line.split(",");
        return new User(parts[0], parts[1]);
    }
}
