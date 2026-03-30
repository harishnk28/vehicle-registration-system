package com.vehicle.registration;

public class VehiclePermit {
    public boolean issuePermit(String vehicleDetails, String owner) {
        // For demonstration, always issue permit if details are not empty
        if (vehicleDetails != null && !vehicleDetails.isEmpty() && owner != null && !owner.isEmpty()) {
            System.out.println("Permit issued for vehicle: " + vehicleDetails + ", Owner: " + owner);
            return true;
        } else {
            System.out.println("Permit cannot be issued. Missing details.");
            return false;
        }
    }
}
