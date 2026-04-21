package com.carrental.service;

import com.carrental.entity.Car;
import com.carrental.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * SERVICE LAYER — Car Business Logic
 */
@Service
public class CarService {

    private final CarRepository carRepository;

    @Autowired
    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    /**
     * Add a new car to the fleet.
     * Business Rule: New cars default to available = true.
     */
    public Car addCar(Car car) {
        if (car == null) {
            throw new RuntimeException("Car data is required.");
        }
        if (isBlank(car.getBrand()) || isBlank(car.getModel())) {
            throw new RuntimeException("Brand and model are required.");
        }
        if (car.getPricePerDay() == null || car.getPricePerDay() <= 0) {
            throw new RuntimeException("Price per day must be greater than 0.");
        }

        car.setBrand(car.getBrand().trim());
        car.setModel(car.getModel().trim());
        car.setAvailable(true); // Always available when first added
        return carRepository.save(car);
    }

    /**
     * Get all cars in the system.
     */
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    /**
     * Get only available cars (for booking form dropdown).
     */
    public List<Car> getAvailableCars() {
        return carRepository.findByAvailable(true);
    }

    /**
     * Get a car by ID.
     */
    public Car getCarById(Long id) {
        Objects.requireNonNull(id, "Car ID is required.");
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + id));
    }

    /**
     * Update availability status of a car.
     * Used internally when a rental is created/completed.
     */
    public Car updateAvailability(Long carId, Boolean available) {
        Objects.requireNonNull(carId, "Car ID is required.");
        Objects.requireNonNull(available, "Availability value is required.");
        Car car = getCarById(carId);
        car.setAvailable(available);
        return carRepository.save(car);
    }

    /**
     * Delete a car by ID.
     */
    public void deleteCar(Long id) {
        Objects.requireNonNull(id, "Car ID is required.");
        if (!carRepository.existsById(id)) {
            throw new RuntimeException("Car not found with ID: " + id);
        }
        carRepository.deleteById(id);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
