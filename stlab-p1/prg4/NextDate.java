package prg4;

public class NextDate {

    // Returns the next date in DD-MM-YYYY format
    public static String getNextDate(int day, int month, int year) {

        // Validate year
        if (year < 1812 || year > 2012) {
            throw new IllegalArgumentException("Invalid year");
        }

        // Validate month
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month");
        }

        // Find maximum days in the given month
        int maxDays;

        if (month == 2) {

            // February
            if (isLeapYear(year)) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }

        } else if (month == 4 || month == 6
                || month == 9 || month == 11) {

            // 30-day months
            maxDays = 30;

        } else {

            // 31-day months
            maxDays = 31;
        }

        // Validate day
        if (day < 1 || day > maxDays) {
            throw new IllegalArgumentException("Invalid day");
        }

        // Calculate next date
        if (day < maxDays) {

            day++;

        } else {

            // Last day of month
            day = 1;

            if (month < 12) {

                month++;

            } else {

                // Last day of year
                month = 1;
                year++;
            }
        }

        return String.format("%02d-%02d-%04d", day, month, year);
    }

    // Check leap year
    private static boolean isLeapYear(int year) {

        return (year % 400 == 0)
                || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {

        // Example test
        System.out.println(
                "Next Date: " + getNextDate(28, 2, 2000)
        );
    }
}