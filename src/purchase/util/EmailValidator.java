package purchase.util;

import purchase.exception.InvalidEmailException;

public class EmailValidator {
    public static void validateEmail(String email) throws InvalidEmailException {
        if (!email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$")){
            throw new InvalidEmailException("Email không đúng định dạng");
        }

    }
}
