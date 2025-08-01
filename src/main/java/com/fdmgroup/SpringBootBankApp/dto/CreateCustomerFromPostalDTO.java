package com.fdmgroup.SpringBootBankApp.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateCustomerFromPostalDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String streetNumber;

    @NotBlank
    private String postalCode;

    @NotBlank
    private String customerType; // "PERSON" or "COMPANY"

    public CreateCustomerFromPostalDTO() {}

    public CreateCustomerFromPostalDTO(String name, String streetNumber, String postalCode, String customerType) {
        this.name = name;
        this.streetNumber = streetNumber;
        this.postalCode = postalCode;
        this.customerType = customerType;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public String getStreetNumber() {
        return streetNumber;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStreetNumber(String streetNumber) {
        this.streetNumber = streetNumber;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
}
