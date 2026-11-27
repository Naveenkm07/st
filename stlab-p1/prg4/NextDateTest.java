package prg4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class NextDateTest {

    // ==================================================
    // WEAK NORMAL EQUIVALENCE CLASS TESTING
    // ==================================================

    // Normal date
    @Test
    void testNormalDate() {

        assertEquals(
                "16-05-2000",
                NextDate.getNextDate(15, 5, 2000)
        );
    }

    // Last day of a 30-day month
    @Test
    void testEndOf30DayMonth() {

        assertEquals(
                "01-05-2000",
                NextDate.getNextDate(30, 4, 2000)
        );
    }

    // Last day of a 31-day month
    @Test
    void testEndOf31DayMonth() {

        assertEquals(
                "01-06-2000",
                NextDate.getNextDate(31, 5, 2000)
        );
    }


    // ==================================================
    // STRONG NORMAL EQUIVALENCE CLASS TESTING
    // ==================================================

    // Leap year February
    @Test
    void testLeapYearFebruary() {

        assertEquals(
                "29-02-2000",
                NextDate.getNextDate(28, 2, 2000)
        );
    }

    // Non-leap year February
    @Test
    void testNonLeapYearFebruary() {

        assertEquals(
                "01-03-2001",
                NextDate.getNextDate(28, 2, 2001)
        );
    }

    // Last day of the year
    @Test
    void testEndOfYear() {

        assertEquals(
                "01-01-2001",
                NextDate.getNextDate(31, 12, 2000)
        );
    }


    // ==================================================
    // WEAK ROBUST EQUIVALENCE CLASS TESTING
    // ==================================================

    // Day below minimum
    @Test
    void testDayBelowMinimum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(0, 5, 2000)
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

    // Year below minimum
    @Test
    void testYearBelowMinimum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(10, 5, 1811)
        );
    }


    // ==================================================
    // STRONG ROBUST EQUIVALENCE CLASS TESTING
    // ==================================================

    // Day above maximum
    @Test
    void testDayAboveMaximum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(32, 5, 2000)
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

    // Year above maximum
    @Test
    void testYearAboveMaximum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(10, 5, 2013)
        );
    }

    // Invalid February date
    @Test
    void testInvalidFebruaryDate() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(30, 2, 2001)
        );
    }

    // Invalid day in a 30-day month
    @Test
    void testInvalidDayFor30DayMonth() {

        assertThrows(
                IllegalArgumentException.class,
                () -> NextDate.getNextDate(31, 4, 2000)
        );
    }
}