package com.fdmgroup.SpringBootBankApp.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class AccountRequestDTO {

    @NotNull
    private Long customerId;

    @NotNull
    private BigDecimal balance;

    @NotNull
    private String accountType; // "SAVINGS" or "CHECKING"

    private Double interestRate; // for savings
    private Integer nextCheckNumber; // for checking

    public AccountRequestDTO() {}

    // Getters and Setters
    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public Integer getNextCheckNumber() {
        return nextCheckNumber;
    }

    public void setNextCheckNumber(Integer nextCheckNumber) {
        this.nextCheckNumber = nextCheckNumber;
    }
}
