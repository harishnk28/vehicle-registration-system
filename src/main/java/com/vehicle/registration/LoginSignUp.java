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
            return false; // User already exists
        }
        users.put(emailId, password);
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        return true;
    }
}
