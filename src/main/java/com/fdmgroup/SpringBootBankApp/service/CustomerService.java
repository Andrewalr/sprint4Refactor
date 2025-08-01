package com.fdmgroup.SpringBootBankApp.service;

import com.fdmgroup.SpringBootBankApp.dto.CreateCustomerFromPostalDTO;
import com.fdmgroup.SpringBootBankApp.dto.CustomerRequestDTO;
import com.fdmgroup.SpringBootBankApp.dto.CustomerResponseDTO;

import java.util.List;

public interface CustomerService {
    CustomerResponseDTO createCustomer(CustomerRequestDTO dto);
    CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO dto);
    CustomerResponseDTO getCustomer(Long id);
    List<CustomerResponseDTO> getAllCustomers();
    void deleteCustomer(Long id);
    CustomerResponseDTO createCustomerFromPostal(CreateCustomerFromPostalDTO dto);

}