package com.fdmgroup.SpringBootBankApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fdmgroup.SpringBootBankApp.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
