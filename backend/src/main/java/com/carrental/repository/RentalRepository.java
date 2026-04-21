package com.carrental.repository;

import com.carrental.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * REPOSITORY LAYER
 * Handles all database operations for Rental entity.
 */
@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

    // Find all rentals made by a specific customer
    // Spring generates: SELECT * FROM rentals WHERE customer_id = ?
    List<Rental> findByCustomerId(Long customerId);

    // Find all rentals for a specific car
    List<Rental> findByCarId(Long carId);

    // Check if at least one rental exists for a customer
    boolean existsByCustomerId(Long customerId);
}
