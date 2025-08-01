package com.fdmgroup.SpringBootBankApp.controller;

import com.fdmgroup.SpringBootBankApp.dto.AccountRequestDTO;
import com.fdmgroup.SpringBootBankApp.dto.AccountResponseDTO;
import com.fdmgroup.SpringBootBankApp.service.AccountService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/accounts")
@Tag(name = "Account API", description = "Endpoints for managing bank accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @Operation(summary = "Create a new bank account")
    @PostMapping
    public ResponseEntity<AccountResponseDTO> create(@Valid @RequestBody AccountRequestDTO dto) {
        return ResponseEntity.status(201).body(service.createAccount(dto));
    }
    
    @Operation(summary = "Get all accounts where the customer's city matches")
    @GetMapping("/city/{city}")
    public ResponseEntity<List<AccountResponseDTO>> getByCity(@PathVariable String city) {
        return ResponseEntity.ok(service.getAccountsByCustomerCity(city));
    }
}
