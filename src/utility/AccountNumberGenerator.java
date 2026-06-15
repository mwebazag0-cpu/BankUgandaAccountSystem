package utility;

import java.time.Year;

public class AccountNumberGenerator {
    
    private static int counter = 1;
    
    /**
     * Generates account number in format: BRANCHCODE-YYYY-xxxxxx
     * Example: KLA-2026-000142
     */
    public static String generate(String branchCode) {
        String year = String.valueOf(Year.now().getValue());
        String sequential = String.format("%06d", counter++);
        return branchCode + "-" + year + "-" + sequential;
    }
    
    /**
     * Resets the counter (useful for testing).
     */
    public static void resetCounter() {
        counter = 1;
    }
    
    /**
     * Sets the counter to a specific value (for database sync).
     */
    public static void setCounter(int value) {
        counter = value;
    }
}