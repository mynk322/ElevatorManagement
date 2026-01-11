package entities;

import strategy.ElevatorController;

/**
 * Handles internal elevator requests from passengers inside an elevator car.
 * Directly submits requests to the elevator's controller.
 */
public class InternalDispatcher {

    /**
     * Submits an internal request (destination floor selection) to an elevator controller.
     * @param floorNumber The destination floor number
     * @param elevatorController The controller for the elevator where the request originated
     */
    public void submitInternalRequest(int floorNumber, ElevatorController elevatorController) {
        elevatorController.submitRequest(floorNumber);
    }
}
