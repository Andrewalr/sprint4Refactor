package com.fdmgroup.SpringBootBankApp.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PERSON")
public class Person extends Customer {
    public Person() {}

    public Person(String name, Address address) {
        super(name, address);
    }
}
