// TrafficControlSystem.java
import java.util.ArrayList;
import java.util.List;

public class TrafficControlSystem {
    private List<Intersection> intersections;

    public TrafficControlSystem() {
        this.intersections = new ArrayList<>();
    }

    public void addIntersection(Intersection intersection) {
        intersections.add(intersection);
        System.out.println("Added intersection " + intersection.getId() + " to the system.");
    }

    public void runSimulation(int cycles) {
        System.out.println("\n===== Starting Traffic Simulation for " + cycles + " cycles =====");
        for (int i = 0; i < cycles; i++) {
            System.out.println("\n--- SIMULATION CYCLE " + (i + 1) + " ---");
            for (Intersection intersection : intersections) {
                intersection.controlTrafficFlow();
            }
        }
        System.out.println("\n===== Simulation Finished =====");
    }

    public void getSystemStatus() {
        System.out.println("\n===== Current System Status =====");
        for (Intersection intersection : intersections) {
            System.out.println("Intersection ID: " + intersection.getId());
            System.out.println("  Vehicles Waiting: " + intersection.vehiclesWaiting.size());
            for (Vehicle v : intersection.vehiclesWaiting) {
                System.out.print("    ");
                v.displayInfo(); 
            }
            System.out.println("---------------------------------");
        }
        System.out.println("=================================");
    }

    public static void main(String[] args) {
        // 1. Setup
        TrafficControlSystem tcs = new TrafficControlSystem();
        Intersection mainElm = new Intersection("Main & Elm");
        Intersection firstBroad = new Intersection("First & Broad");

        // 2. Add Lights
        mainElm.addTrafficLight(new TrafficLight("MainStreetLight", 5, 2, 8));
        firstBroad.addTrafficLight(new TrafficLight("FirstAveLight", 6, 2, 7));

        // 3. Add Intersections to System
        tcs.addIntersection(mainElm);
        tcs.addIntersection(firstBroad);

        // 4. Create and Add Vehicles
        mainElm.addVehicle(new Car("C001", "Toyota", "Corolla"));
        mainElm.addVehicle(new Car("C002", "Honda", "Civic"));
        firstBroad.addVehicle(new Car("C003", "Ford", "F-150"));
        
        // 5. Run simulation
        tcs.getSystemStatus();
        tcs.runSimulation(2);
        tcs.getSystemStatus();
    }
}