package entities;

import enums.ElevatorDirection;
import strategy.ElevatorController;
import strategy.ElevatorScheduler;

public class ExternalDispatcher {
    private ElevatorScheduler scheduler;

    public ExternalDispatcher(ElevatorScheduler scheduler) {
        this.scheduler = scheduler;
    }

    public void handleExternalRequest(int floorNumber, ElevatorDirection direction) {
        System.out.println("Handling external request at floor: " + floorNumber + " to go " + direction);
        ElevatorController assignedController = scheduler.assignElevator(floorNumber, direction);
        if (assignedController != null) {
            assignedController.enqueueRequest(floorNumber);
        } else {
            System.out.println("No elevator available for request at floor: " + floorNumber);
        }
    }
}
