package entities;

import enums.ElevatorDirection;
import strategy.ElevatorController;
import strategy.ElevatorScheduler;

/**
 * Handles external elevator requests from people waiting on floors.
 * Uses the elevator scheduler to assign the best elevator and enqueues the request.
 */
public class ExternalDispatcher {
    private ElevatorScheduler scheduler;

    /**
     * Constructs an external dispatcher with a reference to the elevator scheduler.
     * @param scheduler The scheduler used to assign elevators to requests
     */
    public ExternalDispatcher(ElevatorScheduler scheduler) {
        this.scheduler = scheduler;
    }

    /**
     * Processes an external request from a floor.
     * Assigns an elevator using the scheduling strategy and enqueues the request.
     * @param floorNumber The floor where the request originated
     * @param direction The desired direction (UP or DOWN)
     */
    public void handleExternalRequest(int floorNumber, ElevatorDirection direction) {
        System.out.println("Handling external request at floor: " + floorNumber + " to go " + direction);
        
        // Use scheduler to find the best elevator for this request
        ElevatorController assignedController = scheduler.assignElevator(floorNumber, direction);
        
        if (assignedController != null) {
            // Enqueue the request to the assigned elevator
            assignedController.enqueueRequest(floorNumber);
        } else {
            System.out.println("No elevator available for request at floor: " + floorNumber);
        }
    }
}
