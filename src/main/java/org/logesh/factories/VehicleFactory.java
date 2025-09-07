package org.logesh.factories;

import org.logesh.enums.VehicleType;
import org.logesh.models.*;

public class VehicleFactory {

    public static Vehicle createVehicle(VehicleType type, String registrationNumber, String make, String model, int year) {
        switch (type) {
            case VAN:
                return new VanVehicle(registrationNumber, make, model, year);
            case TRUCK:
                return new TruckVehicle(registrationNumber, make, model, year);
            case SUV:
                return new SUVVehicle(registrationNumber, make, model, year);
            case SEDAN:
                return new SedanVehicle(registrationNumber, make, model, year);
            case LUXURY:
                return new LuxuryVehicle(registrationNumber, make, model, year);
            case ECONOMY:
                return new EconomyVehicle(registrationNumber, make, model, year);
            case COMPACT:
                return new CompactVehicle(registrationNumber, make, model, year);
            default:
                throw new IllegalArgumentException("Unsupported vehicle type: " + type);
        }
    }

}