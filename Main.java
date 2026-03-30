public class Main {
    public static void main(String[] args) {
        ElevatorController controller = new ElevatorController(3, 10, 5);

        System.out.println("=== Initial Status ===");
        controller.printStatus();

        System.out.println("\n=== Adding Requests ===");
        controller.handleRequest(new Request(0, 5));
        controller.handleRequest(new Request(3, 7));
        controller.handleRequest(new Request(8, 1));
        controller.handleRequest(new Request(2, 9));
        controller.handleRequest(new Request(6, 0));

        System.out.println("\n=== Status After Requests ===");
        controller.printStatus();

        System.out.println("\n=== Running Elevators ===");
        controller.run();

        System.out.println("\n=== Final Status ===");
        controller.printStatus();
    }
}
