package com.fdmgroup.SpringBootBankApp.controller;

import com.fdmgroup.SpringBootBankApp.dto.CreateCustomerFromPostalDTO;
import com.fdmgroup.SpringBootBankApp.dto.CustomerRequestDTO;
import com.fdmgroup.SpringBootBankApp.dto.CustomerResponseDTO;
import com.fdmgroup.SpringBootBankApp.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customer API", description = "Operations related to customer management")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @Operation(summary = "Create a new customer")
    @ApiResponse(responseCode = "201", description = "Customer created successfully")
    @PostMapping
    public ResponseEntity<CustomerResponseDTO> create(@Valid @RequestBody CustomerRequestDTO dto) {
        return ResponseEntity.status(201).body(service.createCustomer(dto));
    }

    @Operation(summary = "Get a customer by ID")
    @ApiResponse(responseCode = "200", description = "Customer found")
    @ApiResponse(responseCode = "404", description = "Customer not found")
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCustomer(id));
    }

    @Operation(summary = "Get all customers", description = "Fetches a list of all customers in the system.")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list of customers")
    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAllCustomers());
    }

    @Operation(summary = "Update customer details", description = "Updates the name, city, province, and postal code of a customer.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Customer updated successfully"),
        @ApiResponse(responseCode = "404", description = "Customer not found"),
        @ApiResponse(responseCode = "400", description = "Validation failed for input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> update(@PathVariable Long id, @Valid @RequestBody CustomerRequestDTO dto) {
        return ResponseEntity.ok(service.updateCustomer(id, dto));
    }

    @Operation(summary = "Delete a customer", description = "Deletes a customer by their ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Customer deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(
    	    summary = "Create a customer using postal code",
    	    description = "Creates a new customer using name, street number, and postal code. The city and province are auto-fetched using geocoder.ca."
    	)
    	@ApiResponses({
    	    @ApiResponse(responseCode = "201", description = "Customer created successfully"),
    	    @ApiResponse(responseCode = "400", description = "Invalid input or missing postal code")
    	})
    	@PostMapping("/auto")
    public ResponseEntity<CustomerResponseDTO> createWithPostal(@Valid @RequestBody CreateCustomerFromPostalDTO dto) {
        return ResponseEntity.status(201).body(service.createCustomerFromPostal(dto));
    }

}
