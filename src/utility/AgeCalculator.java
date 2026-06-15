package utility;

import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator {
    
    /**
     * Calculates age from date of birth components.
     * @param year  Year of birth (e.g. 2000)
     * @param month Month of birth (1-12)
     * @param day   Day of birth (1-31)
     * @return Age in years
     */
    public static int calculateAge(int year, int month, int day) {
        LocalDate today = LocalDate.now();
        LocalDate birthDate = LocalDate.of(year, month, day);
        return Period.between(birthDate, today).getYears();
    }
}