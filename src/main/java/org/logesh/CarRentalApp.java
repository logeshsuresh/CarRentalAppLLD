package org.logesh;

import org.logesh.enums.PricingType;
import org.logesh.enums.VehicleType;
import org.logesh.enums.PaymentType;
import org.logesh.factories.PaymentStrategyFactory;
import org.logesh.factories.VehicleFactory;
import org.logesh.managers.PaymentManager;
import org.logesh.managers.RentalStoreManager;
import org.logesh.managers.ReservationManager;
import org.logesh.models.*;

import java.util.HashMap;

public class CarRentalApp {

    public static void main(String[] args) {
        // STEP 1: Initialize managers
        RentalStoreManager rentalStoreManager = new RentalStoreManager(new HashMap<>());
        ReservationManager reservationManager = new ReservationManager(new HashMap<>(), rentalStoreManager);
        PaymentManager paymentManager = new PaymentManager(reservationManager, rentalStoreManager);

        // STEP 2: Create rental stores
        RentalStore store1 = rentalStoreManager.createRentalStore(
                "Downtown Rentals",
                new Location("MG Road", "Bangalore", "Karnataka", "560001"),
                new HashMap<>()
        );

        RentalStore store2 = rentalStoreManager.createRentalStore(
                "Airport Rentals",
                new Location("Kempegowda Airport", "Bangalore", "Karnataka", "560300"),
                new HashMap<>()
        );

        // STEP 3: Add vehicles to store1
        Vehicle car1 = VehicleFactory.createVehicle(VehicleType.SEDAN, "KA01AB1234", "Honda", "City", 2021);
        Vehicle car2 = VehicleFactory.createVehicle(VehicleType.SUV, "KA02CD5678", "Toyota", "Fortuner", 2022);

        store1.addVehicle(car1);
        store1.addVehicle(car2);

        // STEP 4: Create a user
        User user = new User("Logesh", "logesh@example.com", "DL12345");

        // STEP 5: Create a reservation for car1
        Reservation reservation = reservationManager.createReservation(
                user,
                car1,
                System.currentTimeMillis(),
                System.currentTimeMillis() + (2 * 60 * 60 * 1000), // 2 hours later
                store1,
                store2,
                PricingType.HOURLY
        );

        System.out.println("Reservation created: " + reservation);

        // STEP 6: Process payment using UPI
        boolean paymentSuccess = paymentManager.processPayment(
                reservation,
                PaymentStrategyFactory.getPaymentStrategy(PaymentType.UPI)
        );

        if (paymentSuccess) {
            System.out.println("Payment successful! Reservation completed.");
        } else {
            System.out.println("Payment failed! Please try again.");
        }

        // STEP 7: Verify vehicle moved from store1 -> store2
        System.out.println("Vehicles in Store1: " + store1.getVehicles().keySet());
        System.out.println("Vehicles in Store2: " + store2.getVehicles().keySet());
    }
}