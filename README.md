# Smart Campus Shuttle & Route Dispatch System

An object-oriented **Smart Campus Shuttle & Route Dispatch System** implemented in **Java**. The system models campus shuttle services, route capacities, fare and pass rules, shift dispatch logging, and strict operational invariants.


## System Architecture & Design Decisions

### Domain Classes
- **`Shuttle` (Abstract Base Class):** Encapsulates shared shuttle attributes (`shuttleId`, `routeName`, `capacity`, `passengersOnBoard`, `tripCompleted`), enforces seat-capacity and trip-completion invariants, provides shared base fare validation, and declares `calculateTripFare(int passengers)` for polymorphic overriding.
- **`LoopShuttle`:** Extends `Shuttle` for regular campus loop shuttles, deducting covered `studentPassCount` riders before applying the standard loop fare (`UGX 1,500`).
- **`ExpressShuttle`:** Extends `Shuttle` for commuter express routes, applying a configurable `expressRate` and promotional `discountPercent`.
- **`CharterShuttle`:** Extends `Shuttle` for special event/chapel charters, charging a `flatCharterFee` up to `includedPassengers` plus `perExtraPassengerFee` for additional riders.
- **`DispatchLog`:** Aggregates assigned `Shuttle` trips (`1` shift log to `0..*` shuttles), calculates total shift revenue, enforces shift closure rules, and generates formatted dispatch reports.
- **`Main`:** Demonstrates polymorphic shuttle dispatch, fare calculation, shift reporting, and data integrity exception handling.

### UML Relationships & Multiplicities
- **Inheritance (`Shuttle` `<|--` `LoopShuttle`, `ExpressShuttle`, `CharterShuttle`):** Models specialization ("is-a" shuttle service with distinct fare rules).
- **Aggregation (`DispatchLog` `1` `o--` `0..*` `Shuttle`):** A shift dispatch log tracks zero or more shuttles operating during that shift.


## Project Structure

```text
shuttle_system/
├── Shuttle.java
├── LoopShuttle.java
├── ExpressShuttle.java
├── CharterShuttle.java
├── DispatchLog.java
├── Main.java
└── README.md
```

## How to Compile and Run

1. Open a terminal in the `shuttle_system` directory (requires JDK 11+).
2. Compile all Java source files:
   ```bash
   javac *.java
   ```
3. Run the demonstration and data integrity checks:
   ```bash
   java Main
   ```

## Data Integrity & Validation Checks
- Rejects blank/null IDs or route names, non-positive capacities, and negative rates/pass counts with `IllegalArgumentException`.
- Blocks boarding zero/negative passengers or exceeding shuttle `capacity`.
- Prevents boarding after `completeTrip()`, completing an empty trip, or closing a shift with incomplete shuttle trips (`IllegalStateException`).
- Guarantees non-negative fares and shift revenue via `Math.max(0.0, ...)`.