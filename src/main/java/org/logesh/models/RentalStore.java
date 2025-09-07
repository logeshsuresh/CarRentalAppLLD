package org.logesh.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.logesh.enums.VehicleStatus;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentalStore {

    private String id;
    private String name;
    private Location location;
    private Map<String, Vehicle> vehicles; // registrationNumber -> Vehicle

    public RentalStore(String name, Location location, Map<String, Vehicle> vehicles) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.location = location;
        this.vehicles = vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        this.vehicles.put(vehicle.getRegistrationNumber(), vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        this.vehicles.remove(vehicle.getRegistrationNumber());
    }

    public List<Vehicle> getAvailableVehicles() {
        return vehicles.values().stream().filter(vehicle -> vehicle.getVehicleStatus() == VehicleStatus.AVAILABLE).collect(Collectors.toList());
    }

    public Vehicle getVehicle(String registrationNumber) {
        return this.vehicles.get(registrationNumber);
    }

    public void mutateStateOfVehicle(Vehicle vehicle, VehicleStatus vehicleStatus) {
        vehicle.setVehicleStatus(vehicleStatus);
        vehicles.put(vehicle.getRegistrationNumber(), vehicle);
    }

    public boolean isVehicleAvailable(Vehicle vehicle) {
        return vehicles.containsKey(vehicle.getRegistrationNumber()) && vehicle.getVehicleStatus() == VehicleStatus.AVAILABLE;
    }

}
