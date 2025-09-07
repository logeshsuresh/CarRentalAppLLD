package org.logesh.models;

import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;

public class SUVVehicle extends Vehicle {

    private static final double BASE_PRICE = 150.0;

    public SUVVehicle(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year, VehicleType.SUV, VehicleStatus.AVAILABLE, BASE_PRICE);
    }

}
