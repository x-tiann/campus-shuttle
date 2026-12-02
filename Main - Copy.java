import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Shuttle loop1 = new LoopShuttle("SH-101", "Main Gate - Library Loop", 30, 5);
        Shuttle express1 = new ExpressShuttle("SH-202", "Campus - Town Express", 20, 4000.0, 10.0);
        Shuttle charter1 = new CharterShuttle("SH-303", "Chapel Event Charter", 45, 80000.0, 25, 2000.0);

        loop1.boardPassengers(18);
        loop1.completeTrip();

        express1.boardPassengers(15);
        express1.completeTrip();

        charter1.boardPassengers(30);
        charter1.completeTrip();

        List<Shuttle> fleet = new ArrayList<>();
        fleet.add(loop1);
        fleet.add(express1);
        fleet.add(charter1);

        DispatchLog log = new DispatchLog();
        for (Shuttle shuttle : fleet) {
            log.registerShuttle(shuttle);
        }

        log.closeShift();
        log.printReport();

        System.out.println("\n--- Data Integrity Tests ---");

        // 1. Attempting to board a trip that is already COMPLETED -> IllegalStateException
        try {
            loop1.boardPassengers(5);
        } catch (IllegalStateException e) {
            System.out.println("Blocked post-completion boarding: " + e.getMessage());
        }

        // 2. Attempting to exceed seat capacity on an ACTIVE shuttle -> IllegalArgumentException
        Shuttle activeCheck = new ExpressShuttle("SH-909", "Capacity Guardrail Check", 20, 4000.0, 10.0);
        try {
            activeCheck.boardPassengers(999);
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked over-capacity boarding: " + e.getMessage());
        }
    }
}