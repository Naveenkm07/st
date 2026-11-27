package commission;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
public class CommissionTest {
    @Test
    void testMinimumValues() {
        assertEquals(
                10.0,
                Commission.calculateCommission(1, 1, 1),
                0.01
        );
    }
    // Sales exactly equal to 1000
    @Test
    void testBoundary1000() {
        assertEquals(
                100.0,
                Commission.calculateCommission(10, 10, 10),
                0.01
        );
    }
    // Sales just above 1000
    @Test
    void testAbove1000() {
        assertEquals(
                103.75,
                Commission.calculateCommission(10, 10, 11),
                0.01
        );
    }
    // Sales exactly equal to 1800
    @Test
    void testBoundary1800() {
        assertEquals(
                220.0,
                Commission.calculateCommission(18, 18, 18),
                0.01
        );
    }
    // Sales just above 1800
    @Test
    void testAbove1800() {
        assertEquals(
                225.0,
                Commission.calculateCommission(18, 18, 19),
                0.01
        );
    }
    // Maximum valid values
    @Test
    void testMaximumValues() {

        assertEquals(
                1420.0,
                Commission.calculateCommission(70, 80, 90),
                0.01
        );
    }

    // Robust test: locks below minimum
    @Test
    void testLocksBelowMinimum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Commission.calculateCommission(0, 40, 45)
        );
    }

    // Robust test: locks above maximum
    @Test
    void testLocksAboveMaximum() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Commission.calculateCommission(71, 40, 45)
        );
    }
    // Robust test: stocks above maximum
    @Test
    void testStocksAboveMaximum() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Commission.calculateCommission(35, 81, 45)
        );
    }
    // Robust test: barrels above maximum
    @Test
    void testBarrelsAboveMaximum() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Commission.calculateCommission(35, 40, 91)
        );
    }
}