package org.logesh.strategies.pricing;

import org.logesh.models.Reservation;

public class MonthlyRatePricingStrategy implements PricingStrategy {

    @Override
    public double calculate(Reservation reservation) {
        long durationMillis = reservation.getEndTime() - reservation.getStartTime();
        long months = (long) Math.ceil(durationMillis / (1000.0 * 60 * 60 * 24 * 30.0)); // Approx month = 30 days
        return reservation.getVehicle().getBaseRentalPrice() * months;
    }

}