import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DispatchLog {
    private final List<Shuttle> dispatches = new ArrayList<>();
    private boolean shiftClosed = false;

    public void registerShuttle(Shuttle shuttle) {
        if (shiftClosed) {
            throw new IllegalStateException("Cannot register a shuttle after shift is closed.");
        }
        if (shuttle == null) {
            throw new IllegalArgumentException("Shuttle cannot be null.");
        }
        dispatches.add(shuttle);
    }

    public List<Shuttle> getDispatches() {
        return Collections.unmodifiableList(dispatches);
    }

    public double getTotalRevenue() {
        double sum = 0.0;
        for (Shuttle s : dispatches) {
            sum += Math.max(0.0, s.calculateTripFare(s.getPassengersOnBoard()));
        }
        return sum;
    }

    public void closeShift() {
        if (dispatches.isEmpty()) {
            throw new IllegalStateException("Cannot close an empty dispatch shift.");
        }
        for (Shuttle s : dispatches) {
            if (!s.isTripCompleted()) {
                throw new IllegalStateException("Shuttle " + s.getShuttleId() + " has not completed its trip.");
            }
        }
        shiftClosed = true;
    }

    public void printReport() {
        System.out.println("=== CAMPUS SHUTTLE DISPATCH REPORT ===");
        for (Shuttle s : dispatches) {
            System.out.println(s.getTripSummary());
        }
        System.out.printf("Total Shift Revenue: UGX %.2f%n", getTotalRevenue());
        System.out.println("Shift Status: " + (shiftClosed ? "CLOSED" : "OPEN"));
        System.out.println("====================================");
    }
}
