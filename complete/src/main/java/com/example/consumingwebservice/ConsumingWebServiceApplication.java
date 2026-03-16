package com.example.consumingwebservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ConsumingWebServiceApplication {

	private static final Logger log = LoggerFactory.getLogger(ConsumingWebServiceApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ConsumingWebServiceApplication.class, args);
	}

	@Bean
	ApplicationRunner lookup(CountryClient countryClient) {
		return args -> {
			log.info("=== Testing getCountryById ===");
			try {
				var response = countryClient.getCountryById("1");
				if (response != null && response.getCountry() != null) {
					var country = response.getCountry();
					log.info("Country found: {} ({}) - {}",
							country.getName(),
							country.getCode(),
							country.getCoordinates()
					);
				} else {
					log.info("Country not found with id: 1");
				}
			} catch (Exception e) {
				log.error("Error getting country by ID: {}", e.getMessage());
			}

			log.info("=== Testing getCountries ===");
			try {
				// Тест получения списка стран
				var response = countryClient.getCountries(0, 5);
				if (response != null && response.getCountries() != null) {
					log.info("Found {} countries, total elements: {}, total pages: {}",
							response.getCountries().size(),
							response.getTotalElements(),
							response.getTotalPages()
					);

					response.getCountries().forEach(country ->
							log.info("  - {} ({})", country.getName(), country.getCode())
					);
				} else {
					log.info("No countries found");
				}
			} catch (Exception e) {
				log.error("Error getting countries: {}", e.getMessage());
			}
		};
	}
}