public class LoopShuttle extends Shuttle {
    private static final double STANDARD_RATE = 1500.0;
    private final int studentPassCount;

    public LoopShuttle(String shuttleId, String routeName, int capacity, int studentPassCount) {
        super(shuttleId, routeName, capacity);
        if (studentPassCount < 0) {
            throw new IllegalArgumentException("Student pass count cannot be negative.");
        }
        this.studentPassCount = studentPassCount;
    }

    public int getStudentPassCount() {
        return studentPassCount;
    }

    @Override
    public double calculateTripFare(int passengers) {
        if (passengers <= 0) {
            return 0.0;
        }
        int coveredByPass = Math.min(passengers, studentPassCount);
        int payingRiders = passengers - coveredByPass;
        double total = validateAndGetBaseFare(payingRiders > 0 ? payingRiders : 1, STANDARD_RATE);
        if (payingRiders == 0) {
            return 0.0;
        }
        return Math.max(0.0, total);
    }
}
