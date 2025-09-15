public abstract class Vehicle {
    protected String id;
    protected String type;
    protected int speed;

    public Vehicle(String id, String type) {
        this.id = id;
        this.type = type;
        this.speed = 0;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public int getSpeed() { return speed; }

    public void accelerate(int amount) {
        this.speed += amount;
        System.out.println(type + " " + id + " accelerates to " + speed + " km/h.");
    }

    public void brake(int amount) {
        this.speed = Math.max(0, this.speed - amount);
        System.out.println(type + " " + id + " brakes to " + speed + " km/h.");
    }

    public abstract void displayInfo();
}