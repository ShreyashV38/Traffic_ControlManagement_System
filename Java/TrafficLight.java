public class TrafficLight {
    private String id;
    private TrafficLightState currentState;
    private int greenDurationSec;
    private int yellowDurationSec;
    private int redDurationSec;

    public TrafficLight(String id, int greenDur, int yellowDur, int redDur) {
        this.id = id;
        this.currentState = TrafficLightState.RED; // Start at RED
        this.greenDurationSec = greenDur;
        this.yellowDurationSec = yellowDur;
        this.redDurationSec = redDur;
    }

    public String getId() { return id; }
    public TrafficLightState getCurrentState() { return currentState; }

    public void changeState(TrafficLightState newState) {
        this.currentState = newState;
    }

    public void simulateCycleStep() {
        switch (currentState) {
            case RED:
                System.out.println("  Light " + id + " changing to GREEN (for " + greenDurationSec + "s).");
                changeState(TrafficLightState.GREEN);
                break;
            case GREEN:
                System.out.println("  Light " + id + " changing to YELLOW (for " + yellowDurationSec + "s).");
                changeState(TrafficLightState.YELLOW);
                break;
            case YELLOW:
                System.out.println("  Light " + id + " changing to RED (for " + redDurationSec + "s).");
                changeState(TrafficLightState.RED);
                break;
        }
    }
}