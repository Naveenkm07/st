import java.util.Scanner;

// ============================================================================
// EXPERIMENT 6: NextDate Function - White Box Testing (Page 37-39 of Lab Manual)
// Program: NextDate.java
// Objective: Demonstrate white box testing techniques using JUnit and ECLEMMA:
//   - Statement Coverage
//   - Decision/Branch Coverage
//   - Condition Coverage
//
// Input domain:
//   Day:   1 <= d <= 31
//   Month: 1 <= m <= 12
//   Year: 1821 <= y <= 2021
// ============================================================================

public class NextDate {

    /**
     * Returns the next date in DD-MM-YYYY format for the given date.
     *
     * @param d day
     * @param m month
     * @param y year
     * @return next date string or "Invalid date!" if input is invalid
     */
    public String nextDate(int d, int m, int y) {

        int nd, nm, ny;  // next day, next month, next year

        // ====================================================================
        // STATEMENT 1: Input validation
        // Check if day, month, year are within valid ranges
        // ====================================================================
        if (d > 31 || d < 1 || m > 12 || m < 1 || y < 1821 || y > 2021) {
            return ("Invalid date!");
        }

        // ====================================================================
        // STATEMENT 2: Handle 30-day months and February
        // Months: April(4), June(6), September(9), November(11) have 30 days
        // February(2) has 28 or 29 days depending on leap year
        // ====================================================================
        else if (m == 2 || m == 4 || m == 6 || m == 9 || m == 11) {

            // Day 31 is invalid for 30-day months and February
            if (d == 31) {
                return("Invalid date!");
            }

            // February handling
            else if (m == 2) {

                // Check if leap year
                if (checkLeapYear(y)) {

                    // Leap year: February has 29 days
                    if (d > 29) {
                        return("Invalid date!");
                    }

                    // Last day of February in leap year (Feb 29)
                    if (d == 29) {
                        nd = 1;
                        nm = 3;
                        ny = y;
                        // Fall through to return at end of method
                    }
                    else {
                        // Not last day, just increment day
                        nd = ++d;
                        nm = 2;
                        ny = y;
                    }
                }

                // Non-leap year: February has 28 days
                else {

                    if (d > 28) {
                        return("Invalid date!");
                    }

                    // Last day of February in non-leap year (Feb 28)
                    if (d == 28) {
                        nd = 1;
                        nm = 3;
                        ny = y;
                    }
                    else {
                        // Not last day, just increment day
                        nd = ++d;
                        nm = 2;
                        ny = y;
                    }
                }
            }

            // 30-day months (April, June, September, November)
            else {

                // Last day of 30-day month
                if (d == 30) {
                    nd = 1;
                    nm = ++m;
                    ny = y;
                }
                else {
                    // Not last day, just increment day
                    nd = ++d;
                    nm = m;
                    ny = y;
                }
            }
        }

        // ====================================================================
        // STATEMENT 3: Handle 31-day months
        // Months: January(1), March(3), May(5), July(7), August(8),
        // October(10), December(12) have 31 days
        // ====================================================================
        else {

            // Last day of 31-day month (not December)
            if (d == 31 && m != 12) {
                nd = 1;
                nm = ++m;
                ny = y;
            }
            // Last day of year (December 31)
            else if (d == 31 && m == 12) {
                nd = 1;
                nm = 1;
                ny = ++y;
            }
            // Not last day, just increment day
            else {
                nd = ++d;
                nm = m;
                ny = y;
            }
        }

        // Return the formatted next date
        return("The next date is: " + nd + "-" + nm + "-" + ny);
    }

    /**
     * Checks if a given year is a leap year.
     *
     * Leap year rules (condition coverage points):
     *   - year % 400 == 0: leap year
     *   - year % 100 == 0: not leap year (unless divisible by 400)
     *   - year % 4 == 0: leap year (unless divisible by 100)
     *   - otherwise: not leap year
     *
     * @param year the year to check
     * @return true if leap year, false otherwise
     */
    public static boolean checkLeapYear(int year) {

        // Condition: year divisible by 400
        if (year % 400 == 0) {
            return true;

        // Condition: year divisible by 100 (but not 400, since above check failed)
        } else if (year % 100 == 0) {
            return false;

        // Condition: year divisible by 4 (but not 100)
        } else if (year % 4 == 0) {
            return true;

        // Condition: year not divisible by 4
        } else {
            return false;
        }
    }
}

// ============================================================================
// JUnit Test Cases for NextDate (White Box Coverage)
// These tests should be in a separate file: NextDateCoverageTest.java
// ============================================================================

/*
import static org.junit.Assert.*;
import org.junit.Test;

public class NextDateCoverageTest {

    // Statement coverage - normal date increment
    @Test
    public void testNormalDate() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(14, 6, 2000), "The next date is: 15-6-2000");
    }

    // Statement coverage - leap year February 29 to March 1
    @Test
    public void testLeapYearFeb29() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(29, 2, 2000), "The next date is: 1-3-2000");
    }

    // Statement coverage - end of year December 31
    @Test
    public void testEndOfYear() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(31, 12, 2000), "The next date is: 1-1-2001");
    }

    // Statement coverage - invalid date
    @Test
    public void testInvalidDate() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(32, 1, 2000), "Invalid date!");
    }

    // Branch coverage - leap year check (divisible by 400)
    @Test
    public void testLeapDiv400() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(28, 2, 2000), "The next date is: 29-2-2000");
    }

    // Branch coverage - leap year check (divisible by 4 not 100)
    @Test
    public void testLeapDiv4() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(28, 2, 2004), "The next date is: 29-2-2004");
    }

    // Branch coverage - century non-leap year (divisible by 100 not 400)
    @Test
    public void testCenturyNonLeap() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(28, 2, 1900), "The next date is: 1-3-1900");
    }

    // Condition coverage - day below minimum
    @Test
    public void testDayBelowMin() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(0, 6, 1822), "Invalid date!");
    }

    // Condition coverage - month above maximum
    @Test
    public void testMonthAboveMax() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 13, 1921), "Invalid date!");
    }

    // Condition coverage - year above maximum
    @Test
    public void testYearAboveMax() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 6, 2028), "Invalid date!");
    }

    // Condition coverage - multiple invalid inputs
    @Test
    public void testMultipleInvalid() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(0, 13, 2021), "Invalid date!");
    }
}
*/