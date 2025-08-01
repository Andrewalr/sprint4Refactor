package com.fdmgroup.SpringBootBankApp.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "CHECKING_ACCOUNT")
public class CheckingAccount extends Account {

    @Column(name = "NEXT_CHECK_NUMBER", nullable = false)
    private int nextCheckNumber;

    public CheckingAccount() {}

    public CheckingAccount(BigDecimal balance, Customer customer, int nextCheckNumber) {
        super(balance, customer);
        this.nextCheckNumber = nextCheckNumber;
    }

    // Getters and Setters
    public int getNextCheckNumber() {
        return nextCheckNumber;
    }

    public void setNextCheckNumber(int nextCheckNumber) {
        this.nextCheckNumber = nextCheckNumber;
    }
}
