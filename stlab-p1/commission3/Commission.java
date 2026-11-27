package commission;
public class Commission {
    private static final double LOCK_PRICE = 45.0;
    private static final double STOCK_PRICE = 30.0;
    private static final double BARREL_PRICE = 25.0;
    private static final int MAX_LOCKS = 70;
    private static final int MAX_STOCKS = 80;
    private static final int MAX_BARRELS = 90;
    public static double calculateCommission(int locks, int stocks, int barrels) {
        if (locks < 1 || locks > MAX_LOCKS) {
            throw new IllegalArgumentException("Invalid number of locks");
        }
        if (stocks < 1 || stocks > MAX_STOCKS) {
            throw new IllegalArgumentException("Invalid number of stocks");
        }
        if (barrels < 1 || barrels > MAX_BARRELS) {
            throw new IllegalArgumentException("Invalid number of barrels");
        }
        double sales = (locks * LOCK_PRICE)
                     + (stocks * STOCK_PRICE)
                     + (barrels * BARREL_PRICE);
        double commission;
        if (sales <= 1000) {
            commission = sales * 0.10;
        } else if (sales <= 1800) {
            commission = (1000 * 0.10)
                       + ((sales - 1000) * 0.15);
        } else {
            commission = (1000 * 0.10)
                       + (800 * 0.15)
                       + ((sales - 1800) * 0.20);
        }
        return commission;
    }
    public static void main(String[] args) {
        int locks = 10;
        int stocks = 10;
        int barrels = 10;
        double sales = (locks * LOCK_PRICE)
                     + (stocks * STOCK_PRICE)
                     + (barrels * BARREL_PRICE);
        double commission = calculateCommission(locks, stocks, barrels);
        System.out.println("Number of Locks   : " + locks);
        System.out.println("Number of Stocks  : " + stocks);
        System.out.println("Number of Barrels : " + barrels);
        System.out.println("Total Sales       : " + sales);
        System.out.println("Commission        : " + commission);
    }
}