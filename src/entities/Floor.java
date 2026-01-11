package entities;

public class Floor {
    private int floorNumber;
    private ExternalButton upButton;
    private ExternalButton downButton;

    public Floor(int floorNumber, ExternalDispatcher dispatcher) {
        this.floorNumber = floorNumber;
        this.upButton = new ExternalButton(floorNumber, "UP", dispatcher);
        this.downButton = new ExternalButton(floorNumber, "DOWN", dispatcher);
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public ExternalButton getUpButton() {
        return upButton;
    }

    public ExternalButton getDownButton() {
        return downButton;
    }
}
