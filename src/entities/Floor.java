package entities;

/**
 * Represents a floor in a building with UP and DOWN external buttons.
 * Each floor has buttons that passengers can press to request an elevator.
 */
public class Floor {
    private int floorNumber;                // The floor number
    private ExternalButton upButton;       // Button to request elevator going UP
    private ExternalButton downButton;     // Button to request elevator going DOWN

    /**
     * Constructs a floor with UP and DOWN buttons.
     * @param floorNumber The number of this floor
     * @param dispatcher The dispatcher to handle button press events
     */
    public Floor(int floorNumber, ExternalDispatcher dispatcher) {
        this.floorNumber = floorNumber;
        this.upButton = new ExternalButton(floorNumber, "UP", dispatcher);
        this.downButton = new ExternalButton(floorNumber, "DOWN", dispatcher);
    }

    /**
     * Gets the floor number.
     * @return The floor number
     */
    public int getFloorNumber() {
        return floorNumber;
    }

    /**
     * Gets the UP button for this floor.
     * @return The UP button
     */
    public ExternalButton getUpButton() {
        return upButton;
    }

    /**
     * Gets the DOWN button for this floor.
     * @return The DOWN button
     */
    public ExternalButton getDownButton() {
        return downButton;
    }
}
