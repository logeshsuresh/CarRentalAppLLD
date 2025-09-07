package org.logesh.models;

import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;

public class LuxuryVehicle extends Vehicle {

    private static final double BASE_PRICE = 200;

    public LuxuryVehicle(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year, VehicleType.LUXURY, VehicleStatus.AVAILABLE, BASE_PRICE);
    }

}
