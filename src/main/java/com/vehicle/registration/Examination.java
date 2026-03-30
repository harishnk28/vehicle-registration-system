package com.vehicle.registration;

public class Examination {
    public boolean isEligibleCandidate(String name, String signature) {
        // For demonstration, assume signature is not empty and name is not empty
        if (name != null && !name.isEmpty() && signature != null && !signature.isEmpty()) {
            System.out.println(name + " is eligible for examination.");
            return true;
        } else {
            System.out.println("Candidate is not eligible.");
            return false;
        }
    }
}
