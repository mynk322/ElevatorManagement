package entities;

import enums.DoorState;

/**
 * Represents the door of an elevator car.
 * Manages the door state (OPEN/CLOSED) and provides operations to open and close the door.
 */
public class Door {
    private DoorState doorState;

    /**
     * Opens the elevator door and updates the door state.
     * @param id The ID of the elevator car for logging purposes
     */
    public void openDoor(int id) {
        doorState = DoorState.OPEN;
        System.out.println("Opening Door for elevator with id: " + id);
    }

    /**
     * Closes the elevator door and updates the door state.
     * @param id The ID of the elevator car for logging purposes
     */
    public void closeDoor(int id) {
        doorState = DoorState.CLOSED;
        System.out.println("Closing Door for elevator with id: " + id);
    }

    /**
     * Gets the current state of the door.
     * @return The current door state (OPEN or CLOSED)
     */
    public DoorState getDoorState() {
        return doorState;
    }

}
