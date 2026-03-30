package com.vehicle.registration;

public class VehicleLicensing {
    public boolean provideLicenseToDrive(int age, String name, String address) {
        if (age >= 18) {
            System.out.println("License provided to: " + name + ", Address: " + address);
            return true;
        } else {
            System.out.println("License cannot be provided to: " + name + ". Age is below 18.");
            return false;
        }
    }
}
