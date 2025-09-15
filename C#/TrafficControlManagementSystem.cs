using System;
using System.Collections.Generic;
using System.Linq;

public enum TrafficLightState { RED, YELLOW, GREEN }

public abstract class Vehicle
{
    public string Id { get; protected set; }
    public string Type { get; protected set; }
    public int Speed { get; protected set; }

    public Vehicle(string id, string type)
    {
        this.Id = id;
        this.Type = type;
        this.Speed = 0;
    }

    public void Accelerate(int amount)
    {
        this.Speed += amount;
        Console.WriteLine($"  -> {Type} {Id} accelerates to {Speed} km/h.");
    }

    public void Brake(int amount)
    {
        this.Speed = Math.Max(0, this.Speed - amount);
        Console.WriteLine($"  -> {Type} {Id} brakes to {Speed} km/h.");
    }

    public abstract void DisplayInfo();
}

public class Car : Vehicle
{
    public string Make { get; private set; }
    public string Model { get; private set; }

    public Car(string id, string make, string model) : base(id, "Car")
    {
        this.Make = make;
        this.Model = model;
    }

    public override void DisplayInfo()
    {
        Console.WriteLine($"Car ID: {Id}, Make: {Make}, Model: {Model}, Speed: {Speed} km/h.");
    }
}

public class TrafficLight
{
    public string Id { get; private set; }
    public TrafficLightState CurrentState { get; private set; }

    public TrafficLight(string id)
    {
        this.Id = id;
        this.CurrentState = TrafficLightState.RED;
    }

    public void SimulateCycleStep()
    {
        switch (CurrentState)
        {
            case TrafficLightState.RED:
                Console.WriteLine($"  Light {Id} changing to GREEN.");
                CurrentState = TrafficLightState.GREEN;
                break;
            case TrafficLightState.GREEN:
                Console.WriteLine($"  Light {Id} changing to YELLOW.");
                CurrentState = TrafficLightState.YELLOW;
                break;
            case TrafficLightState.YELLOW:
                Console.WriteLine($"  Light {Id} changing to RED.");
                CurrentState = TrafficLightState.RED;
                break;
        }
    }
}

public class Intersection
{
    public string Id { get; private set; }
    private List<TrafficLight> trafficLights;
    private List<Vehicle> vehiclesWaiting;
    
    public IReadOnlyList<Vehicle> WaitingVehicles => vehiclesWaiting.AsReadOnly();

    public Intersection(string id)
    {
        this.Id = id;
        this.trafficLights = new List<TrafficLight>();
        this.vehiclesWaiting = new List<Vehicle>();
    }

    public void AddTrafficLight(TrafficLight light)
    {
        trafficLights.Add(light);
        Console.WriteLine($"Added traffic light {light.Id} to intersection {Id}.");
    }

    public void AddVehicle(Vehicle vehicle)
    {
        vehiclesWaiting.Add(vehicle);
        Console.WriteLine($"Vehicle {vehicle.Id} (Type: {vehicle.Type}) arrived at intersection {Id}.");
    }

    public void ControlTrafficFlow()
    {
        Console.WriteLine($"\n--- Intersection {Id} Traffic Control ---");
        foreach (var light in trafficLights)
        {
            light.SimulateCycleStep();
            if (light.CurrentState == TrafficLightState.GREEN)
            {
                Console.WriteLine($"  Light {light.Id} is GREEN. Vehicles can proceed.");
                if (vehiclesWaiting.Any())
                {
                    Console.WriteLine($"  {vehiclesWaiting.Count} vehicles are waiting. Allowing them to pass...");
                    foreach (var v in vehiclesWaiting)
                    {
                        Console.WriteLine($"    Vehicle {v.Id} passed through.");
                        v.Accelerate(40);
                        v.Brake(40);
                    }
                    vehiclesWaiting.Clear();
                }
                else
                {
                    Console.WriteLine("  No vehicles waiting at this approach.");
                }
            }
        }
        Console.WriteLine($"--- End Intersection {Id} Traffic Control ---");
    }
}

public class TrafficControlSystem
{
    private List<Intersection> intersections = new List<Intersection>();

    public void AddIntersection(Intersection intersection)
    {
        intersections.Add(intersection);
        Console.WriteLine($"Added intersection {intersection.Id} to the system.");
    }

    public void RunSimulation(int cycles)
    {
        Console.WriteLine($"\n===== Starting Traffic Simulation for {cycles} cycles =====");
        for (int i = 0; i < cycles; i++)
        {
            Console.WriteLine($"\n--- SIMULATION CYCLE {i + 1} ---");
            foreach (var intersection in intersections)
            {
                intersection.ControlTrafficFlow();
            }
        }
        Console.WriteLine("\n===== Simulation Finished =====");
    }
    
    public void GetSystemStatus()
    {
        Console.WriteLine("\n===== Current System Status =====");
        foreach(var intersection in intersections)
        {
            Console.WriteLine($"Intersection ID: {intersection.Id}");
            Console.WriteLine($"  Vehicles Waiting: {intersection.WaitingVehicles.Count}");
            foreach(var v in intersection.WaitingVehicles)
            {
                Console.Write("    ");
                v.DisplayInfo();
            }
            Console.WriteLine("---------------------------------");
        }
        Console.WriteLine("=================================");
    }

    public static void Main(string[] args)
    {
        var tcs = new TrafficControlSystem();
        var mainElm = new Intersection("Main & Elm");
        var firstBroad = new Intersection("First & Broad");

        mainElm.AddTrafficLight(new TrafficLight("MainStreetLight"));
        firstBroad.AddTrafficLight(new TrafficLight("FirstAveLight"));

        mainElm.AddVehicle(new Car("C001", "Toyota", "Corolla"));
        mainElm.AddVehicle(new Car("C002", "Honda", "Civic"));
        firstBroad.AddVehicle(new Car("C003", "Ford", "F-150"));
        
        tcs.AddIntersection(mainElm);
        tcs.AddIntersection(firstBroad);

        tcs.GetSystemStatus();
        tcs.RunSimulation(2);
        tcs.GetSystemStatus();
    }
}