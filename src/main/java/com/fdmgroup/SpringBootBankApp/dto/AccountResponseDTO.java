package com.fdmgroup.SpringBootBankApp.dto;

import java.math.BigDecimal;

public class AccountResponseDTO {
    private Long accountId;
    private BigDecimal balance;
    private String accountType;

    public AccountResponseDTO() {}

    public AccountResponseDTO(Long accountId, BigDecimal balance, String accountType) {
        this.accountId = accountId;
        this.balance = balance;
        this.accountType = accountType;
    }

    public Long getAccountId() {
        return accountId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
