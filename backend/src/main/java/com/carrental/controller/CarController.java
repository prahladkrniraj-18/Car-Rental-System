package com.carrental.controller;

import com.carrental.entity.Car;
import com.carrental.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLLER LAYER — Car REST API
 *
 * ENDPOINTS:
 *   POST   /api/cars             → Add new car
 *   GET    /api/cars             → Get all cars
 *   GET    /api/cars/available   → Get available cars only
 *   GET    /api/cars/{id}        → Get car by ID
 *   PUT    /api/cars/{id}/availability?available=true  → Update availability
 *   DELETE /api/cars/{id}        → Delete car
 */
@RestController
@RequestMapping("/api/cars")
@CrossOrigin(origins = "http://localhost:3000")
public class CarController {

    private final CarService carService;

    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

    /**
     * POST /api/cars
     * Request Body: { "brand": "Toyota", "model": "Camry", "pricePerDay": 2500.0 }
     * Response: Created car with ID and available=true (HTTP 201)
     */
    @PostMapping
    public ResponseEntity<?> addCar(@RequestBody Car car) {
        try {
            Car saved = carService.addCar(car);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/cars
     * Response: All cars (both available and rented)
     */
    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(carService.getAllCars());
    }

    /**
     * GET /api/cars/available
     * Response: Only cars where available = true (used in booking form)
     */
    @GetMapping("/available")
    public ResponseEntity<List<Car>> getAvailableCars() {
        return ResponseEntity.ok(carService.getAvailableCars());
    }

    /**
     * GET /api/cars/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getCarById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(carService.getCarById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * PUT /api/cars/{id}/availability?available=true
     * Used to manually toggle a car's availability
     */
    @PutMapping("/{id}/availability")
    public ResponseEntity<?> updateAvailability(@PathVariable Long id,
                                                @RequestParam Boolean available) {
        try {
            Car updated = carService.updateAvailability(id, available);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * DELETE /api/cars/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCar(@PathVariable Long id) {
        try {
            carService.deleteCar(id);
            return ResponseEntity.ok("Car deleted successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
