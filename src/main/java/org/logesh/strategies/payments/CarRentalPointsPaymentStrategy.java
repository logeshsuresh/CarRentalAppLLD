package org.logesh.strategies.payments;

import org.logesh.models.Reservation;

public class CarRentalPointsPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean pay(Reservation reservation) {
        System.out.println("Payment via points");
        if (reservation.getUser().getPoints() >= reservation.getTotalAmount()) {
            reservation.getUser().updatePoints(reservation.getTotalAmount());
            return true;
        }
        return false;
    }

}
