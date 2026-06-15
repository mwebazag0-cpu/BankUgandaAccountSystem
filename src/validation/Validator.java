package validation;

public class Validator {
    
    /**
     * Validates that a name contains only letters and is 2-30 characters.
     */
    public static boolean isValidName(String name) {
        if (name == null) return false;
        return name.trim().matches("[a-zA-Z]{2,30}");
    }
    
    /**
     * Validates NIN: exactly 14 alphanumeric characters, uppercase.
     */
    public static boolean isValidNIN(String nin) {
        if (nin == null) return false;
        return nin.trim().matches("[A-Z0-9]{14}");
    }
    
    /**
     * Validates email format.
     */
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.trim().matches(regex);
    }
    
    /**
     * Validates Ugandan phone number: +256 followed by 9 digits.
     */
    public static boolean isValidUgandaPhone(String phone) {
        if (phone == null) return false;
        return phone.trim().matches("\\+256\\d{9}");
    }
    
    /**
     * Validates PIN: 4-6 digits, not all identical.
     */
    public static boolean isValidPIN(String pin) {
        if (pin == null) return false;
        if (!pin.matches("\\d{4,6}")) return false;
        // Check not all identical
        return !pin.matches("(\\d)\\1{3,5}");
    }
    
    /**
     * Validates age range: 18-75 inclusive.
     */
    public static boolean isValidAge(int age) {
        return age >= 18 && age <= 75;
    }
    
    /**
     * Validates student age range: 18-25 inclusive.
     */
    public static boolean isValidStudentAge(int age) {
        return age >= 18 && age <= 25;
    }
    
    /**
     * Validates deposit amount is positive.
     */
    public static boolean isValidDeposit(double amount) {
        return amount > 0;
    }
}