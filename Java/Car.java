public class Car extends Vehicle {
    private String make;
    private String model;

    public Car(String id, String make, String model) {
        super(id, "Car"); // Calls the constructor of the Vehicle class
        this.make = make;
        this.model = model;
    }

    @Override
    public void displayInfo() {
        System.out.println("Car ID: " + id + ", Make: " + make + ", Model: " + model + ", Speed: " + speed + " km/h.");
    }

    public void honk() {
        System.out.println("Car " + id + " honks! Beep beep!");
    }
}