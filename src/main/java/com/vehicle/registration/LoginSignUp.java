package com.vehicle.registration;

import java.util.HashMap;
import java.util.Map;

public class LoginSignUp {
    private static Map<String, String> users = new HashMap<>(); // email -> password
    private String name;
    private String emailId;
    private String password;

    public boolean login(String emailId, String password) {
        return users.containsKey(emailId) && users.get(emailId).equals(password);
    }

    public boolean signUp(String name, String emailId, String password) {
        if (users.containsKey(emailId)) {
            System.out.println("User already exists.");
            return false; // User already exists
        }
        users.put(emailId, password);
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        System.out.println("Sign up successful for " + name);
        return true;
    }
}
