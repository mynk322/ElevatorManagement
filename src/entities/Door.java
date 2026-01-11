package entities;

import enums.DoorState;

public class Door {
    private DoorState doorState;

    public void openDoor(int id) {
        doorState = DoorState.OPEN;
        System.out.println("Opening Door for elevator with id: " + id);
    }
    public void closeDoor(int id) {
        doorState = DoorState.CLOSED;
        System.out.println("Closing Door for elevator with id: " + id);
    }

}
