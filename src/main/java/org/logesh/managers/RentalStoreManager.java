package org.logesh.managers;

import org.logesh.models.Location;
import org.logesh.models.RentalStore;

import java.util.Map;
import java.util.UUID;

public class RentalStoreManager {

    private final Map<String, RentalStore> rentalStores;

    public RentalStoreManager(Map<String, RentalStore> rentalStores) {
        this.rentalStores = rentalStores;
    }

    // Create a new rental store
    public RentalStore createRentalStore(String name, Location location, Map<String, org.logesh.models.Vehicle> vehicles) {
        RentalStore store = new RentalStore(name, location, vehicles);
        rentalStores.put(store.getId(), store);
        return store;
    }

    // Get a store by ID
    public RentalStore getRentalStore(String storeId) {
        return rentalStores.get(storeId);
    }

    // Get all stores
    public Map<String, RentalStore> getAllRentalStores() {
        return rentalStores;
    }

    // Remove a store
    public void removeRentalStore(String storeId) {
        rentalStores.remove(storeId);
    }

    // Check if a store exists
    public boolean storeExists(String storeId) {
        return rentalStores.containsKey(storeId);
    }

}