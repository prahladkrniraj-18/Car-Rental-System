package com.carrental.controller;

import com.carrental.dto.RentalRequestDTO;
import com.carrental.entity.Rental;
import com.carrental.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLLER LAYER — Rental & Billing REST API
 *
 * This controller handles the core business flow:
 * Frontend sends booking request → Controller receives → Service calculates bill → DB stores
 *
 * ENDPOINTS:
 *   POST /api/rentals                          → Create rental + calculate bill
 *   GET  /api/rentals                          → Get all rentals (billing records)
 *   GET  /api/rentals/{id}                     → Get specific rental/bill
 *   GET  /api/rentals/customer/{customerId}    → Rental history for a customer
 *   PUT  /api/rentals/{id}/return              → Return car (mark available again)
 */
@RestController
@RequestMapping("/api/rentals")
@CrossOrigin(origins = "http://localhost:3000")
public class RentalController {

    private final RentalService rentalService;

    @Autowired
    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    /**
     * POST /api/rentals
     *
     * REQUEST BODY (RentalRequestDTO):
     * {
     *   "customerId": 1,
     *   "carId": 2,
     *   "numberOfDays": 5
     * }
     *
     * RESPONSE (Rental entity with calculated bill):
     * {
     *   "id": 1,
     *   "customer": { ... },
     *   "car": { ... },
     *   "numberOfDays": 5,
     *   "totalAmount": 12500.0,   ← AUTOMATICALLY CALCULATED (2500 × 5)
     *   "rentalDate": "2024-01-15"
     * }
     */
    @PostMapping
    public ResponseEntity<?> createRental(@RequestBody RentalRequestDTO rentalRequest) {
        try {
            Rental rental = rentalService.createRental(rentalRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(rental);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/rentals
     * Returns all rental records with billing details.
     */
    @GetMapping
    public ResponseEntity<List<Rental>> getAllRentals() {
        return ResponseEntity.ok(rentalService.getAllRentals());
    }

    /**
     * GET /api/rentals/{id}
     * Returns a single rental/bill by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getRentalById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(rentalService.getRentalById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * GET /api/rentals/customer/{customerId}
     * Rental history for a specific customer.
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Rental>> getRentalsByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(rentalService.getRentalsByCustomer(customerId));
    }

    /**
     * PUT /api/rentals/{id}/return
     * Marks the rental as returned — car becomes available again.
     */
    @PutMapping("/{id}/return")
    public ResponseEntity<?> returnCar(@PathVariable Long id) {
        try {
            Rental rental = rentalService.returnCar(id);
            return ResponseEntity.ok(rental);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
