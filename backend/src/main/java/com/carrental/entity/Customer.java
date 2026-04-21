package com.carrental.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTITY LAYER
 * Represents the 'customers' table in MySQL.
 * Hibernate reads this class and auto-creates the table (ddl-auto=update).
 */
@Entity
@Table(name = "customers")
@Data                  // Lombok: generates getters, setters, toString, equals, hashCode
@NoArgsConstructor     // Lombok: generates no-arg constructor (required by JPA)
@AllArgsConstructor    // Lombok: generates all-arg constructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment primary key
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false, unique = true)
    private String email;
}
