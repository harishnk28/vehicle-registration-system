package com.vehicle.registration;

import java.util.HashMap;
import java.util.Map;

public class VehicleRegistration {
    private static Map<String, String> vehicleRegistry = new HashMap<>(); // vehicleDetails -> owner

    public boolean registerVehicle(String vehicleDetails, String owner) {
        if (vehicleRegistry.containsKey(vehicleDetails)) {
            return false; // Already registered
        }
        vehicleRegistry.put(vehicleDetails, owner);
        System.out.println("Vehicle registered successfully for owner: " + owner);
        return true;
    }

    public String getDetailsAndVerify(String vehicleDetails) {
        if (vehicleRegistry.containsKey(vehicleDetails)) {
            String owner = vehicleRegistry.get(vehicleDetails);
            System.out.println("Vehicle Details: " + vehicleDetails);
            System.out.println("Owner: " + owner);
            return "Verified";
        } else {
            System.out.println("Vehicle not found.");
            return "Not Verified";
        }
    }
}
