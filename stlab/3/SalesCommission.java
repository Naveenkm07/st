import java.util.Scanner;

// ============================================================================
// EXPERIMENT 3: Sales Commission Problem - Boundary Value Analysis (Page 16-20 of Lab Manual)
// Program: SalesCommission.java
// Objective: Implement commission calculation and analyze using Boundary Value Testing:
//   i) Normal Boundary Value Testing
//   ii) Robust Boundary Value Testing
//   iii) Worst-Case Boundary Value Testing
//   iv) Robust Worst-Case Boundary Value Testing
//
// Commission Rules:
//   Price per lock   = $45.0
//   Price per stock  = $30.0
//   Price per barrel = $25.0
//   Commission tiers:
//     Sales <= 1000:  10% of sales
//     Sales > 1000 and <= 1800: 10% of first 1000 + 15% of excess
//     Sales > 1800:   10% of first 1000 + 15% of next 800 + 20% of excess
// ============================================================================

public class SalesCommission {

    // Price per lock
    private static final double LOCK_PRICE = 45.0;

    // Price per stock
    private static final double STOCK_PRICE = 30.0;

    // Price per barrel
    private static final double BARREL_PRICE = 25.0;

    // Commission tier boundaries
    private static final double TIER_1_LIMIT = 1000.0;
    private static final double TIER_2_LIMIT = 1800.0;

    // Commission rates
    private static final double RATE_1 = 0.10;  // 10%
    private static final double RATE_2 = 0.15;  // 15%
    private static final double RATE_3 = 0.20;  // 20%

    /**
     * Calculates commission based on number of locks, stocks, and barrels sold.
     *
     * @param locks   number of locks
     * @param stocks  number of stocks
     * @param barrels number of barrels
     * @return calculated commission amount
     */
    public static double calculateCommission(int locks, int stocks, int barrels) {

        // Calculate sales for each item type
        double lsales = LOCK_PRICE * locks;
        double ssales = STOCK_PRICE * stocks;
        double bsales = BARREL_PRICE * barrels;

        // Calculate total sales
        double sales = lsales + ssales + bsales;

        double comm = 0.0;

        // ====================================================================
        // COMMISSION TIER CALCULATION
        // ====================================================================

        // Tier 1: Sales <= 1000, commission = 10% of sales
        if (sales <= TIER_1_LIMIT) {
            comm = sales * RATE_1;

        // Tier 2: Sales > 1000 and <= 1800
        // commission = 10% of first 1000 + 15% of (sales - 1000)
        } else if (sales <= TIER_2_LIMIT) {
            comm = (TIER_1_LIMIT * RATE_1) + ((sales - TIER_1_LIMIT) * RATE_2);

        // Tier 3: Sales > 1800
        // commission = 10% of first 1000 + 15% of next 800 + 20% of (sales - 1800)
        } else {
            comm = (TIER_1_LIMIT * RATE_1)
                 + ((TIER_2_LIMIT - TIER_1_LIMIT) * RATE_2)
                 + ((sales - TIER_2_LIMIT) * RATE_3);
        }

        return comm;
    }

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Variables to store item counts
        int locks, stocks, barrels;

        // Totals for all items
        int tlocks = 0, tstocks = 0, tbarrels = 0;

        // ====================================================================
        // INPUT LOOP: Read item counts until user enters -1 for locks
        // ====================================================================
        System.out.println("Enter the number of locks (enter -1 to exit):");
        locks = sc.nextInt();

        while (locks != -1) {

            System.out.println("Enter the number of stocks and barrels:");
            stocks = sc.nextInt();
            barrels = sc.nextInt();

            // Accumulate totals
            tlocks = tlocks + locks;
            tstocks = tstocks + stocks;
            tbarrels = tbarrels + barrels;

            System.out.println("Enter the number of locks (enter -1 to exit):");
            locks = sc.nextInt();
        }

        // Display total items
        System.out.println("\nTotal locks = " + tlocks);
        System.out.println("Total stocks = " + tstocks);
        System.out.println("Total barrels = " + tbarrels);

        // ====================================================================
        // CALCULATE SALES AND COMMISSION
        // ====================================================================
        double lsales = LOCK_PRICE * tlocks;
        double ssales = STOCK_PRICE * tstocks;
        double bsales = BARREL_PRICE * tbarrels;

        double sales = lsales + ssales + bsales;
        System.out.println("\nTotal sales = " + sales);

        // Calculate commission using the calculateCommission method
        double comm = calculateCommission(tlocks, tstocks, tbarrels);
        System.out.println("The commission is = " + comm);

        sc.close();
    }
}

// ============================================================================
// JUnit Test Cases for SalesCommission (Boundary Value Testing)
// These tests should be in a separate file: SalesCommissionTest.java
// ============================================================================

/*
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class SalesCommissionTest {

    // Normal BVA - Below 1000
    @Test
    public void testCommissionBelow1000() {
        double comm = SalesCommission.calculateCommission(5, 5, 5);
        // sales = 45*5 + 30*5 + 25*5 = 500; commission = 10% of 500 = 50
        assertEquals(50.0, comm, 0.001);
    }

    // Normal BVA - Between 1000 and 1800
    @Test
    public void testCommissionBetween1000And1800() {
        double comm = SalesCommission.calculateCommission(10, 10, 10);
        // sales = 45*10 + 30*10 + 25*10 = 1000; commission = 10% of 1000 = 100
        assertEquals(100.0, comm, 0.001);

        double comm2 = SalesCommission.calculateCommission(12, 12, 12);
        // sales = 45*12 + 30*12 + 25*12 = 1200
        // commission = 0.10*1000 + 0.15*(200) = 100 + 30 = 130
        assertEquals(130.0, comm2, 0.001);
    }

    // Normal BVA - Above 1800
    @Test
    public void testCommissionAbove1800() {
        double comm = SalesCommission.calculateCommission(20, 20, 20);
        // sales = 45*20 + 30*20 + 25*20 = 2000
        // comm = 0.10*1000 + 0.15*800 + 0.20*(200) = 100 + 120 + 40 = 260
        assertEquals(260.0, comm, 0.001);
    }

    // Zero sales
    @Test
    public void testZeroSales() {
        double comm = SalesCommission.calculateCommission(0, 0, 0);
        assertEquals(0.0, comm, 0.001);
    }
}
*/