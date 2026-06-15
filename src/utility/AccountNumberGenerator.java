package utility;

public class AccountNumberGenerator {

    public static String generate(
            String branchCode,
            int year,
            int sequence) {

        return String.format(
                "%s-%d-%06d",
                branchCode,
                year,
                sequence);
    }
}