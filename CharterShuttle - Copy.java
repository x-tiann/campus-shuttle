public class CharterShuttle extends Shuttle {
    private final double flatCharterFee;
    private final double perExtraPassengerFee;
    private final int includedPassengers;

    public CharterShuttle(String shuttleId, String routeName, int capacity,
                          double flatCharterFee, int includedPassengers, double perExtraPassengerFee) {
        super(shuttleId, routeName, capacity);
        if (flatCharterFee <= 0 || perExtraPassengerFee < 0 || includedPassengers < 0) {
            throw new IllegalArgumentException("Invalid charter pricing parameters.");
        }
        this.flatCharterFee = flatCharterFee;
        this.includedPassengers = includedPassengers;
        this.perExtraPassengerFee = perExtraPassengerFee;
    }

    @Override
    public double calculateTripFare(int passengers) {
        if (passengers <= 0) {
            return 0.0;
        }
        int extraRiders = Math.max(0, passengers - includedPassengers);
        double extraCharges = extraRiders > 0
            ? validateAndGetBaseFare(extraRiders, perExtraPassengerFee)
            : 0.0;
        return Math.max(0.0, flatCharterFee + extraCharges);
    }
}
