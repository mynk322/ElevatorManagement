import entities.Building;
import entities.ElevatorCar;
import entities.ExternalDispatcher;
import entities.Floor;
import entities.InternalButton;
import enums.ElevatorDirection;
import strategy.ElevatorController;
import strategy.ElevatorScheduler;
import strategy.ElevatorSelectionStrategy;
import strategy.LeastBusyStrategy;
import strategy.NearestElevatorStrategy;

import java.util.ArrayList;
import java.util.List;

/**
 * Main demo class for the Elevator Management System.
 * Demonstrates the complete elevator system with multiple scenarios:
 * - External requests (people pressing buttons on floors)
 * - Internal requests (people selecting destinations inside elevators)
 * - Strategy switching (NearestElevatorStrategy vs LeastBusyStrategy)
 * - Concurrent request handling
 */
public class Main {
    /**
     * Main entry point for the elevator system demo.
     * Initializes the system and runs various demonstration scenarios.
     *
     * @param args Command line arguments (not used)
     * @throws InterruptedException If thread sleep is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Elevator Management System Demo ===\n");

        // ========== System Initialization ==========
        // Configuration parameters
        int numberOfElevators = 4;
        int numberOfFloors = 10;

        // Create elevators and their controllers
        // Each elevator starts at a different floor to demonstrate distribution
        List<ElevatorController> controllers = new ArrayList<>();
        for (int i = 1; i <= numberOfElevators; i++) {
            ElevatorCar car = new ElevatorCar(i);
            car.setCurrentFloor((i - 1) * 2); // Start elevators at different floors (0, 2, 4, 6)
            ElevatorController controller = new ElevatorController(car);
            controllers.add(controller);
        }

        // Create elevator scheduler with initial strategy (NearestElevatorStrategy)
        ElevatorSelectionStrategy strategy = new NearestElevatorStrategy();
        ElevatorScheduler scheduler = new ElevatorScheduler(controllers, strategy);

        // Create external dispatcher to handle floor button requests
        ExternalDispatcher externalDispatcher = new ExternalDispatcher(scheduler);

        // Create building with specified number of floors
        Building building = new Building(numberOfFloors, externalDispatcher);

        // Start elevator controller threads
        // Each elevator runs in its own thread to process requests concurrently
        List<Thread> elevatorThreads = new ArrayList<>();
        for (ElevatorController controller : controllers) {
            Thread thread = new Thread(controller);
            thread.setDaemon(true); // Allow program to exit when main thread ends
            thread.start();
            elevatorThreads.add(thread);
        }

        System.out.println("System initialized with " + numberOfElevators + " elevators and " + numberOfFloors + " floors.\n");
        System.out.println("Starting elevator operations...\n");

        // Give elevator threads time to initialize
        Thread.sleep(100);

        // ========== Scenario 1: External Requests ==========
        // Demonstrates people pressing buttons on floors to request elevators
        System.out.println("=== Scenario 1: External Requests ===\n");

        // Person on floor 1 wants to go up
        System.out.println("Person on floor 1 presses UP button");
        Floor floor1 = building.getFloors().get(0);
        floor1.getUpButton().pressButton(1, ElevatorDirection.UP);
        Thread.sleep(200);

        // Person on floor 5 wants to go up
        System.out.println("\nPerson on floor 5 presses UP button");
        Floor floor5 = building.getFloors().get(4);
        floor5.getUpButton().pressButton(5, ElevatorDirection.UP);
        Thread.sleep(200);

        // Person on floor 8 wants to go down
        System.out.println("\nPerson on floor 8 presses DOWN button");
        Floor floor8 = building.getFloors().get(7);
        floor8.getDownButton().pressButton(8, ElevatorDirection.DOWN);
        Thread.sleep(200);

        // Wait for elevators to process requests
        Thread.sleep(2000);

        // ========== Scenario 2: Internal Requests ==========
        // Demonstrates people inside elevators selecting destination floors
        System.out.println("\n=== Scenario 2: Internal Requests ===\n");

        // Person inside elevator 1 wants to go to floor 7
        System.out.println("Person inside elevator 1 presses button for floor 7");
        InternalButton internalButton1 = new InternalButton(controllers.get(0));
        internalButton1.pressButton(7);
        Thread.sleep(200);

        // Person inside elevator 2 wants to go to floor 3
        System.out.println("\nPerson inside elevator 2 presses button for floor 3");
        InternalButton internalButton2 = new InternalButton(controllers.get(1));
        internalButton2.pressButton(3);
        Thread.sleep(200);

        // Wait for elevators to process requests
        Thread.sleep(2000);

        // ========== Scenario 3: Strategy Switching ==========
        // Demonstrates runtime strategy change from NearestElevatorStrategy to LeastBusyStrategy
        System.out.println("\n=== Scenario 3: Switching to LeastBusyStrategy ===\n");
        ElevatorSelectionStrategy leastBusyStrategy = new LeastBusyStrategy();
        scheduler.setStrategy(leastBusyStrategy);
        System.out.println("Strategy changed to LeastBusyStrategy\n");

        // More external requests using the new strategy
        System.out.println("Person on floor 3 presses UP button");
        Floor floor3 = building.getFloors().get(2);
        floor3.getUpButton().pressButton(3, ElevatorDirection.UP);
        Thread.sleep(200);

        System.out.println("\nPerson on floor 6 presses DOWN button");
        Floor floor6 = building.getFloors().get(5);
        floor6.getDownButton().pressButton(6, ElevatorDirection.DOWN);
        Thread.sleep(200);

        // Wait for elevators to process requests
        Thread.sleep(2000);

        // ========== Scenario 4: Multiple Concurrent Requests ==========
        // Demonstrates handling multiple simultaneous requests
        System.out.println("\n=== Scenario 4: Multiple Concurrent Requests ===\n");

        System.out.println("Multiple people pressing buttons simultaneously:");
        building.getFloors().get(1).getUpButton().pressButton(2, ElevatorDirection.UP);
        building.getFloors().get(4).getDownButton().pressButton(5, ElevatorDirection.DOWN);
        building.getFloors().get(9).getDownButton().pressButton(10, ElevatorDirection.DOWN);

        // Wait for all operations to complete
        Thread.sleep(3000);

        System.out.println("\n=== Demo Complete ===");
        System.out.println("Note: Elevator threads are running in background.");
        System.out.println("In a real application, you would have proper shutdown mechanisms.");
    }
}
