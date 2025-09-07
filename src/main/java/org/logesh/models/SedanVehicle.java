package org.logesh.models;

import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;

public class SedanVehicle extends Vehicle {

    private static final double BASE_PRICE = 100.0;

    public SedanVehicle(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year, VehicleType.SEDAN, VehicleStatus.AVAILABLE, BASE_PRICE);
    }

}
