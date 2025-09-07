package org.logesh.models;

import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;

public class EconomyVehicle extends Vehicle {

    private static final double BASE_PRICE = 50.0;

    public EconomyVehicle(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year, VehicleType.ECONOMY, VehicleStatus.AVAILABLE, BASE_PRICE);
    }

}
