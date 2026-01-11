package strategy;

import enums.ElevatorDirection;

import java.util.List;

/**
 * Selection strategy that chooses the least busy elevator (fewest pending requests).
 * This helps balance the load across all elevators in the system.
 * Calculates load as the sum of pending UP and DOWN requests in each elevator's queues.
 */
public class LeastBusyStrategy implements ElevatorSelectionStrategy {

    /**
     * Selects the elevator with the fewest pending requests.
     * Load is calculated as the total number of requests in both UP and DOWN queues.
     *
     * @param controllers List of all available elevator controllers
     * @param requestFloor The floor where the request originated (not used in this strategy)
     * @param direction The desired direction (not used in this strategy)
     * @return The ElevatorController with the least load
     */
    @Override
    public ElevatorController selectElevator(List<ElevatorController> controllers, int requestFloor, ElevatorDirection direction) {
        ElevatorController bestElevator = null;
        int minLoad = Integer.MAX_VALUE;

        // Find the elevator with the minimum total load (UP + DOWN requests)
        for (ElevatorController controller : controllers) {
            int load = controller.upMinPQ.size() + controller.downMaxPQ.size();
            if (load < minLoad) {
                minLoad = load;
                bestElevator = controller;
            }
        }
        return bestElevator;
    }
}
