package com.fdmgroup.SpringBootBankApp;

import com.fdmgroup.SpringBootBankApp.dto.*;
import com.fdmgroup.SpringBootBankApp.entity.Address;
import com.fdmgroup.SpringBootBankApp.entity.Company;
import com.fdmgroup.SpringBootBankApp.entity.Customer;
import com.fdmgroup.SpringBootBankApp.entity.Person;
import com.fdmgroup.SpringBootBankApp.exception.ResourceNotFoundException;
import com.fdmgroup.SpringBootBankApp.repository.CustomerRepository;
import com.fdmgroup.SpringBootBankApp.service.CustomerServiceImpl;
import com.fdmgroup.SpringBootBankApp.service.GeocoderService;

import jakarta.transaction.Transactional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.Field;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@Transactional  // Rolls back automatically after each test
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository repository;

    @Mock
    private GeocoderService geocoderService;

    @InjectMocks
    private CustomerServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private AddressDTO mockAddressDTO() {
        return new AddressDTO("123 King St", "M5H 2N2", "Toronto", "ON");
    }

    private Address mockAddress() {
        return new Address("123 King St", "M5H 2N2", "Toronto", "ON");
    }

    @Test
    void testCreatePersonCustomer() {
        CustomerRequestDTO dto = new CustomerRequestDTO("John", "PERSON", mockAddressDTO());
        Person person = new Person("John", mockAddress());

        when(repository.save(any(Person.class))).thenReturn(person);

        CustomerResponseDTO response = service.createCustomer(dto);

        assertEquals("John", response.getName());
        assertEquals("Toronto", response.getAddress().getCity());
    }

    @Test
    void testCreateCompanyCustomer() {
        CustomerRequestDTO dto = new CustomerRequestDTO("Acme Ltd", "COMPANY", mockAddressDTO());
        Company company = new Company("Acme Ltd", mockAddress());

        when(repository.save(any(Company.class))).thenReturn(company);

        CustomerResponseDTO response = service.createCustomer(dto);

        assertEquals("Acme Ltd", response.getName());
        assertEquals("Toronto", response.getAddress().getCity());
    }

    @Test
    void testCreateCustomerFromPostal_Person() {
        CreateCustomerFromPostalDTO dto = new CreateCustomerFromPostalDTO("John", "12 Yonge St", "M5H 2N2", "PERSON");
        when(geocoderService.getCityAndProvince("M5H 2N2")).thenReturn(new String[]{"Toronto", "ON"});
        Person person = new Person("John", new Address("12 Yonge St", "M5H 2N2", "Toronto", "ON"));

        when(repository.save(any(Person.class))).thenReturn(person);

        CustomerResponseDTO response = service.createCustomerFromPostal(dto);

        assertEquals("John", response.getName());
        assertEquals("Toronto", response.getAddress().getCity());
    }

    @Test
    void testGetCustomerSuccess() throws Exception {
        Person person = new Person("Jane", mockAddress());

        // Set ID using reflection
        Field idField = Customer.class.getDeclaredField("customerId");
        idField.setAccessible(true);
        idField.set(person, 1L);

        when(repository.findById(1L)).thenReturn(Optional.of(person));

        CustomerResponseDTO response = service.getCustomer(1L);

        assertEquals("Jane", response.getName());
        assertEquals("Toronto", response.getAddress().getCity());
        assertEquals(1L, response.getCustomerId());
    }

    @Test
    void testGetCustomerNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.getCustomer(1L));
    }

    @Test
    void testUpdateCustomer() throws Exception {
        // Arrange
        Person person = new Person("Jane", mockAddress());

        // Use reflection to set ID (since customerId has no setter)
        Field idField = Customer.class.getDeclaredField("customerId");
        idField.setAccessible(true);
        idField.set(person, 1L);

        AddressDTO newAddress = new AddressDTO("456 Queen St", "M6N 3P4", "Ottawa", "ON");
        CustomerRequestDTO dto = new CustomerRequestDTO("Jane Updated", "PERSON", newAddress);

        when(repository.findById(1L)).thenReturn(Optional.of(person));
        when(repository.save(any(Person.class))).thenReturn(person);

        // Act
        CustomerResponseDTO response = service.updateCustomer(1L, dto);

        // Assert
        assertEquals("Jane Updated", response.getName());
        assertEquals("Ottawa", response.getAddress().getCity());
    }


    @Test
    void testDeleteCustomer() {
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);

        assertDoesNotThrow(() -> service.deleteCustomer(1L));
    }

    @Test
    void testDeleteCustomerNotFound() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteCustomer(99L));
    }

    @Test
    void testGetAllCustomers() {
        List<Customer> customers = List.of(
                new Person("Alice", mockAddress()),
                new Company("Globex", mockAddress())
        );

        when(repository.findAll()).thenReturn(customers);

        List<CustomerResponseDTO> all = service.getAllCustomers();

        assertEquals(2, all.size());
        assertEquals("Alice", all.get(0).getName());
        assertEquals("Globex", all.get(1).getName());
    }
}
