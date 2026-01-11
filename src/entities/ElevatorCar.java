package entities;

import enums.ElevatorDirection;

/**
 * Represents an elevator car with its current state and movement capabilities.
 * Handles physical movement between floors, door operations, and direction management.
 */
public class ElevatorCar {
    public int id;                          // Unique identifier for the elevator
    public int currentFloor;                // Current floor where the elevator is located
    public int nextFloorStoppage;           // Next floor where the elevator will stop
    public ElevatorDirection elevatorDirection;  // Current direction: UP, DOWN, or IDLE
    Door door;                              // Door component of the elevator

    /**
     * Constructs a new elevator car.
     * @param id Unique identifier for this elevator
     */
    public ElevatorCar(int id) {
        this.id = id;
        currentFloor = 0;                    // Start at ground floor
        elevatorDirection = ElevatorDirection.IDLE;
        door = new Door();
    }

    /**
     * Displays the current state of the elevator (floor and direction).
     */
    public void showDisplay() {
        System.out.println("elevator:" + id + " Current floor: " + currentFloor + " going: " + elevatorDirection);
    }

    /**
     * Moves the elevator to the specified destination floor.
     * Handles door operations, direction determination, and floor-by-floor movement simulation.
     * @param destinationFloor The target floor to move to
     */
    public void moveElevator(int destinationFloor) {
        this.nextFloorStoppage = destinationFloor;

        // If already at destination, just open the door
        if (this.currentFloor == nextFloorStoppage) {
            door.openDoor(id);
            return;
        }

        int startFloor = this.currentFloor;

        // Close door before moving
        door.closeDoor(id);

        // Determine direction and move floor by floor
        if (nextFloorStoppage >= currentFloor) {
            // Moving UP
            elevatorDirection = ElevatorDirection.UP;
            showDisplay();

            // Simulate movement floor by floor
            for (int i = startFloor + 1; i <= nextFloorStoppage; i++) {
                try {
                    Thread.sleep(5);  // Simulate time taken to move between floors
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.currentFloor = i;
                showDisplay();
            }
        } else {
            // Moving DOWN
            elevatorDirection = ElevatorDirection.DOWN;
            showDisplay();

            // Simulate movement floor by floor
            for (int i = startFloor - 1; i >= nextFloorStoppage; i--) {
                try {
                    Thread.sleep(5);  // Simulate time taken to move between floors
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.currentFloor = i;
                showDisplay();
            }
        }

        // Open door upon arrival
        door.openDoor(id);
    }

    /**
     * Sets the current floor of the elevator (used for initialization).
     * @param currentFloor The floor number to set
     */
    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
        showDisplay();
    }
}
