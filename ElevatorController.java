import java.util.ArrayList;
import java.util.List;

public class ElevatorController {
    private List<Elevator> elevators;
    private int totalFloors;

    public ElevatorController(int numElevators, int totalFloors, int capacity) {
        this.totalFloors = totalFloors;
        this.elevators = new ArrayList<>();
        for (int i = 1; i <= numElevators; i++) {
            elevators.add(new Elevator(i, capacity));
        }
    }

    public void handleRequest(Request request) {
        if (request.getSourceFloor() < 0 || request.getSourceFloor() > totalFloors ||
            request.getDestinationFloor() < 0 || request.getDestinationFloor() > totalFloors) {
            System.out.println("Invalid floor in request: " + request);
            return;
        }
        Elevator best = findBestElevator(request);
        best.addRequest(request);
    }

    private Elevator findBestElevator(Request request) {
        Elevator best = null;
        int minDistance = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            if (elevator.getCurrentLoad() >= elevator.getCapacity()) continue;

            int distance = Math.abs(elevator.getCurrentFloor() - request.getSourceFloor());

            if (elevator.getDirection() == Direction.IDLE) {
                if (distance < minDistance) {
                    minDistance = distance;
                    best = elevator;
                }
            } else if (elevator.getDirection() == request.getDirection()) {
                if (elevator.getDirection() == Direction.UP &&
                    elevator.getCurrentFloor() <= request.getSourceFloor() &&
                    distance < minDistance) {
                    minDistance = distance;
                    best = elevator;
                } else if (elevator.getDirection() == Direction.DOWN &&
                           elevator.getCurrentFloor() >= request.getSourceFloor() &&
                           distance < minDistance) {
                    minDistance = distance;
                    best = elevator;
                }
            }
        }

        if (best == null) {
            best = elevators.get(0);
            for (Elevator elevator : elevators) {
                if (elevator.getCurrentLoad() < best.getCurrentLoad()) {
                    best = elevator;
                }
            }
        }
        return best;
    }

    public void step() {
        for (Elevator elevator : elevators) {
            elevator.move();
        }
    }

    public void run() {
        boolean active = true;
        while (active) {
            active = false;
            for (Elevator elevator : elevators) {
                if (elevator.hasStops()) {
                    active = true;
                }
            }
            if (active) step();
        }
        System.out.println("All elevators are idle.");
    }

    public void printStatus() {
        System.out.println("--- Elevator Status ---");
        for (Elevator elevator : elevators) {
            elevator.printStatus();
        }
        System.out.println("-----------------------");
    }
}
