package com.vehicle.registration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VehicleRegistrationSystemTest {

    @Test
    void testLoginSignUp() {
        LoginSignUp user = new LoginSignUp();
        assertTrue(user.signUp("John Doe", "john@example.com", "password"));
        assertTrue(user.login("john@example.com", "password"));
        assertFalse(user.login("john@example.com", "wrong"));
    }

    @Test
    void testVehicleRegistration() {
        VehicleRegistration vr = new VehicleRegistration();
        assertTrue(vr.registerVehicle("Car-123", "John"));
        assertFalse(vr.registerVehicle("Car-123", "Jane")); // Already registered
        assertEquals("Verified", vr.getDetailsAndVerify("Car-123"));
        assertEquals("Not Verified", vr.getDetailsAndVerify("Car-456"));
    }

    @Test
    void testVehicleLicensing() {
        VehicleLicensing vl = new VehicleLicensing();
        assertTrue(vl.provideLicenseToDrive(25, "John", "Address"));
        assertFalse(vl.provideLicenseToDrive(15, "Jane", "Address"));
    }

    @Test
    void testExamination() {
        Examination exam = new Examination();
        assertTrue(exam.isEligibleCandidate("John", "Signature"));
        assertFalse(exam.isEligibleCandidate("", ""));
    }

    @Test
    void testFinance() {
        Finance finance = new Finance();
        finance.poolFunds(10000);
        // Assuming balance is private, we can't directly test, but methods run without error
        assertDoesNotThrow(() -> finance.economicDevelopment());
        assertDoesNotThrow(() -> finance.betterDecisionMaking());
    }
}