package purchase.consoleui;

import purchase.exception.InvalidEmailException;
import purchase.exception.InvalidPhoneException;
import purchase.exception.InvalidUsernameException;
import purchase.service.AuthService;
import purchase.util.EmailValidator;
import purchase.util.NumberPhoneValidator;
import purchase.util.UsernameValidator;

import java.util.Scanner;

public class AuthMenu {
    private AuthService authService;
    private static Scanner scanner = new Scanner(System.in);

    public AuthMenu() {
        this.authService = new AuthService();
    }

    public void show() {
        int choice;
        do {
            System.out.println("===== MENU ĐĂNG NHẬP ====");
            System.out.println("1. Đăng nhập");
            System.out.println("2. Đăng ký");
            System.out.println("0. Thoát");
            System.out.println("-------------------------");
            System.out.print("Nhập lựa chọn: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1: login(); break;
                case 2: register(); break;
                case 0:
                    System.out.println("Thoát chương trình");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }while (true);
    }
    public void register(){
        String username;
        String password;
        //kiểm tra username
        while(true) {
            try {
                System.out.println("====MENU ĐĂNG KÝ====");
                System.out.print("username: ");
                username = scanner.next();
                if (username.isEmpty()) {
                    System.out.println("username không được để chống");
                    continue;
                }

                UsernameValidator.validate(username);

                if (authService.findUser(username) != null) {
                    System.out.println("Tên tài khoản đã tồn tại!");
                    continue;
                }
                break;
            } catch (InvalidUsernameException e) {
                System.out.println(e.getMessage());
            }
        }
        // kiểm tra password
        while(true){
            System.out.print("password: ");
            password = scanner.next();
            if (password.length() <6){
                System.out.println("Nhập mật khẩu nhiều hơn 6 ký tự");
            }else{
                break;
            }
        }

        // kiểm tra Email
        while(true){
            try {
                System.out.print("email: ");
                String email = scanner.next();
                EmailValidator.validateEmail(email);
                break;
            }catch (InvalidEmailException e){
                System.out.println(e.getMessage());
            }
        }

        // kiểm tra SĐT
        while(true){
            try {
                System.out.print("SĐT: ");
                String sdt = scanner.next();
                NumberPhoneValidator.numberPhoneValidator(sdt);
                break;
            }catch (InvalidPhoneException e){
                System.out.println(e.getMessage());
            }
        }

        // gọi phương thức đăng ký
        authService.register(username, password);
        System.out.println("Đăng ký thành công");
    }
    public void login(){
        String username;
        String password;
        while(true) {
            System.out.println("====MENU ĐĂNG NHẬP====");
            System.out.print("username: ");
            username = scanner.next();
            if (username.isEmpty()) {
                System.out.println("username không được để chống!");
                continue;
            }

            System.out.print("password: ");
            password = scanner.next();
            if (password.isEmpty()) {
                System.out.println("password không được để chống!");
                continue;
            }

            // kiểm tra xem user có tồn tại không
           /* if(authService.login(username, password)){
                System.out.println("Tài khoản không tồn tại");
                continue;
            }*/

            // kiểm tra mật khẩu
            boolean success = authService.login(username, password);
            if (success) {
                System.out.println("Đăng nhập thành công");
                System.exit(0); // đăng nhập thành công thì thoát chương trình
            }else{
                System.out.println("sai tài khoản hoặc mật khẩu");
            }


        }
    }
}
