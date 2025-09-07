package org.logesh.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.logesh.enums.ReservationStatus;

@Data
@Builder
@NoArgsConstructor
public class Reservation {

    private String reservationId;
    private User user;
    private Vehicle vehicle;
    private long startTime;
    private long endTime;
    private RentalStore pickupStore;
    private RentalStore dropStore;
    private ReservationStatus reservationStatus;
    private double totalAmount;

    public Reservation(String reservationId, User user, Vehicle vehicle, long startTime, long endTime, RentalStore pickupStore, RentalStore dropStore, ReservationStatus reservationStatus, double totalAmount) {
        this.reservationId = reservationId;
        this.user = user;
        this.vehicle = vehicle;
        this.startTime = startTime;
        this.endTime = endTime;
        this.pickupStore = pickupStore;
        this.dropStore = dropStore;
        this.reservationStatus = reservationStatus;
        this.totalAmount = totalAmount;
    }

}
