import java.util.TreeSet;

public class Elevator {
    private int id;
    private int currentFloor;
    private Direction direction;
    private TreeSet<Integer> upStops;
    private TreeSet<Integer> downStops;
    private boolean doorOpen;
    private int capacity;
    private int currentLoad;

    public Elevator(int id, int capacity) {
        this.id = id;
        this.currentFloor = 0;
        this.direction = Direction.IDLE;
        this.upStops = new TreeSet<>();
        this.downStops = new TreeSet<>();
        this.doorOpen = false;
        this.capacity = capacity;
        this.currentLoad = 0;
    }

    public void addRequest(Request request) {
        if (currentLoad >= capacity) {
            System.out.println("Elevator " + id + " is full! Cannot accept request.");
            return;
        }
        upStops.add(request.getSourceFloor());
        if (request.getDirection() == Direction.UP) {
            upStops.add(request.getDestinationFloor());
        } else {
            downStops.add(request.getDestinationFloor());
        }
        if (direction == Direction.IDLE) {
            direction = (request.getSourceFloor() >= currentFloor) ? Direction.UP : Direction.DOWN;
        }
        currentLoad++;
        System.out.println("Elevator " + id + " accepted " + request);
    }

    public void move() {
        if (direction == Direction.UP) {
            moveUp();
        } else if (direction == Direction.DOWN) {
            moveDown();
        } else {
            System.out.println("Elevator " + id + " is idle at floor " + currentFloor);
        }
    }

    private void moveUp() {
        if (!upStops.isEmpty()) {
            int nextStop = upStops.first();
            System.out.println("Elevator " + id + " moving UP: " + currentFloor + " -> " + nextStop);
            currentFloor = nextStop;
            upStops.remove(nextStop);
            openDoor();
            closeDoor();
        }
        if (upStops.isEmpty()) {
            if (!downStops.isEmpty()) {
                direction = Direction.DOWN;
            } else {
                direction = Direction.IDLE;
                currentLoad = 0;
            }
        }
    }

    private void moveDown() {
        if (!downStops.isEmpty()) {
            int nextStop = downStops.last();
            System.out.println("Elevator " + id + " moving DOWN: " + currentFloor + " -> " + nextStop);
            currentFloor = nextStop;
            downStops.remove(nextStop);
            openDoor();
            closeDoor();
        }
        if (downStops.isEmpty()) {
            if (!upStops.isEmpty()) {
                direction = Direction.UP;
            } else {
                direction = Direction.IDLE;
                currentLoad = 0;
            }
        }
    }

    private void openDoor() {
        doorOpen = true;
        System.out.println("Elevator " + id + " doors OPEN at floor " + currentFloor);
    }

    private void closeDoor() {
        doorOpen = false;
        System.out.println("Elevator " + id + " doors CLOSED at floor " + currentFloor);
    }

    public boolean hasStops() {
        return !upStops.isEmpty() || !downStops.isEmpty();
    }

    public int getId() { return id; }
    public int getCurrentFloor() { return currentFloor; }
    public Direction getDirection() { return direction; }
    public int getCurrentLoad() { return currentLoad; }
    public int getCapacity() { return capacity; }

    public void printStatus() {
        System.out.println("Elevator " + id + " | Floor: " + currentFloor +
                " | Direction: " + direction + " | Load: " + currentLoad + "/" + capacity);
    }
}
