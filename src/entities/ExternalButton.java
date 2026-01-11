package entities;

import enums.ElevatorDirection;

public class ExternalButton {
    private final int floorNumber;
    private final ExternalDispatcher dispatcher;

    public ExternalButton(int floorNumber, String direction, ExternalDispatcher dispatcher) {
        this.floorNumber = floorNumber;
        this.dispatcher = dispatcher;
    }
    
    public void pressButton(ElevatorDirection direction) {
        dispatcher.handleExternalRequest(floorNumber, direction);
    }
    
    // Overloaded method for backward compatibility
    public void pressButton(int floorNumber, ElevatorDirection direction) {
        dispatcher.handleExternalRequest(floorNumber, direction);
    }
}
