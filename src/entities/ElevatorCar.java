package entities;

import enums.ElevatorDirection;

public class ElevatorCar {
    public int id;
    public int currentFloor;
    public int nextFloorStoppage;
    public ElevatorDirection elevatorDirection;
    Door door;

    public ElevatorCar(int id) {
        this.id = id;
        currentFloor = 0;
        elevatorDirection = ElevatorDirection.IDLE;
        door = new Door();
    }

    public void showDisplay() {
        System.out.println("elevator:" + id + " Current floor: " + currentFloor + " going: " + elevatorDirection);
    }

    public void moveElevator(int destinationFloor) {
        this.nextFloorStoppage = destinationFloor;

        if (this.currentFloor == nextFloorStoppage) {
            door.openDoor(id);
            return;
        }

        int startFloor = this.currentFloor;

        door.closeDoor(id);

        if (nextFloorStoppage >= currentFloor) {
            elevatorDirection = ElevatorDirection.UP;
            showDisplay();

            for (int i = startFloor + 1; i <= nextFloorStoppage; i++) {
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.currentFloor = i;
                showDisplay();
            }
        } else {
            elevatorDirection = ElevatorDirection.DOWN;
            showDisplay();

            for (int i = startFloor - 1; i >= nextFloorStoppage; i--) {
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.currentFloor = i;
                showDisplay();
            }
        }

        door.openDoor(id);
    }
    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
        showDisplay();
    }
}
