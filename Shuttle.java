abstract class Shuttle {
    private final String shuttleId;
    private final String routeName;
    private final int capacity;
    private int passengersOnBoard;
    private boolean tripCompleted;

    protected Shuttle(String shuttleId, String routeName, int capacity) {
        if (shuttleId == null || shuttleId.isBlank()) {
            throw new IllegalArgumentException("Shuttle ID cannot be blank.");
        }
        if (routeName == null || routeName.isBlank()) {
            throw new IllegalArgumentException("Route name cannot be blank.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        this.shuttleId = shuttleId.trim();
        this.routeName = routeName.trim();
        this.capacity = capacity;
        this.passengersOnBoard = 0;
        this.tripCompleted = false;
    }

    public String getShuttleId() {
        return shuttleId;
    }

    public String getRouteName() {
        return routeName;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getPassengersOnBoard() {
        return passengersOnBoard;
    }

    public boolean isTripCompleted() {
        return tripCompleted;
    }

    public void boardPassengers(int count) {
        if (tripCompleted) {
            throw new IllegalStateException("Cannot board passengers on a completed trip.");
        }
        if (count <= 0) {
            throw new IllegalArgumentException("Boarding count must be positive.");
        }
        if (passengersOnBoard + count > capacity) {
            throw new IllegalArgumentException(
                "Capacity exceeded for " + shuttleId + ". Available seats: " + (capacity - passengersOnBoard)
            );
        }
        passengersOnBoard += count;
    }

    public void completeTrip() {
        if (passengersOnBoard <= 0) {
            throw new IllegalStateException("Cannot complete trip with zero passengers on board.");
        }
        if (tripCompleted) {
            throw new IllegalStateException("Trip is already marked completed.");
        }
        tripCompleted = true;
    }

    protected double validateAndGetBaseFare(int passengers, double ratePerPassenger) {
        if (passengers <= 0) {
            throw new IllegalArgumentException("Passenger count must be greater than zero.");
        }
        if (ratePerPassenger < 0) {
            throw new IllegalArgumentException("Rate cannot be negative.");
        }
        return passengers * ratePerPassenger;
    }

    public abstract double calculateTripFare(int passengers);

    public String getTripSummary() {
        double fare = calculateTripFare(passengersOnBoard);
        return String.format(
            "[%s | %s] Passengers: %d/%d | Fare: UGX %.2f | Status: %s",
            shuttleId,
            routeName,
            passengersOnBoard,
            capacity,
            Math.max(0.0, fare),
            tripCompleted ? "COMPLETED" : "ACTIVE"
        );
    }
}