package strategy;

import entities.ElevatorCar;
import enums.ElevatorDirection;

import java.util.concurrent.PriorityBlockingQueue;

public class ElevatorController implements Runnable{

    public ElevatorCar elevatorCar;

    PriorityBlockingQueue<Integer> upMinPQ, downMaxPQ;
    private final Object monitor = new Object();

    public ElevatorController(ElevatorCar elevatorCar) {
        this.elevatorCar = elevatorCar;
        upMinPQ = new PriorityBlockingQueue<>();
        downMaxPQ = new PriorityBlockingQueue<>(10, (a, b) -> b - a);
    }

    public void submitRequest(int destinationFloor) {
        enqueueRequest(destinationFloor);
    }
    public void enqueueRequest(int destinationFloor) {

        System.out.println("Request details-> destinationFloor: " + destinationFloor +
                " accepted by elevator:" + elevatorCar.id);
        if (destinationFloor > elevatorCar.currentFloor) {
            upMinPQ.offer(destinationFloor);
        } else {
            downMaxPQ.offer(destinationFloor);
        }
        synchronized (monitor) {
            monitor.notify();
        }
    }
    @Override
    public void run() {
        controlElevators();

    }
    public void controlElevators() {
        while (true) {
            synchronized (monitor) {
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
                if (elevatorCar.elevatorDirection == ElevatorDirection.UP || 
                    (elevatorCar.elevatorDirection == ElevatorDirection.IDLE && !upMinPQ.isEmpty())) {
                    // Process UP requests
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
                    // Process DOWN requests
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
