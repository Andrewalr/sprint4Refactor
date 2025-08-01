package com.fdmgroup.SpringBootBankApp;

import com.fdmgroup.SpringBootBankApp.entity.*;
import com.fdmgroup.SpringBootBankApp.repository.AccountRepository;
import com.fdmgroup.SpringBootBankApp.repository.CustomerRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AccountRepositoryTest {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CustomerRepository customerRepository;

    private Address createAddress() {
        return new Address("123 Main St", "M1A 1A1", "Toronto", "ON");
    }

    private Person createAndSavePerson() {
        Person person = new Person("Test User", createAddress());
        return customerRepository.save(person);
    }

    @Test
    @DisplayName("Should save and retrieve a SavingsAccount")
    void testSaveAndRetrieveSavingsAccount() {
        Person customer = createAndSavePerson();

        SavingsAccount savings = new SavingsAccount(2500.0, 3.5);
        savings.setCustomer(customer);

        Account saved = accountRepository.save(savings);

        Optional<Account> retrieved = accountRepository.findById(saved.getAccountId());
        assertThat(retrieved).isPresent();
        assertThat(retrieved.get()).isInstanceOf(SavingsAccount.class);
        assertThat(((SavingsAccount) retrieved.get()).getInterestRate()).isEqualTo(3.5);
    }

    @Test
    @DisplayName("Should save and retrieve a CheckingAccount")
    void testSaveAndRetrieveCheckingAccount() {
        Person customer = createAndSavePerson();

        CheckingAccount checking = new CheckingAccount(1000.0, 42);
        checking.setCustomer(customer);

        Account saved = accountRepository.save(checking);

        Optional<Account> retrieved = accountRepository.findById(saved.getAccountId());
        assertThat(retrieved).isPresent();
        assertThat(retrieved.get()).isInstanceOf(CheckingAccount.class);
        assertThat(((CheckingAccount) retrieved.get()).getNextCheckNumber()).isEqualTo(42);
    }

    @Test
    @DisplayName("Should fetch all accounts belonging to a customer in Toronto")
    void testFindAccountsByCustomerCity() {
        Person torontoPerson = new Person("Toronto Customer", new Address("123 St", "M1B 2B2", "Toronto", "ON"));
        Person caledonPerson = new Person("Other Customer", new Address("321 Ave", "R4G 5H6", "Caledon", "ON"));

        torontoPerson = customerRepository.save(torontoPerson);
        caledonPerson = customerRepository.save(caledonPerson);

        accountRepository.save(new SavingsAccount(3000.0, 2.5, torontoPerson));
        accountRepository.save(new CheckingAccount(500.0, 12, torontoPerson));
        accountRepository.save(new SavingsAccount(100.0, 1.5, caledonPerson));

        // Custom query should exist in your AccountRepository:
        // @Query("SELECT a FROM Account a WHERE a.customer.address.city = :city")
        // List<Account> findByCustomerCity(String city);

        List<Account> torontoAccounts = accountRepository.findByCustomerAddressCity("Toronto");

        assertThat(torontoAccounts).hasSize(2);
        assertThat(torontoAccounts).allMatch(a -> a.getCustomer().getAddress().getCity().equals("Toronto"));
    }
}
