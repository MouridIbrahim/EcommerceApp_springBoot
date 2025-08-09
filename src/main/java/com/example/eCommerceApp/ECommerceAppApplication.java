package com.example.eCommerceApp;

import com.example.eCommerceApp.models.Product;
import com.example.eCommerceApp.repository.Repository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ECommerceAppApplication {

	public static void main(String[] args) {

		SpringApplication.run(ECommerceAppApplication.class, args);
		System.out.println("Build by succces");

	}

	@Bean
	CommandLineRunner loadTestData(Repository productRepository) {
		return args -> {
			// Check if database is empty
			if (productRepository.count() == 0) {
				// Create and save sample products
				productRepository.save(new Product("Laptop", 999.99, 50));
				productRepository.save(new Product("Smartphone", 699.50, 100));
				productRepository.save(new Product("Headphones", 149.99, 200));
				productRepository.save(new Product("Tablet", 349.99, 75));

				System.out.println("✅ Test products added successfully!");
			} else {
				System.out.println("ℹ️ Database already contains data - no test products added");
			}
		};
	}

}
