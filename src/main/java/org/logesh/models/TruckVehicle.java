package org.logesh.models;

import org.logesh.enums.VehicleStatus;
import org.logesh.enums.VehicleType;

public class TruckVehicle extends Vehicle {

    private static final double BASE_PRICE = 175;

    public TruckVehicle(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year, VehicleType.TRUCK, VehicleStatus.AVAILABLE, BASE_PRICE);
    }

}
