package com.carrental.controller;

import com.carrental.entity.Customer;
import com.carrental.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLLER LAYER — Customer REST API
 *
 * @RestController = @Controller + @ResponseBody
 *   - Handles HTTP requests
 *   - Automatically converts Java objects to JSON response
 *
 * @RequestMapping("/api/customers") sets the base URL for all endpoints here.
 * @CrossOrigin("http://localhost:3000") allows React frontend (port 3000) to call this API.
 *
 * ENDPOINTS:
 *   POST   /api/customers         → Add new customer
 *   GET    /api/customers         → Get all customers
 *   GET    /api/customers/{id}    → Get customer by ID
 *   DELETE /api/customers/{id}    → Delete customer
 */
@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:3000")
public class CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    /**
     * POST /api/customers
     * Request Body: { "name": "John", "phone": "9876543210", "email": "john@email.com" }
     * Response: Created customer with ID (HTTP 201 Created)
     */
    @PostMapping
    public ResponseEntity<?> addCustomer(@RequestBody Customer customer) {
        try {
            Customer saved = customerService.addCustomer(customer);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/customers
     * Response: Array of all customers (HTTP 200 OK)
     */
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    /**
     * GET /api/customers/{id}
     * Response: Single customer object or 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(customerService.getCustomerById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * DELETE /api/customers/{id}
     * Response: Success message or 404
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        try {
            customerService.deleteCustomer(id);
            return ResponseEntity.ok("Customer deleted successfully.");
        } catch (RuntimeException e) {
            String message = e.getMessage() == null ? "Unable to delete customer." : e.getMessage();
            if (message.toLowerCase().contains("not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
    }
}
