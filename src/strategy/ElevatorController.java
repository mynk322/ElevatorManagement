package strategy;

import entities.ElevatorCar;
import enums.ElevatorDirection;

import java.util.concurrent.PriorityBlockingQueue;

/**
 * Controls an elevator car's request queue and movement.
 * Implements Runnable to run in a separate thread, processing requests continuously.
 * Uses priority queues to manage UP and DOWN requests separately for efficient processing.
 * Thread-safe: uses synchronization to coordinate between request enqueueing and processing.
 */
public class ElevatorController implements Runnable {

    public ElevatorCar elevatorCar;  // The elevator car being controlled

    // Priority queues for managing requests
    // upMinPQ: Min-heap for UP requests (processes lowest floors first when going up)
    // downMaxPQ: Max-heap for DOWN requests (processes highest floors first when going down)
    PriorityBlockingQueue<Integer> upMinPQ, downMaxPQ;
    private final Object monitor = new Object();  // Monitor for thread synchronization

    /**
     * Constructs an elevator controller for the given elevator car.
     * @param elevatorCar The elevator car to control
     */
    public ElevatorController(ElevatorCar elevatorCar) {
        this.elevatorCar = elevatorCar;
        upMinPQ = new PriorityBlockingQueue<>();  // Natural ordering (min-heap)
        downMaxPQ = new PriorityBlockingQueue<>(10, (a, b) -> b - a);  // Reverse ordering (max-heap)
    }

    /**
     * Public interface for submitting a request to this elevator.
     * @param destinationFloor The destination floor number
     */
    public void submitRequest(int destinationFloor) {
        enqueueRequest(destinationFloor);
    }

    /**
     * Enqueues a request to the appropriate priority queue based on direction.
     * Wakes up the control thread if it's waiting.
     * Thread-safe: uses synchronization to notify waiting threads.
     * @param destinationFloor The destination floor number
     */
    public void enqueueRequest(int destinationFloor) {
        System.out.println("Request details-> destinationFloor: " + destinationFloor +
                " accepted by elevator:" + elevatorCar.id);
        
        // Determine which queue to use based on current floor position
        if (destinationFloor > elevatorCar.currentFloor) {
            upMinPQ.offer(destinationFloor);  // Add to UP queue
        } else {
            downMaxPQ.offer(destinationFloor);  // Add to DOWN queue
        }
        
        // Notify the control thread that a new request has arrived
        synchronized (monitor) {
            monitor.notify();
        }
    }

    /**
     * Entry point for the thread - starts the elevator control loop.
     */
    @Override
    public void run() {
        controlElevators();
    }

    /**
     * Main control loop that processes elevator requests.
     * Runs continuously, processing requests from priority queues.
     * Thread-safe: all queue operations are synchronized.
     */
    public void controlElevators() {
        while (true) {
            synchronized (monitor) {
                // Wait if there are no requests
                while (upMinPQ.isEmpty() && downMaxPQ.isEmpty()) {
                    try {
                        System.out.println("elevator:" + elevatorCar.id + " is IDLE");
                        elevatorCar.elevatorDirection = ElevatorDirection.IDLE;
                        // Sleep until a request arrives (will be woken by notify() in enqueueRequest)
                        monitor.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        e.printStackTrace();
                    }
                }

                // Process requests intelligently based on current direction
                // Priority: Continue current direction if moving, otherwise process based on queue availability
                if (elevatorCar.elevatorDirection == ElevatorDirection.UP ||
                    (elevatorCar.elevatorDirection == ElevatorDirection.IDLE && !upMinPQ.isEmpty())) {
                    // Process all UP requests (in ascending order due to min-heap)
                    while (!upMinPQ.isEmpty()) {
                        Integer destFloor = upMinPQ.poll();
                        System.out.println("elevator:" + elevatorCar.id + " processing UP request to floor: " + destFloor);
                        elevatorCar.moveElevator(destFloor);
                    }
                    // After UP requests, check if there are DOWN requests
                    if (!downMaxPQ.isEmpty()) {
                        elevatorCar.elevatorDirection = ElevatorDirection.DOWN;
                    }
                }

                if (elevatorCar.elevatorDirection == ElevatorDirection.DOWN ||
                    (elevatorCar.elevatorDirection == ElevatorDirection.IDLE && !downMaxPQ.isEmpty())) {
                    // Process all DOWN requests (in descending order due to max-heap)
                    while (!downMaxPQ.isEmpty()) {
                        Integer destFloor = downMaxPQ.poll();
                        System.out.println("elevator:" + elevatorCar.id + " processing DOWN request to floor: " + destFloor);
                        elevatorCar.moveElevator(destFloor);
                    }
                    // After DOWN requests, check if there are UP requests
                    if (!upMinPQ.isEmpty()) {
                        elevatorCar.elevatorDirection = ElevatorDirection.UP;
                    }
                }

                // Set to IDLE if no more requests
                if (upMinPQ.isEmpty() && downMaxPQ.isEmpty()) {
                    elevatorCar.elevatorDirection = ElevatorDirection.IDLE;
                }
            }
        }
    }
}
