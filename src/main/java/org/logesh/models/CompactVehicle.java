package org.logesh.models;

import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;


public class CompactVehicle extends Vehicle {

    private static final double BASE_PRICE = 75;

    public CompactVehicle(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year, VehicleType.COMPACT, VehicleStatus.AVAILABLE, BASE_PRICE);
    }

}
