package org.logesh.strategies.pricing;

import org.logesh.models.Reservation;

public class DailyRatePricingStrategy implements PricingStrategy {

    @Override
    public double calculate(Reservation reservation) {
        long durationMillis = reservation.getEndTime() - reservation.getStartTime();
        long days = (long) Math.ceil(durationMillis / (1000.0 * 60 * 60 * 24)); // Round up partial day
        return reservation.getVehicle().getBaseRentalPrice() * days;
    }

}