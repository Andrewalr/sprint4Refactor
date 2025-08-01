package com.fdmgroup.SpringBootBankApp;

import com.fdmgroup.SpringBootBankApp.entity.*;
import com.fdmgroup.SpringBootBankApp.repository.CustomerRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    private Address createAddress() {
        return new Address("55 King St", "M5H 1A1", "Toronto", "ON");
    }

    @Test
    @DisplayName("Should save and retrieve a Person correctly")
    void testSaveAndRetrievePerson() {
        Address address = createAddress();
        Person person = new Person("Alice", address);

        Customer saved = customerRepository.save(person);
        assertThat(saved.getCustomerId()).isNotNull();

        Optional<Customer> retrieved = customerRepository.findById(saved.getCustomerId());
        assertThat(retrieved).isPresent();
        assertThat(retrieved.get().getName()).isEqualTo("Alice");
        assertThat(retrieved.get().getAddress().getCity()).isEqualTo("Toronto");
        assertThat(retrieved.get()).isInstanceOf(Person.class);
    }

    @Test
    @DisplayName("Should save and retrieve a Company correctly")
    void testSaveAndRetrieveCompany() {
        Company company = new Company("FDM Group", createAddress());

        Customer saved = customerRepository.save(company);

        Optional<Customer> retrieved = customerRepository.findById(saved.getCustomerId());
        assertThat(retrieved).isPresent();
        assertThat(retrieved.get()).isInstanceOf(Company.class);
        assertThat(retrieved.get().getName()).isEqualTo("FDM Group");
    }

    @Test
    @DisplayName("Should delete customer successfully")
    void testDeleteCustomer() {
        Person person = new Person("TempUser", createAddress());

        Customer saved = customerRepository.save(person);
        Long id = saved.getCustomerId();

        customerRepository.delete(saved);

        assertThat(customerRepository.findById(id)).isEmpty();
    }
}
