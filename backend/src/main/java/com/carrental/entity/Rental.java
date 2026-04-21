package com.carrental.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * ENTITY LAYER
 * Represents the 'rentals' table.
 *
 * RELATIONSHIPS:
 *   - Many rentals can belong to ONE customer  → @ManyToOne Customer
 *   - Many rentals can involve ONE car          → @ManyToOne Car
 *
 * This creates foreign keys: customer_id and car_id in the rentals table.
 */
@Entity
@Table(name = "rentals")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Many-to-One: Multiple rentals can reference the same Customer.
     * @JoinColumn creates a foreign key column 'customer_id' in the rentals table.
     */
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    /**
     * Many-to-One: Multiple rentals can reference the same Car.
     * @JoinColumn creates a foreign key column 'car_id' in the rentals table.
     */
    @ManyToOne
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @Column(nullable = false)
    private Integer numberOfDays;   // How many days the car is rented

    @Column(nullable = false)
    private Double totalAmount;     // CALCULATED: pricePerDay × numberOfDays

    @Column(nullable = false)
    private LocalDate rentalDate;   // Date booking was made
}
