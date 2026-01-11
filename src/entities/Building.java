package entities;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a building with multiple floors.
 * Each floor has external buttons for requesting elevators.
 */
public class Building {
    List<Floor> floors = new ArrayList<>();

    /**
     * Constructs a building with the specified number of floors.
     * Floors are numbered starting from 1.
     * @param totalFloors The total number of floors in the building
     * @param dispatcher The dispatcher to handle external requests from all floors
     */
    public Building(int totalFloors, ExternalDispatcher dispatcher) {
        for (int i = 1; i <= totalFloors; i++) {
            floors.add(new Floor(i, dispatcher));
        }
    }

    /**
     * Gets the list of all floors in the building.
     * @return List of Floor objects
     */
    public List<Floor> getFloors() {
        return floors;
    }
}
