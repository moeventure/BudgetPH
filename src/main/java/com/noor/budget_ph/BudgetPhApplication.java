package com.noor.budget_ph;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.noor.budget_ph.repository")
@EntityScan("com.noor.budget_ph.model")
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
public class BudgetPhApplication {

	public static void main(String[] args) {
		SpringApplication.run(BudgetPhApplication.class, args);
	}

}
