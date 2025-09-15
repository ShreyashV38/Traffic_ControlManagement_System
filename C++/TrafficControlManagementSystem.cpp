#include <iostream>
#include <vector>
#include <string>
#include <memory> // For smart pointers
#include <algorithm>

// Use enum class for type safety
enum class TrafficLightState { RED, YELLOW, GREEN };

// Abstract base class for Vehicle
class Vehicle {
protected:
    std::string id;
    std::string type;
    int speed;
public:
    Vehicle(std::string id, std::string type) : id(id), type(type), speed(0) {}
    virtual ~Vehicle() = default; // Virtual destructor is important for polymorphism

    void accelerate(int amount) {
        this->speed += amount;
        std::cout << "  -> " << type << " " << id << " accelerates to " << speed << " km/h." << std::endl;
    }
    void brake(int amount) {
        this->speed = std::max(0, this->speed - amount);
        std::cout << "  -> " << type << " " << id << " brakes to " << speed << " km/h." << std::endl;
    }
    std::string getId() const { return id; }
    std::string getType() const { return type; }

    // Pure virtual function makes this class abstract
    virtual void displayInfo() const = 0;
};

class Car : public Vehicle {
private:
    std::string make;
    std::string model;
public:
    Car(std::string id, std::string make, std::string model) : Vehicle(id, "Car"), make(make), model(model) {}

    void displayInfo() const override {
        std::cout << "Car ID: " << id << ", Make: " << make << ", Model: " << model << ", Speed: " << speed << " km/h." << std::endl;
    }
};

class TrafficLight {
private:
    std::string id;
    TrafficLightState currentState;
public:
    TrafficLight(std::string id) : id(id), currentState(TrafficLightState::RED) {}
    
    TrafficLightState getCurrentState() const { return currentState; }
    std::string getId() const { return id; }

    void simulateCycleStep() {
        switch (currentState) {
            case TrafficLightState::RED:
                std::cout << "  Light " << id << " changing to GREEN." << std::endl;
                currentState = TrafficLightState::GREEN;
                break;
            case TrafficLightState::GREEN:
                std::cout << "  Light " << id << " changing to YELLOW." << std::endl;
                currentState = TrafficLightState::YELLOW;
                break;
            case TrafficLightState::YELLOW:
                std::cout << "  Light " << id << " changing to RED." << std::endl;
                currentState = TrafficLightState::RED;
                break;
        }
    }
};

class Intersection {
private:
    std::string id;
    std::vector<TrafficLight> trafficLights;
    std::vector<std::unique_ptr<Vehicle>> vehiclesWaiting;
public:
    Intersection(std::string id) : id(id) {}

    std::string getId() const { return id; }
    size_t getWaitingVehicleCount() const { return vehiclesWaiting.size(); }
    const std::vector<std::unique_ptr<Vehicle>>& getWaitingVehicles() const { return vehiclesWaiting; }

    void addTrafficLight(TrafficLight light) {
        trafficLights.push_back(light);
        std::cout << "Added traffic light " << light.getId() << " to intersection " << id << "." << std::endl;
    }
    void addVehicle(std::unique_ptr<Vehicle> vehicle) {
        std::cout << "Vehicle " << vehicle->getId() << " (Type: " << vehicle->getType() << ") arrived at intersection " << id << "." << std::endl;
        vehiclesWaiting.push_back(std::move(vehicle));
    }

    void controlTrafficFlow() {
        std::cout << "\n--- Intersection " << id << " Traffic Control ---" << std::endl;
        for (auto& light : trafficLights) {
            light.simulateCycleStep();
            if (light.getCurrentState() == TrafficLightState::GREEN) {
                std::cout << "  Light " << light.getId() << " is GREEN. Vehicles can proceed." << std::endl;
                if (!vehiclesWaiting.empty()) {
                    std::cout << "  " << vehiclesWaiting.size() << " vehicles are waiting. Allowing them to pass..." << std::endl;
                    for(const auto& v : vehiclesWaiting) {
                        std::cout << "    Vehicle " << v->getId() << " passed through." << std::endl;
                        v->accelerate(40);
                        v->brake(40);
                    }
                    vehiclesWaiting.clear();
                } else {
                     std::cout << "  No vehicles waiting at this approach." << std::endl;
                }
            }
        }
        std::cout << "--- End Intersection " << id << " Traffic Control ---" << std::endl;
    }
};

class TrafficControlSystem {
private:
    std::vector<std::unique_ptr<Intersection>> intersections;
public:
    void addIntersection(std::unique_ptr<Intersection> intersection) {
        std::cout << "Added intersection " << intersection->getId() << " to the system." << std::endl;
        intersections.push_back(std::move(intersection));
    }
    void runSimulation(int cycles) {
        std::cout << "\n===== Starting Traffic Simulation for " << cycles << " cycles =====" << std::endl;
        for (int i = 0; i < cycles; ++i) {
            std::cout << "\n--- SIMULATION CYCLE " << (i + 1) << " ---" << std::endl;
            for (auto& intersection : intersections) {
                intersection->controlTrafficFlow();
            }
        }
        std::cout << "\n===== Simulation Finished =====" << std::endl;
    }
    void getSystemStatus() const {
        std::cout << "\n===== Current System Status =====" << std::endl;
        for(const auto& intersection : intersections) {
            std::cout << "Intersection ID: " << intersection->getId() << std::endl;
            std::cout << "  Vehicles Waiting: " << intersection->getWaitingVehicleCount() << std::endl;
            for(const auto& v : intersection->getWaitingVehicles()) {
                std::cout << "    ";
                v->displayInfo();
            }
            std::cout << "---------------------------------" << std::endl;
        }
        std::cout << "=================================" << std::endl;
    }
};

int main() {
    TrafficControlSystem tcs;
    auto mainElm = std::make_unique<Intersection>("Main & Elm");
    auto firstBroad = std::make_unique<Intersection>("First & Broad");

    mainElm->addTrafficLight(TrafficLight("MainStreetLight"));
    firstBroad->addTrafficLight(TrafficLight("FirstAveLight"));
    
    mainElm->addVehicle(std::make_unique<Car>("C001", "Toyota", "Corolla"));
    mainElm->addVehicle(std::make_unique<Car>("C002", "Honda", "Civic"));
    firstBroad->addVehicle(std::make_unique<Car>("C003", "Ford", "F-150"));
    
    tcs.addIntersection(std::move(mainElm));
    tcs.addIntersection(std::move(firstBroad));

    tcs.getSystemStatus();
    tcs.runSimulation(2);
    tcs.getSystemStatus();

    return 0;
}