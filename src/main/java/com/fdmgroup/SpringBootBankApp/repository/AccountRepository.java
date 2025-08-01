package com.fdmgroup.SpringBootBankApp.repository;

import com.fdmgroup.SpringBootBankApp.entity.Account;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccountRepository extends JpaRepository<Account, Long> {
    // You can add custom queries here if needed later
	
    @Query("SELECT a FROM Account a WHERE a.customer.address.city = :city")
    List<Account> findAccountsByCustomerCity(@Param("city") String city);

}
