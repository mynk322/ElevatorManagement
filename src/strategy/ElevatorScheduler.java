package strategy;

import enums.ElevatorDirection;
import java.util.List;

/**
 * Schedules and assigns elevators to handle requests.
 * Uses a configurable strategy pattern to select the best elevator for each request.
 * The strategy can be changed at runtime (e.g., NearestElevatorStrategy, LeastBusyStrategy).
 */
public class ElevatorScheduler {
    private final List<ElevatorController> controllers;  // All available elevator controllers
    private ElevatorSelectionStrategy strategy;          // Current selection strategy

    /**
     * Constructs a scheduler with a list of controllers and an initial strategy.
     * @param controllers List of all elevator controllers in the system
     * @param strategy The initial strategy for selecting elevators
     */
    public ElevatorScheduler(List<ElevatorController> controllers, ElevatorSelectionStrategy strategy) {
        this.controllers = controllers;
        this.strategy = strategy;
    }

    /**
     * Changes the elevator selection strategy at runtime.
     * @param strategy The new strategy to use for elevator selection
     */
    public void setStrategy(ElevatorSelectionStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Assigns an elevator to handle a request using the current selection strategy.
     * @param requestFloor The floor where the request originated
     * @param direction The desired direction (UP or DOWN)
     * @return The assigned ElevatorController, or null if no elevator is available
     */
    public ElevatorController assignElevator(int requestFloor, ElevatorDirection direction) {
        return strategy.selectElevator(controllers, requestFloor, direction);
    }
}
