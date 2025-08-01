package com.fdmgroup.SpringBootBankApp.dto;

public class CustomerResponseDTO {

    private Long customerId;
    private String name;
    private AddressDTO address;

    public CustomerResponseDTO() {}

    public CustomerResponseDTO(Long customerId, String name, AddressDTO address) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AddressDTO getAddress() {
        return address;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }
}
