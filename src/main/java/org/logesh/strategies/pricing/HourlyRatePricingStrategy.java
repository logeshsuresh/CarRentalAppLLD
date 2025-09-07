package org.logesh.strategies.pricing;

import org.logesh.models.Reservation;

public class HourlyRatePricingStrategy implements PricingStrategy {

    @Override
    public double calculate(Reservation reservation) {
        long durationMillis = reservation.getEndTime() - reservation.getStartTime();
        long hours = (long) Math.ceil(durationMillis / (1000.0 * 60 * 60)); // Round up partial hour
        return reservation.getVehicle().getBaseRentalPrice() * hours;
    }

}