package entities;

import enums.ElevatorDirection;

/**
 * Represents an external button on a floor (UP or DOWN button).
 * Used by people waiting on a floor to request an elevator.
 */
public class ExternalButton {
    private final int floorNumber;          // The floor where this button is located
    private final ExternalDispatcher dispatcher;  // Dispatcher to handle external requests

    /**
     * Constructs an external button for a specific floor.
     * @param floorNumber The floor number where this button is located
     * @param direction Direction indicator (for logging/identification purposes)
     * @param dispatcher The dispatcher that will handle requests from this button
     */
    public ExternalButton(int floorNumber, String direction, ExternalDispatcher dispatcher) {
        this.floorNumber = floorNumber;
        this.dispatcher = dispatcher;
    }

    /**
     * Handles button press event - dispatches an external request.
     * Uses the stored floor number.
     * @param direction The desired direction (UP or DOWN)
     */
    public void pressButton(ElevatorDirection direction) {
        dispatcher.handleExternalRequest(floorNumber, direction);
    }

    /**
     * Overloaded method for backward compatibility.
     * Allows specifying floor number explicitly (though it should match the button's floor).
     * @param floorNumber The floor number (should match this button's floor)
     * @param direction The desired direction (UP or DOWN)
     */
    public void pressButton(int floorNumber, ElevatorDirection direction) {
        dispatcher.handleExternalRequest(floorNumber, direction);
    }
}
