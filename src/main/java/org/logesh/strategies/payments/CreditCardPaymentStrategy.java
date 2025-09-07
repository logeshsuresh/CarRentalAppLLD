package org.logesh.strategies.payments;


import org.logesh.models.Reservation;

public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean pay(Reservation reservation) {
        System.out.println("Payment via credit card");
        return true;
    }

}
