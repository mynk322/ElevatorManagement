package entities;

import strategy.ElevatorController;

/**
 * Represents an internal button inside an elevator car.
 * Used by passengers to select their destination floor.
 */
public class InternalButton {
    private final ElevatorController controller;

    /**
     * Constructs an internal button for a specific elevator controller.
     * @param controller The elevator controller that handles requests for this button
     */
    public InternalButton(ElevatorController controller) {
        this.controller = controller;
    }

    /**
     * Handles button press event - submits a request to go to the specified floor.
     * @param floorNumber The destination floor number
     */
    public void pressButton(int floorNumber) {
        controller.submitRequest(floorNumber);
    }
}
