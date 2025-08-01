package com.fdmgroup.SpringBootBankApp.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CustomerRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String customerType; // "PERSON" or "COMPANY"

    @NotNull
    @Valid
    private AddressDTO address;

    public CustomerRequestDTO() {}

    public CustomerRequestDTO(String name, String customerType, AddressDTO address) {
        this.name = name;
        this.customerType = customerType;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getCustomerType() {
        return customerType;
    }

    public AddressDTO getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }
}
