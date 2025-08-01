package com.fdmgroup.SpringBootBankApp.service;

import com.fdmgroup.SpringBootBankApp.dto.*;
import com.fdmgroup.SpringBootBankApp.entity.Address;
import com.fdmgroup.SpringBootBankApp.entity.Company;
import com.fdmgroup.SpringBootBankApp.entity.Customer;
import com.fdmgroup.SpringBootBankApp.entity.Person;
import com.fdmgroup.SpringBootBankApp.exception.ResourceNotFoundException;
import com.fdmgroup.SpringBootBankApp.repository.CustomerRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository repository;
	private final GeocoderService geocoderService;

	public CustomerServiceImpl(CustomerRepository repository, GeocoderService geocoderService) {
		this.repository = repository;
		this.geocoderService = geocoderService;
	}

	@Override
	public CustomerResponseDTO createCustomer(CustomerRequestDTO dto) {
		Address address = new Address(
			dto.getAddress().getStreetNumber(),
			dto.getAddress().getPostalCode(),
			dto.getAddress().getCity(),
			dto.getAddress().getProvince()
		);

		Customer customer;
		switch (dto.getCustomerType().toUpperCase()) {
			case "PERSON":
				customer = new Person(dto.getName(), address);
				break;
			case "COMPANY":
				customer = new Company(dto.getName(), address);
				break;
			default:
				throw new IllegalArgumentException("Invalid customer type: " + dto.getCustomerType());
		}

		Customer saved = repository.save(customer);
		return toDto(saved);
	}


	@Override
	public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO dto) {
		Customer customer = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));

		customer.setName(dto.getName());

		Address address = customer.getAddress();
		address.setCity(dto.getAddress().getCity());
		address.setProvince(dto.getAddress().getProvince());
		address.setPostalCode(dto.getAddress().getPostalCode());

		return toDto(repository.save(customer));
	}

	@Override
	public CustomerResponseDTO getCustomer(Long id) {
		return repository.findById(id)
				.map(this::toDto)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));
	}

	@Override
	public List<CustomerResponseDTO> getAllCustomers() {
		return repository.findAll()
				.stream()
				.map(this::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public void deleteCustomer(Long id) {
		if (!repository.existsById(id)) {
			throw new ResourceNotFoundException("Customer not found with id " + id);
		}
		repository.deleteById(id);
	}

	private CustomerResponseDTO toDto(Customer c) {
		Address address = c.getAddress();
		AddressDTO addressDTO = new AddressDTO(
				address.getStreetNumber(),
				address.getPostalCode(),
				address.getCity(),
				address.getProvince()
		);
		return new CustomerResponseDTO(c.getCustomerId(), c.getName(), addressDTO);
	}

	@Override
	public CustomerResponseDTO createCustomerFromPostal(CreateCustomerFromPostalDTO dto) {
	    String[] cityProv = geocoderService.getCityAndProvince(dto.getPostalCode());

	    Address address = new Address(
	        dto.getStreetNumber(),
	        dto.getPostalCode(),
	        cityProv[0],
	        cityProv[1]
	    );

	    Customer customer;
	    switch (dto.getCustomerType().toUpperCase()) {
	        case "PERSON":
	            customer = new Person(dto.getName(), address);
	            break;
	        case "COMPANY":
	            customer = new Company(dto.getName(), address);
	            break;
	        default:
	            throw new IllegalArgumentException("Invalid customer type: " + dto.getCustomerType());
	    }

	    Customer saved = repository.save(customer);
	    return toDto(saved);
	}


}
