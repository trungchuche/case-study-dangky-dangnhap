package purchase.util;

import purchase.exception.InvalidUsernameException;

public class UsernameValidator {
    public static void validate(String username) throws InvalidUsernameException {
        if (!username.matches("^[a-zA-Z0-9]+$")){
            throw new InvalidUsernameException("Usename không được chứa ký tự đặc biệt.");
        }
        if (username.length() >50){
            throw new InvalidUsernameException("Tên không được vượt quá 50 ký tự");
        }
    }
}
