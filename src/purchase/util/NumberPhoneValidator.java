package purchase.util;

import purchase.exception.InvalidPhoneException;

public class NumberPhoneValidator {
    public static void numberPhoneValidator(String phone) throws InvalidPhoneException {
        if (!phone.matches("^(\\+84|0)(3|5|7|8|9)[0-9]{8}$")) {
            throw new InvalidPhoneException("Số điện thoại không hợp lệ (phải đúng đầu số Việt Nam và có 10 chữ số).");
        }
    }
}
