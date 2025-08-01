package com.fdmgroup.SpringBootBankApp.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "SAVINGS_ACCOUNT")
public class SavingsAccount extends Account {

    @Column(name = "INTEREST_RATE", nullable = false)
    private double interestRate;

    public SavingsAccount() {}

    public SavingsAccount(BigDecimal balance, Customer customer, double interestRate) {
        super(balance, customer);
        this.interestRate = interestRate;
    }

    // Getters and Setters
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}
