package org.logesh.strategies.payments;

import org.logesh.models.Reservation;

public class UpiPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean pay(Reservation reservation) {
        System.out.println("Payment via UPI");
        return true;
    }

}
