package com.carrental.dto;

import lombok.Data;

/**
 * DTO LAYER (Data Transfer Object)
 *
 * WHY USE DTOs?
 * - The frontend sends: { customerId: 1, carId: 2, numberOfDays: 3 }
 * - We don't expose internal entities directly to the API
 * - DTOs decouple API contract from database schema
 *
 * This DTO is used as the request body for POST /api/rentals
 */
@Data
public class RentalRequestDTO {
    private Long customerId;    // ID of the customer booking the car
    private Long carId;         // ID of the car being rented
    private Integer numberOfDays; // Duration of the rental
}
