package org.logesh.managers;

import org.logesh.enums.ReservationStatus;
import org.logesh.enums.VehicleStatus;
import org.logesh.models.RentalStore;
import org.logesh.models.Reservation;
import org.logesh.strategies.payments.PaymentStrategy;

public class PaymentManager {

    private final ReservationManager reservationManager;
    private final RentalStoreManager rentalStoreManager;

    public PaymentManager(ReservationManager reservationManager, RentalStoreManager rentalStoreManager) {
        this.reservationManager = reservationManager;
        this.rentalStoreManager = rentalStoreManager;
    }

    public boolean processPayment(Reservation reservation, PaymentStrategy paymentStrategy) {
        boolean isPaymentSuccessful = paymentStrategy.pay(reservation);
        ReservationStatus newStatus = isPaymentSuccessful
                ? ReservationStatus.COMPLETED
                : ReservationStatus.PAYMENT_FAILED;
        reservationManager.mutateStateOfReservation(reservation, newStatus);
        if (isPaymentSuccessful) {
            // remove vehicle listing from pickup store
            rentalStoreManager.getRentalStore(reservation.getPickupStore().getId()).removeVehicle(reservation.getVehicle());
            // add vehicle listing to drop store
            rentalStoreManager.getRentalStore(reservation.getDropStore().getId()).addVehicle(reservation.getVehicle());
            // mutate state of vehicle to AVAILABLE
            rentalStoreManager.getRentalStore(reservation.getDropStore().getId()).mutateStateOfVehicle(reservation.getVehicle(), VehicleStatus.AVAILABLE);
        }
        return isPaymentSuccessful;
    }

}