package com.vehicle.registration;

import java.util.Scanner;

public class VehicleRegistrationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Vehicle Registration System!");

        // Step 1: Sign Up
        System.out.println("\n--- Step 1: User Sign Up ---");
        System.out.println("Devops project");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        LoginSignUp user = new LoginSignUp();
        if (user.signUp(name, email, password)) {
            System.out.println("Sign up successful!");
        } else {
            System.out.println("Sign up failed. User already exists.");
            return;
        }

        // Step 2: Login
        System.out.println("\n--- Step 2: User Login ---");
        System.out.print("Enter your email: ");
        String loginEmail = scanner.nextLine();
        System.out.print("Enter your password: ");
        String loginPassword = scanner.nextLine();

        if (user.login(loginEmail, loginPassword)) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Login failed. Invalid credentials.");
            return;
        }

        // Step 3: Examination
        System.out.println("\n--- Step 3: Examination Eligibility ---");
        System.out.print("Enter your signature: ");
        String signature = scanner.nextLine();

        Examination exam = new Examination();
        if (exam.isEligibleCandidate(name, signature)) {
            System.out.println("Proceed to licensing.");
        } else {
            System.out.println("Not eligible for examination.");
            return;
        }

        // Step 4: Vehicle Licensing
        System.out.println("\n--- Step 4: Vehicle Licensing ---");
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter your address: ");
        String address = scanner.nextLine();

        VehicleLicensing license = new VehicleLicensing();
        if (license.provideLicenseToDrive(age, name, address)) {
            System.out.println("License obtained. Proceed to vehicle registration.");
        } else {
            System.out.println("License not obtained. Cannot proceed.");
            return;
        }

        // Step 5: Vehicle Registration
        System.out.println("\n--- Step 5: Vehicle Registration ---");
        System.out.print("Enter vehicle details (e.g., Car - ABC123): ");
        String vehicleDetails = scanner.nextLine();

        VehicleRegistration vehicle = new VehicleRegistration();
        if (vehicle.registerVehicle(vehicleDetails, name)) {
            System.out.println("Vehicle registered successfully.");
        } else {
            System.out.println("Vehicle registration failed. Already registered.");
            return;
        }

        // Step 6: Vehicle Permit
        System.out.println("\n--- Step 6: Vehicle Permit ---");
        VehiclePermit permit = new VehiclePermit();
        if (permit.issuePermit(vehicleDetails, name)) {
            System.out.println("Permit issued successfully.");
        } else {
            System.out.println("Permit issuance failed.");
            return;
        }

        // Step 7: Finance
        System.out.println("\n--- Step 7: Finance ---");
        System.out.print("Enter amount to pool for funds: ");
        double amount = scanner.nextDouble();

        Finance finance = new Finance();
        finance.poolFunds(amount);
        finance.economicDevelopment();
        finance.betterDecisionMaking();

        System.out.println("\nVehicle Registration Process Completed Successfully!");

        scanner.close();
    }
}