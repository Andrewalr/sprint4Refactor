package com.fdmgroup.SpringBootBankApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.fdmgroup.SpringBootBankApp")
@EntityScan(basePackages = "com.fdmgroup.SpringBootBankApp.entity")
@EnableJpaRepositories(basePackages = "com.fdmgroup.SpringBootBankApp.repository")
public class SpringBootBankAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBankAppApplication.class, args);
	}
}