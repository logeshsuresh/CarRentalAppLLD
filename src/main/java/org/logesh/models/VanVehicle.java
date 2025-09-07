package org.logesh.models;

import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;

public class VanVehicle extends Vehicle {

    private static final double BASE_PRICE = 65;

    public VanVehicle(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year, VehicleType.VAN, VehicleStatus.AVAILABLE, BASE_PRICE);
    }

}
