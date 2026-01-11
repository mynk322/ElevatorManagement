package entities;

import enums.ElevatorDirection;
import strategy.ElevatorController;

public class InternalButton {
    private final ElevatorController controller;

    public InternalButton(ElevatorController controller) {
        this.controller = controller;
    }
    public void pressButton(int floorNumber) {
        controller.submitRequest(floorNumber);
    }
}
