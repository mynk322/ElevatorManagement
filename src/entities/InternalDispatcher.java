package entities;

import enums.ElevatorDirection;
import strategy.ElevatorController;

public class InternalDispatcher {


    public void submitInternalRequest(int floorNumber, ElevatorController elevatorController) {
        elevatorController.submitRequest(floorNumber);
    }
}
