import java.util.*;

// ============================================================================
// EXPERIMENT 4: NextDate Function - Equivalence Class Partitioning (Page 21-29 of Lab Manual)
// Program: NextDate.java
// Objective: Implement NextDate function and analyze using Equivalence Class Testing:
//   i) Weak Normal Equivalence Class Testing
//   ii) Strong Normal Equivalence Class Testing
//   iii) Weak Robust Equivalence Class Testing
//   iv) Strong Robust Equivalence Class Testing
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
        // INPUT VALIDATION: Check if day, month, year are within valid ranges
        // ====================================================================
        if (d > 31 || d < 1 || m > 12 || m < 1 || y < 1821 || y > 2021) {
            return ("Invalid date!");
        }

        // ====================================================================
        // Handle months with 30 days (April, June, September, November) and February
        // ====================================================================
        else if (m == 2 || m == 4 || m == 6 || m == 9 || m == 11) {

            // Day 31 is invalid for these months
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

                    // Last day of February in leap year
                    if (d == 29) {
                        nd = 1;
                        nm = 3;
                        ny = y;
                        return("The next date is: " + nd + "-" + nm + "-" + ny);
                    }

                    // Not last day, just increment day
                    else {
                        nd = ++d;
                        nm = 2;
                        ny = y;
                        return("The next date is: " + nd + "-" + nm + "-" + ny);
                    }
                }

                // Non-leap year: February has 28 days
                else {

                    if (d > 28) {
                        return("Invalid date!");
                    }

                    // Last day of February in non-leap year
                    if (d == 28) {
                        nd = 1;
                        nm = 3;
                        ny = y;
                        return("The next date is: " + nd + "-" + nm + "-" + ny);
                    }

                    // Not last day, just increment day
                    else {
                        nd = ++d;
                        nm = 2;
                        ny = y;
                        return("The next date is: " + nd + "-" + nm + "-" + ny);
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
                    return("The next date is: " + nd + "-" + nm + "-" + ny);
                }

                // Not last day, just increment day
                else {
                    nd = ++d;
                    nm = m;
                    ny = y;
                    return("The next date is: " + nd + "-" + nm + "-" + ny);
                }
            }
        }

        // ====================================================================
        // Handle 31-day months (January, March, May, July, August, October, December)
        // ====================================================================
        else {

            // Last day of 31-day month (not December)
            if (d == 31 && m != 12) {
                nd = 1;
                nm = ++m;
                ny = y;
                return("The next date is: " + nd + "-" + nm + "-" + ny);

            // Last day of year (December 31)
            } else if (d == 31 && m == 12) {
                nd = 1;
                nm = 1;
                ny = ++y;
                return("The next date is: " + nd + "-" + nm + "-" + ny);

            // Not last day, just increment day
            } else {
                nd = ++d;
                nm = m;
                ny = y;
                return("The next date is: " + nd + "-" + nm + "-" + ny);
            }
        }
    }

    /**
     * Checks if a given year is a leap year.
     *
     * Leap year rules:
     *   - Divisible by 400: leap year
     *   - Divisible by 100 but not 400: not a leap year
     *   - Divisible by 4 but not 100: leap year
     *   - Otherwise: not a leap year
     *
     * @param year the year to check
     * @return true if leap year, false otherwise
     */
    public static boolean checkLeapYear(int year) {

        // Divisible by 400: leap year
        if (year % 400 == 0) {
            return true;

        // Divisible by 100 but not 400: not a leap year
        } else if (year % 100 == 0) {
            return false;

        // Divisible by 4 but not 100: leap year
        } else if (year % 4 == 0) {
            return true;

        // Otherwise: not a leap year
        } else {
            return false;
        }
    }
}

// ============================================================================
// JUnit Test Cases for NextDate (Equivalence Class Testing)
// These tests should be in separate files: WN_ECT.java, SN_ECT.java, WR_ECT.java, SR_ECT.java
// ============================================================================

/*
import static org.junit.Assert.*;
import org.junit.Test;

public class WN_ECT {
    @Test
    public void test1() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(14, 6, 2000), "The next date is: 15-6-2000");
    }
}

public class SN_ECT {
    @Test
    public void test1() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(14, 6, 2000), "The next date is: 15-6-2000");
    }
}

public class WR_ECT {
    @Test
    public void test1() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 6, 2001), "The next date is: 16-6-2001");
    }
    @Test
    public void test2() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(0, 6, 1822), "Invalid date!");
    }
    @Test
    public void test3() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 13, 1921), "Invalid date!");
    }
    @Test
    public void test4() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 6, 2028), "Invalid date!");
    }
}

public class SR_ECT {
    @Test
    public void test1() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 6, 2001), "The next date is: 16-6-2001");
    }
    @Test
    public void test2() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(0, 6, 1822), "Invalid date!");
    }
    @Test
    public void test3() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 13, 1921), "Invalid date!");
    }
    @Test
    public void test4() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(15, 6, 2028), "Invalid date!");
    }
    @Test
    public void test5() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(0, 13, 2021), "Invalid date!");
    }
    @Test
    public void test6() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(41, 1, 1785), "Invalid date!");
    }
    @Test
    public void test7() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(5, 15, 2112), "Invalid date!");
    }
    @Test
    public void test8() {
        NextDate d1 = new NextDate();
        assertEquals(d1.nextDate(46, 19, 1512), "Invalid date!");
    }
}
*/