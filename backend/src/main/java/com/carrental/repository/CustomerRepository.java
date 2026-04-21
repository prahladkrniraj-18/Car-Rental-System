package com.carrental.repository;

import com.carrental.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * REPOSITORY LAYER
 *
 * Extends JpaRepository<Customer, Long>:
 *   - Customer = the entity type
 *   - Long     = the primary key type
 *
 * Spring Data JPA automatically provides these methods (no SQL needed):
 *   - save(customer)          → INSERT / UPDATE
 *   - findById(id)            → SELECT WHERE id = ?
 *   - findAll()               → SELECT * FROM customers
 *   - deleteById(id)          → DELETE WHERE id = ?
 *   - existsById(id)          → check if record exists
 *
 * @Repository marks this as a Spring-managed DAO bean.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Custom query method (Spring auto-generates the SQL from method name)
    boolean existsByEmail(String email);
}
