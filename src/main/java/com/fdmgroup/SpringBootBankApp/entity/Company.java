package com.fdmgroup.SpringBootBankApp.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("COMPANY")
public class Company extends Customer {
    public Company() {}

    public Company(String name, Address address) {
        super(name, address);
    }
}
