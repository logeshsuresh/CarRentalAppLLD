package org.logesh.strategies.pricing;

import org.logesh.models.Reservation;

public interface PricingStrategy {
    public double calculate(Reservation reservation);
}
