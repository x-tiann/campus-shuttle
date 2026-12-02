public class ExpressShuttle extends Shuttle {
    private final double expressRate;
    private final double discountPercent;

    public ExpressShuttle(String shuttleId, String routeName, int capacity,
                          double expressRate, double discountPercent) {
        super(shuttleId, routeName, capacity);
        if (expressRate <= 0) {
            throw new IllegalArgumentException("Express rate must be greater than zero.");
        }
        if (discountPercent < 0 || discountPercent > 50) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 50.");
        }
        this.expressRate = expressRate;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateTripFare(int passengers) {
        if (passengers <= 0) {
            return 0.0;
        }
        double gross = validateAndGetBaseFare(passengers, expressRate);
        double discount = gross * (discountPercent / 100.0);
        return Math.max(0.0, gross - discount);
    }
}
