package com.carrental.service;

import com.carrental.dto.RentalRequestDTO;
import com.carrental.entity.Car;
import com.carrental.entity.Customer;
import com.carrental.entity.Rental;
import com.carrental.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * SERVICE LAYER — Rental & Billing Business Logic
 *
 * THIS IS THE CORE OF THE APPLICATION.
 * Key business rules:
 * 1. Car must be available before booking
 * 2. Total cost = pricePerDay × numberOfDays  ← BILLING CALCULATION
 * 3. After booking, car availability is set to false
 */
@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerService customerService;
    private final CarService carService;

    @Autowired
    public RentalService(RentalRepository rentalRepository,
                         CustomerService customerService,
                         CarService carService) {
        this.rentalRepository = rentalRepository;
        this.customerService = customerService;
        this.carService = carService;
    }

    /**
     * CREATE A RENTAL BOOKING WITH BILLING CALCULATION
     *
     * Step-by-step flow:
     * 1. Validate customer exists
     * 2. Validate car exists and is available
     * 3. Calculate total amount: pricePerDay × numberOfDays
     * 4. Save rental record to database
     * 5. Mark car as unavailable
     *
     * @param dto - contains customerId, carId, numberOfDays from the frontend
     * @return the saved Rental object with totalAmount populated
     */
    public Rental createRental(RentalRequestDTO dto) {
        if (dto == null) {
            throw new RuntimeException("Rental request is required.");
        }
        if (dto.getCustomerId() == null || dto.getCarId() == null) {
            throw new RuntimeException("Customer ID and Car ID are required.");
        }
        if (dto.getNumberOfDays() == null || dto.getNumberOfDays() < 1) {
            throw new RuntimeException("Number of rental days must be at least 1.");
        }

        // Step 1: Fetch customer (throws exception if not found)
        Customer customer = customerService.getCustomerById(dto.getCustomerId());

        // Step 2: Fetch car and check availability
        Car car = carService.getCarById(dto.getCarId());
        if (!car.getAvailable()) {
            throw new RuntimeException("Car is not available for rental: " + car.getModel());
        }

        // Step 3: BILLING CALCULATION (Core Business Logic)
        // Total Amount = Price Per Day × Number of Days
        double totalAmount = car.getPricePerDay() * dto.getNumberOfDays();

        // Step 4: Build and save the Rental entity
        Rental rental = new Rental();
        rental.setCustomer(customer);
        rental.setCar(car);
        rental.setNumberOfDays(dto.getNumberOfDays());
        rental.setTotalAmount(totalAmount);        // Calculated bill stored in DB
        rental.setRentalDate(LocalDate.now());     // Today's date

        Rental savedRental = rentalRepository.save(rental);

        // Step 5: Mark car as unavailable (it's now rented out)
        carService.updateAvailability(car.getId(), false);

        return savedRental;
    }

    /**
     * Get all rental records with billing details.
     */
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    /**
     * Get a specific rental by ID.
     */
    public Rental getRentalById(Long id) {
        Objects.requireNonNull(id, "Rental ID is required.");
        return rentalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found with ID: " + id));
    }

    /**
     * Get all rentals for a specific customer (rental history).
     */
    public List<Rental> getRentalsByCustomer(Long customerId) {
        return rentalRepository.findByCustomerId(customerId);
    }

    /**
     * Return a car — marks it available again.
     */
    public Rental returnCar(Long rentalId) {
        Rental rental = getRentalById(rentalId);
        carService.updateAvailability(rental.getCar().getId(), true);
        return rental;
    }
}
