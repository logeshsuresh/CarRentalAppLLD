package org.logesh.models;

import lombok.Data;
import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;

@Data
public abstract class Vehicle {

    private String registrationNumber;
    private String make;
    private String model;
    private int year;
    private VehicleType vehicleType;
    private VehicleStatus vehicleStatus;
    private double baseRentalPrice;

    public Vehicle(String registrationNumber, String make, String model, int year, VehicleType vehicleType, VehicleStatus vehicleStatus, double baseRentalPrice) {
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.vehicleType = vehicleType;
        this.vehicleStatus = vehicleStatus;
        this.baseRentalPrice = baseRentalPrice;
    }

}
