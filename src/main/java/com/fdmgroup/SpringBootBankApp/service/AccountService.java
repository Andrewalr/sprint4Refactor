package com.fdmgroup.SpringBootBankApp.service;

import java.util.List;

import com.fdmgroup.SpringBootBankApp.dto.AccountRequestDTO;
import com.fdmgroup.SpringBootBankApp.dto.AccountResponseDTO;

public interface AccountService {
    AccountResponseDTO createAccount(AccountRequestDTO dto);
    List<AccountResponseDTO> getAccountsByCustomerCity(String city);

}
