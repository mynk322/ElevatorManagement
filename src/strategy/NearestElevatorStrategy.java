package strategy;

import enums.ElevatorDirection;

import java.util.List;

public class NearestElevatorStrategy implements ElevatorSelectionStrategy{
    @Override
    public ElevatorController selectElevator(List<ElevatorController> controllers, int requestFloor, ElevatorDirection direction) {
        ElevatorController bestElevator = null;
        int minDistance = Integer.MAX_VALUE;
        for(ElevatorController controller: controllers){
            ElevatorCar car = controller.elevatorCar;
            int currentFloor = car.currentFloor;
            int nextFloorStoppage = car.nextFloorStoppage;
            
            // For elevators moving in same direction, check if they can pick up the request
            boolean isSameDirectionCandidate =
                    car.elevatorDirection == direction &&
                            ((direction == ElevatorDirection.UP && currentFloor <= requestFloor) ||
                                    (direction == ElevatorDirection.DOWN && currentFloor >= requestFloor));
            
            // Calculate distance from current position (or next stop if moving)
            int referenceFloor = (car.elevatorDirection == ElevatorDirection.IDLE) ? currentFloor : nextFloorStoppage;
            int distance = Math.abs(referenceFloor - requestFloor);
            
            if(isSameDirectionCandidate && distance < minDistance){
                minDistance = distance;
                bestElevator = controller;
            }
        }
        if(bestElevator == null){
            for(ElevatorController controller: controllers){
                if(controller.elevatorCar.elevatorDirection == ElevatorDirection.IDLE){
                    int distance = Math.abs(controller.elevatorCar.currentFloor - requestFloor);
                    if(distance < minDistance){
                        minDistance = distance;
                        bestElevator = controller;
                    }
                }
            }
            if(bestElevator == null){
                // If no idle elevators, find nearest by current floor
                for(ElevatorController controller: controllers){
                    int distance = Math.abs(controller.elevatorCar.currentFloor - requestFloor);
                    if(distance < minDistance){
                        minDistance = distance;
                        bestElevator = controller;
                    }
                }
                if(bestElevator == null && !controllers.isEmpty()){
                    bestElevator = controllers.get(0);
                }
            }
        }
        return bestElevator;
    }
}
