from enum import Enum
from abc import ABC, abstractmethod
import math

# Use Enum for fixed states
class TrafficLightState(Enum):
    RED = 1
    YELLOW = 2
    GREEN = 3

# Abstract Base Class for Vehicle
class Vehicle(ABC):
    def __init__(self, vehicle_id, vehicle_type):
        self.id = vehicle_id
        self.type = vehicle_type
        self.speed = 0

    def accelerate(self, amount):
        self.speed += amount
        print(f"  -> {self.type} {self.id} accelerates to {self.speed} km/h.")

    def brake(self, amount):
        self.speed = max(0, self.speed - amount)
        print(f"  -> {self.type} {self.id} brakes to {self.speed} km/h.")

    @abstractmethod
    def display_info(self):
        pass

# Car inherits from Vehicle
class Car(Vehicle):
    def __init__(self, vehicle_id, make, model):
        super().__init__(vehicle_id, "Car")
        self.make = make
        self.model = model

    def display_info(self):
        print(f"Car ID: {self.id}, Make: {self.make}, Model: {self.model}, Speed: {self.speed} km/h.")

    def honk(self):
        print(f"Car {self.id} honks! Beep beep!")

class TrafficLight:
    def __init__(self, light_id, green_dur, yellow_dur, red_dur):
        self.id = light_id
        self.current_state = TrafficLightState.RED
        self.green_duration_sec = green_dur
        self.yellow_duration_sec = yellow_dur
        self.red_duration_sec = red_dur

    def simulate_cycle_step(self):
        if self.current_state == TrafficLightState.RED:
            print(f"  Light {self.id} changing to GREEN (for {self.green_duration_sec}s).")
            self.current_state = TrafficLightState.GREEN
        elif self.current_state == TrafficLightState.GREEN:
            print(f"  Light {self.id} changing to YELLOW (for {self.yellow_duration_sec}s).")
            self.current_state = TrafficLightState.YELLOW
        elif self.current_state == TrafficLightState.YELLOW:
            print(f"  Light {self.id} changing to RED (for {self.red_duration_sec}s).")
            self.current_state = TrafficLightState.RED

class Intersection:
    def __init__(self, intersection_id):
        self.id = intersection_id
        self.traffic_lights = []
        self.vehicles_waiting = []

    def add_traffic_light(self, light):
        self.traffic_lights.append(light)
        print(f"Added traffic light {light.id} to intersection {self.id}.")

    def add_vehicle(self, vehicle):
        self.vehicles_waiting.append(vehicle)
        print(f"Vehicle {vehicle.id} (Type: {vehicle.type}) arrived at intersection {self.id}.")

    def control_traffic_flow(self):
        print(f"\n--- Intersection {self.id} Traffic Control ---")
        for light in self.traffic_lights:
            light.simulate_cycle_step()
            if light.current_state == TrafficLightState.GREEN:
                print(f"  Light {light.id} is GREEN. Vehicles can proceed.")
                if self.vehicles_waiting:
                    print(f"  {len(self.vehicles_waiting)} vehicles are waiting. Allowing them to pass...")
                    # Process vehicles and clear the waiting list
                    for v in self.vehicles_waiting:
                        print(f"    Vehicle {v.id} passed through.")
                        v.accelerate(40)
                        v.brake(40)
                    self.vehicles_waiting.clear()
                else:
                    print("  No vehicles waiting at this approach.")
            else:
                print(f"  Light {light.id} is {light.current_state.name}. Vehicles must wait.")
        print(f"--- End Intersection {self.id} Traffic Control ---")

class TrafficControlSystem:
    def __init__(self):
        self.intersections = []

    def add_intersection(self, intersection):
        self.intersections.append(intersection)
        print(f"Added intersection {intersection.id} to the system.")

    def run_simulation(self, cycles):
        print(f"\n===== Starting Traffic Simulation for {cycles} cycles =====")
        for i in range(cycles):
            print(f"\n--- SIMULATION CYCLE {i + 1} ---")
            for intersection in self.intersections:
                intersection.control_traffic_flow()
        print("\n===== Simulation Finished =====")

    def get_system_status(self):
        print("\n===== Current System Status =====")
        for intersection in self.intersections:
            print(f"Intersection ID: {intersection.id}")
            print(f"  Vehicles Waiting: {len(intersection.vehicles_waiting)}")
            for v in intersection.vehicles_waiting:
                print("    ", end="")
                v.display_info()
            print("---------------------------------")
        print("=================================")

# Main execution block
if __name__ == "__main__":
    tcs = TrafficControlSystem()
    main_elm = Intersection("Main & Elm")
    first_broad = Intersection("First & Broad")
    
    main_elm.add_traffic_light(TrafficLight("MainStreetLight", 5, 2, 8))
    first_broad.add_traffic_light(TrafficLight("FirstAveLight", 6, 2, 7))

    tcs.add_intersection(main_elm)
    tcs.add_intersection(first_broad)

    car1 = Car("C001", "Toyota", "Corolla")
    car2 = Car("C002", "Honda", "Civic")
    car3 = Car("C003", "Ford", "F-150")

    main_elm.add_vehicle(car1)
    main_elm.add_vehicle(car2)
    first_broad.add_vehicle(car3)
    
    tcs.get_system_status()
    tcs.run_simulation(2)
    tcs.get_system_status()