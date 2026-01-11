package strategy;

import entities.ElevatorCar;
import enums.ElevatorDirection;

import java.util.List;

/**
 * Selection strategy that chooses the nearest elevator to the request floor.
 * Prioritizes elevators moving in the same direction that can pick up the request.
 * Falls back to idle elevators, then any available elevator.
 */
public class NearestElevatorStrategy implements ElevatorSelectionStrategy {
    /**
     * Selects the nearest elevator to handle the request.
     * Algorithm:
     * 1. First, try to find an elevator moving in the same direction that can pick up the request
     * 2. If none found, select the nearest idle elevator
     * 3. If no idle elevators, select the nearest elevator by current floor
     * 4. If still none, return the first available elevator
     *
     * @param controllers List of all available elevator controllers
     * @param requestFloor The floor where the request originated
     * @param direction The desired direction (UP or DOWN)
     * @return The nearest suitable ElevatorController
     */
    @Override
    public ElevatorController selectElevator(List<ElevatorController> controllers, int requestFloor, ElevatorDirection direction) {
        ElevatorController bestElevator = null;
        int minDistance = Integer.MAX_VALUE;

        // First pass: Look for elevators moving in the same direction that can pick up the request
        for (ElevatorController controller : controllers) {
            ElevatorCar car = controller.elevatorCar;
            int currentFloor = car.currentFloor;
            int nextFloorStoppage = car.nextFloorStoppage;

            // Check if elevator is moving in same direction and can pick up the request
            // For UP: elevator must be at or below request floor
            // For DOWN: elevator must be at or above request floor
            boolean isSameDirectionCandidate =
                    car.elevatorDirection == direction &&
                            ((direction == ElevatorDirection.UP && currentFloor <= requestFloor) ||
                                    (direction == ElevatorDirection.DOWN && currentFloor >= requestFloor));

            // Calculate distance from reference point (current floor if idle, next stop if moving)
            int referenceFloor = (car.elevatorDirection == ElevatorDirection.IDLE) ? currentFloor : nextFloorStoppage;
            int distance = Math.abs(referenceFloor - requestFloor);

            // Select if same direction candidate and closer than previous best
            if (isSameDirectionCandidate && distance < minDistance) {
                minDistance = distance;
                bestElevator = controller;
            }
        }

        // Second pass: If no same-direction candidate found, look for idle elevators
        if (bestElevator == null) {
            for (ElevatorController controller : controllers) {
                if (controller.elevatorCar.elevatorDirection == ElevatorDirection.IDLE) {
                    int distance = Math.abs(controller.elevatorCar.currentFloor - requestFloor);
                    if (distance < minDistance) {
                        minDistance = distance;
                        bestElevator = controller;
                    }
                }
            }

            // Third pass: If no idle elevators, find nearest by current floor (any direction)
            if (bestElevator == null) {
                for (ElevatorController controller : controllers) {
                    int distance = Math.abs(controller.elevatorCar.currentFloor - requestFloor);
                    if (distance < minDistance) {
                        minDistance = distance;
                        bestElevator = controller;
                    }
                }
                // Fallback: return first available elevator if still none found
                if (bestElevator == null && !controllers.isEmpty()) {
                    bestElevator = controllers.get(0);
                }
            }
        }
        return bestElevator;
    }
}
