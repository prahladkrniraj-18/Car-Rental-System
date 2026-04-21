package com.carrental;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Car Rental Billing System.
 *
 * @SpringBootApplication enables:
 *   - @Configuration (Spring config)
 *   - @EnableAutoConfiguration (auto-configures Spring beans)
 *   - @ComponentScan (scans all components in this package)
 */
@SpringBootApplication
public class CarRentalApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarRentalApplication.class, args);
    }
}
