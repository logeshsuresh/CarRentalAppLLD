package org.logesh.managers;

import org.logesh.enums.PricingType;
import org.logesh.enums.ReservationStatus;
import org.logesh.enums.VehicleStatus;
import org.logesh.factories.PricingStrategyFactory;
import org.logesh.models.RentalStore;
import org.logesh.models.Reservation;
import org.logesh.models.User;
import org.logesh.models.Vehicle;
import org.logesh.strategies.pricing.PricingStrategy;

import java.util.Map;
import java.util.UUID;

public class ReservationManager {

    private final Map<String, Reservation> reservations;
    private final RentalStoreManager rentalStoreManager;

    public ReservationManager(Map<String, Reservation> reservations, RentalStoreManager rentalStoreManager) {
        this.reservations = reservations;
        this.rentalStoreManager = rentalStoreManager;
    }

    public Reservation createReservation(User user, Vehicle vehicle, long startTime, long endTime, RentalStore pickupStore, RentalStore dropStore, PricingType pricingType) {
        if (!this.rentalStoreManager.getRentalStore(pickupStore.getId()).isVehicleAvailable(vehicle)) {
            throw new RuntimeException("Vehicle not available");
        }
        rentalStoreManager.getRentalStore(pickupStore.getId()).mutateStateOfVehicle(vehicle, VehicleStatus.RESERVED);
        PricingStrategy pricingStrategy = PricingStrategyFactory.getPricingStrategy(pricingType);
        Reservation reservation = Reservation.builder()
                .reservationId(UUID.randomUUID().toString())
                .user(user)
                .vehicle(vehicle)
                .startTime(startTime)
                .endTime(endTime)
                .pickupStore(pickupStore)
                .dropStore(dropStore)
                .reservationStatus(ReservationStatus.PENDING)
                .build();
        double totalAmount = pricingStrategy.calculate(reservation);
        reservation.setTotalAmount(totalAmount);
        reservations.put(reservation.getReservationId(), reservation);
        return reservation;
    }

    public void mutateStateOfReservation(Reservation reservation, ReservationStatus reservationStatus) {
        reservation.setReservationStatus(reservationStatus);
        reservations.put(reservation.getReservationId(), reservation);
    }

}
