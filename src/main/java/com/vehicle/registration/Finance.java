package com.vehicle.registration;

public class Finance {
    private double balance = 0.0;
    private String database = "FinanceDB";

    public void poolFunds(double amount) {
        balance += amount;
        System.out.println("Funds pooled. Current balance: " + balance);
    }

    public void economicDevelopment() {
        if (balance > 10000) {
            System.out.println("Economic development projects can be funded.");
        } else {
            System.out.println("Insufficient funds for economic development.");
        }
    }

    public void betterDecisionMaking() {
        System.out.println("Making better financial decisions based on database: " + database);
    }
}
