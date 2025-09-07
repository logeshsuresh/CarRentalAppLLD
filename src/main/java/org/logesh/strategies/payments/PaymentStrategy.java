package org.logesh.strategies.payments;

import org.logesh.models.Reservation;

public interface PaymentStrategy {
    public boolean pay(Reservation reservation);
}
