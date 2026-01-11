package strategy;

import enums.ElevatorDirection;

import java.util.List;

/**
 * Strategy interface for selecting the best elevator to handle a request.
 * Different implementations can use different algorithms (e.g., nearest, least busy).
 * This follows the Strategy design pattern, allowing runtime selection of algorithms.
 */
public interface ElevatorSelectionStrategy {
    /**
     * Selects the best elevator controller to handle a request.
     * @param controllers List of all available elevator controllers
     * @param requestFloor The floor where the request originated
     * @param direction The desired direction (UP or DOWN)
     * @return The selected ElevatorController, or null if no suitable elevator is found
     */
    ElevatorController selectElevator(
            List<ElevatorController> controllers,
            int requestFloor,
            ElevatorDirection direction);
}
