package prg6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class NextDateTest {

    // =========================================
    // STATEMENT COVERAGE
    // =========================================

    // Normal date
    @Test
    void testNormalDate() {

        assertEquals(
                "16-05-2000",
                NextDate.getNextDate(15, 5, 2000)
        );
    }

    // February - leap year
    @Test
    void testLeapYear() {

        assertEquals(
                "29-02-2000",
                NextDate.getNextDate(28, 2, 2000)
        );
    }

    // February - non leap year
    @Test
    void testNonLeapYear() {

        assertEquals(
                "01-03-2001",
                NextDate.getNextDate(28, 2, 2001)
        );
    }

    // 30-day month
    @Test
    void testThirtyDayMonth() {

        assertEquals(
                "01-05-2000",
                NextDate.getNextDate(30, 4, 2000)
        );
    }

    // 31-day month
    @Test
    void testThirtyOneDayMonth() {

        assertEquals(
                "01-06-2000",
                NextDate.getNextDate(31, 5, 2000)
        );
    }

    // Last day of year
    @Test
    void testEndOfYear() {

        assertEquals(
                "01-01-2001",
                NextDate.getNextDate(31, 12, 2000)
        );
    }


    // =========================================
    // DECISION / BRANCH COVERAGE
    // =========================================

    // Year below minimum
    @Test
    void testYearBelowMinimum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(10, 5, 1811)
        );
    }

    // Year above maximum
    @Test
    void testYearAboveMaximum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(10, 5, 2013)
        );
    }

    // Month below minimum
    @Test
    void testMonthBelowMinimum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(10, 0, 2000)
        );
    }

    // Month above maximum
    @Test
    void testMonthAboveMaximum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(10, 13, 2000)
        );
    }

    // Day below minimum
    @Test
    void testDayBelowMinimum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(0, 5, 2000)
        );
    }

    // Day above maximum
    @Test
    void testDayAboveMaximum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(32, 5, 2000)
        );
    }

    // Invalid February date
    @Test
    void testInvalidFebruary() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(30, 2, 2001)
        );
    }


    // =========================================
    // CONDITION COVERAGE
    // =========================================

    // Year divisible by 400
    @Test
    void testYearDivisibleBy400() {

        assertEquals(
                "29-02-2000",
                NextDate.getNextDate(28, 2, 2000)
        );
    }

    // Year divisible by 4 but not 100
    @Test
    void testYearDivisibleBy4() {

        assertEquals(
                "29-02-2004",
                NextDate.getNextDate(28, 2, 2004)
        );
    }

    // Year divisible by 100 but not 400
    @Test
    void testCenturyNonLeapYear() {

        assertEquals(
                "01-03-1900",
                NextDate.getNextDate(28, 2, 1900)
        );
    }

    // Day is less than maxDays
    @Test
    void testDayBeforeLastDay() {

        assertEquals(
                "16-05-2000",
                NextDate.getNextDate(15, 5, 2000)
        );
    }

    // Day equals maxDays
    @Test
    void testDayAtMaximum() {

        assertEquals(
                "01-06-2000",
                NextDate.getNextDate(31, 5, 2000)
        );
    }

    // Month less than 12
    @Test
    void testMonthLessThan12() {

        assertEquals(
                "01-06-2000",
                NextDate.getNextDate(31, 5, 2000)
        );
    }

    // Month equal to 12
    @Test
    void testMonth12() {

        assertEquals(
                "01-01-2001",
                NextDate.getNextDate(31, 12, 2000)
        );
    }
}