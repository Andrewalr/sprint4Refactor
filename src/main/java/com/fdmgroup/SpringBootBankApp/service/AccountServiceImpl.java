package com.fdmgroup.SpringBootBankApp.service;

import com.fdmgroup.SpringBootBankApp.dto.AccountRequestDTO;
import com.fdmgroup.SpringBootBankApp.dto.AccountResponseDTO;
import com.fdmgroup.SpringBootBankApp.entity.*;
import com.fdmgroup.SpringBootBankApp.exception.ResourceNotFoundException;
import com.fdmgroup.SpringBootBankApp.repository.AccountRepository;
import com.fdmgroup.SpringBootBankApp.repository.CustomerRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public AccountServiceImpl(CustomerRepository customerRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponseDTO createAccount(AccountRequestDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + dto.getCustomerId()));

        Account account;
        switch (dto.getAccountType().toUpperCase()) {
            case "SAVINGS":
                if (dto.getInterestRate() == null) {
                    throw new IllegalArgumentException("Interest rate must be provided for savings account.");
                }
                account = new SavingsAccount(dto.getBalance(), customer, dto.getInterestRate());
                break;

            case "CHECKING":
                if (dto.getNextCheckNumber() == null) {
                    throw new IllegalArgumentException("Next check number must be provided for checking account.");
                }
                account = new CheckingAccount(dto.getBalance(), customer, dto.getNextCheckNumber());
                break;

            default:
                throw new IllegalArgumentException("Invalid account type: " + dto.getAccountType());
        }

        Account saved = accountRepository.save(account);
        return new AccountResponseDTO(saved.getAccountId(), saved.getBalance(), dto.getAccountType().toUpperCase());
    }

    @Override
    public List<AccountResponseDTO> getAccountsByCustomerCity(String city) {
        List<Account> accounts = accountRepository.findAccountsByCustomerCity(city);

        return accounts.stream().map(account -> {
            String type;
            if (account instanceof SavingsAccount) {
                type = "SAVINGS";
            } else if (account instanceof CheckingAccount) {
                type = "CHECKING";
            } else {
                type = "UNKNOWN";
            }

            return new AccountResponseDTO(
                account.getAccountId(),
                account.getBalance(),
                type
            );
        }).toList();
    }

}
