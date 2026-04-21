package com.carrental.repository;

import com.carrental.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * REPOSITORY LAYER
 * Handles all database operations for Car entity.
 * Spring Data JPA auto-generates SQL — no manual queries needed.
 */
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    // Custom derived query: finds all cars where available = true/false
    // Spring generates: SELECT * FROM cars WHERE available = ?
    List<Car> findByAvailable(Boolean available);
}
