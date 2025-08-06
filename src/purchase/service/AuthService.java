package purchase.service;

import purchase.model.User;
import purchase.util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private static final String USER_FILE = "user.csv";
    private static List<User>  users = new ArrayList<>();

    public AuthService() {
        loadUser();
    }

    // đọc user từ file
    private void loadUser() {
        List<String> lines = FileUtil.readFile(USER_FILE);
        for (String line : lines) {
            users.add(User.fromCSV(line));
        }
    }

    // đăng ký user mới
    public boolean register (String username, String password) {
        if (findUser(username) != null) return false;
        User newUser = new User(username, password);
        users.add(newUser);
        FileUtil.writeFile(USER_FILE, newUser.toCSV());
        return true;
    }
    // Ghi toàn bộ user vào file
    private void saveAllUsers() {
        List<String> lines = new ArrayList<>();
        for (User user : users) {
            lines.add(user.toCSV());
        }
        FileUtil.writeFile(USER_FILE, lines.toString()); // ghi đè file
    }

    // đăng nhập
    public static boolean login(String username, String password) {
        User user = findUser(username);
        return user != null && user.getPassword().equals(password);
    }

    // tìm user theo tên
    public static User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;  //  trả về đối tượng User
            }
        }
        return null;
    }

}
