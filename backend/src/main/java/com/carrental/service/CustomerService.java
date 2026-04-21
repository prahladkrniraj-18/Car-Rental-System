package com.carrental.service;

import com.carrental.entity.Customer;
import com.carrental.repository.CustomerRepository;
import com.carrental.repository.RentalRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * SERVICE LAYER — Customer Business Logic
 *
 * Responsibilities:
 * - Contains all business rules for customer operations
 * - Acts as the bridge between Controller and Repository
 * - Controllers should NEVER call Repository directly
 *
 * @Service marks this as a Spring-managed service bean.
 * @Autowired injects the CustomerRepository dependency automatically (Dependency Injection).
 */
@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final RentalRepository rentalRepository;

    // Constructor-based Dependency Injection (preferred over field injection)
    @Autowired
    public CustomerService(CustomerRepository customerRepository,
                           RentalRepository rentalRepository) {
        this.customerRepository = customerRepository;
        this.rentalRepository = rentalRepository;
    }

    /**
     * Add a new customer.
     * Business Rule: Email must be unique.
     */
    public Customer addCustomer(Customer customer) {
        if (customer == null) {
            throw new RuntimeException("Customer data is required.");
        }
        if (isBlank(customer.getName()) || isBlank(customer.getPhone()) || isBlank(customer.getEmail())) {
            throw new RuntimeException("Name, phone, and email are required.");
        }

        customer.setName(customer.getName().trim());
        customer.setPhone(customer.getPhone().trim());
        customer.setEmail(customer.getEmail().trim());

        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new RuntimeException("Customer with this email already exists: " + customer.getEmail());
        }
        return customerRepository.save(customer);
    }

    /**
     * Retrieve all customers from the database.
     */
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    /**
     * Get a single customer by ID.
     * Throws exception if not found (handled gracefully in controller).
     */
    public Customer getCustomerById(Long id) {
        Objects.requireNonNull(id, "Customer ID is required.");
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));
    }

    /**
     * Delete a customer by ID.
     */
    public void deleteCustomer(Long id) {
        Objects.requireNonNull(id, "Customer ID is required.");
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with ID: " + id);
        }

        if (!rentalRepository.findByCustomerId(id).isEmpty()) {
            throw new RuntimeException("Cannot delete customer with existing rentals. Delete related rentals first.");
        }

        try {
            customerRepository.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            throw new RuntimeException("Cannot delete customer with existing rentals. Delete related rentals first.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
