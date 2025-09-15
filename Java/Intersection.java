// Intersection.java
import java.util.ArrayList;
import java.util.List;

public class Intersection {
    private String id;
    private List<TrafficLight> trafficLights;
    public List<Vehicle> vehiclesWaiting; 

    public Intersection(String id) {
        this.id = id;
        this.trafficLights = new ArrayList<>();
        this.vehiclesWaiting = new ArrayList<>();
    }

    public String getId() { return id; }

    public void addTrafficLight(TrafficLight light) {
        trafficLights.add(light);
        System.out.println("Added traffic light " + light.getId() + " to intersection " + id + ".");
    }

    public void addVehicle(Vehicle vehicle) {
        vehiclesWaiting.add(vehicle);
        System.out.println("Vehicle " + vehicle.getId() + " (Type: " + vehicle.getType() + ") arrived at intersection " + id + ".");
    }

    public void controlTrafficFlow() {
        System.out.println("\n--- Intersection " + id + " Traffic Control ---");
        for (TrafficLight light : trafficLights) {
            light.simulateCycleStep();
            if (light.getCurrentState() == TrafficLightState.GREEN) {
                System.out.println("  Light " + light.getId() + " is GREEN. Vehicles can proceed.");
                if (!vehiclesWaiting.isEmpty()) {
                    System.out.println("  " + vehiclesWaiting.size() + " vehicles are waiting. Allowing them to pass...");
                    List<Vehicle> passedVehicles = new ArrayList<>(vehiclesWaiting);
                    vehiclesWaiting.clear();
                    for (Vehicle v : passedVehicles) {
                        System.out.println("    Vehicle " + v.getId() + " passed through.");
                        v.accelerate(30);
                        v.brake(30);
                    }
                } else {
                    System.out.println("  No vehicles waiting at this approach.");
                }
            } else {
                System.out.println("  Light " + light.getId() + " is " + light.getCurrentState() + ". Vehicles must wait.");
            }
        }
        System.out.println("--- End Intersection " + id + " Traffic Control ---");
    }
}