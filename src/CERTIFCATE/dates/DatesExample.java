package CERTIFCATE.dates;

import java.time.LocalDate;
import java.time.Period;

public class DatesExample {
    public static void main(String[] args) {
        plusWeeksMonthsNegative();

        LocalDate today = LocalDate.of(2025, 4, 14);
        LocalDate result = today.minus(Period.ofWeeks(1)); // or today.minusWeeks(1)

        System.out.println("Today: " + today);
        System.out.println("One week earlier: " + result);
    }

    private static void plusWeeksMonthsNegative() {
        LocalDate date = LocalDate.of(2025, 1, 1);

        // Add -1 day (same as minusDays(1))
        LocalDate result = date.plusMonths(4).plusWeeks(1).plusDays(-4);

        System.out.println("Original: " + date);   // 2025-04-14
        System.out.println("Result:   " + result); // 2025-04-13
    }
}
