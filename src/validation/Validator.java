package validation;

public class Validator {

    public static boolean isValidName(String name) {
        return name.matches("^[A-Za-z]{2,30}$");
    }

    public static boolean isValidNIN(String nin) {
        return nin.matches("^[A-Z0-9]{14}$");
    }

    public static boolean isValidEmail(String email) {
        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("^\\+256\\d{9}$");
    }

    public static boolean isValidPin(String pin) {

        if (!pin.matches("\\d{4,6}")) {
            return false;
        }

        return !pin.matches("(\\d)\\1+");
    }
}