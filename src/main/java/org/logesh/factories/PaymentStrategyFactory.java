package org.logesh.factories;

import org.logesh.enums.PaymentType;
import org.logesh.strategies.payments.CarRentalPointsPaymentStrategy;
import org.logesh.strategies.payments.CreditCardPaymentStrategy;
import org.logesh.strategies.payments.PaymentStrategy;
import org.logesh.strategies.payments.UpiPaymentStrategy;

public class PaymentStrategyFactory {

    public static PaymentStrategy getPaymentStrategy(PaymentType paymentType) {
        switch (paymentType) {
            case CAR_RENTAL_POINTS -> new CarRentalPointsPaymentStrategy();
            case CREDIT_CARD -> new CreditCardPaymentStrategy();
            case UPI -> new UpiPaymentStrategy();
        }
        throw new IllegalArgumentException("Payment Type not found");
    }

}
