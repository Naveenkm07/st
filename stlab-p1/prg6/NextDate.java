package prg6;

public class NextDate {

    public static String getNextDate(int day, int month, int year) {

        // Year validation
        if (year < 1812 || year > 2012) {
            throw new IllegalArgumentException("Invalid year");
        }

        // Month validation
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month");
        }

        int maxDays;

        // February
        if (month == 2) {

            if (isLeapYear(year)) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }

        // 30-day months
        } else if (month == 4 || month == 6
                || month == 9 || month == 11) {

            maxDays = 30;

        // 31-day months
        } else {

            maxDays = 31;
        }

        // Day validation
        if (day < 1 || day > maxDays) {
            throw new IllegalArgumentException("Invalid day");
        }

        // Next day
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

        return String.format("%02d-%02d-%04d",
                day, month, year);
    }

    // Leap year check
    private static boolean isLeapYear(int year) {

        return (year % 400 == 0)
                || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {

        System.out.println(
                getNextDate(28, 2, 2000)
        );
    }
}