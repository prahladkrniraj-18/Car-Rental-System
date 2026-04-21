# Capstone Project Documentation

## 1. Student Details

- Name: Prahlad Kumar Niraj
- Roll Number: 23053620
- Batch/Program: B.Tech Computer Science and Engineering (2023-2027)
- Submission Date: April 21, 2026

## 2. Project Title

Car Rental Billing System

## 3. Problem Statement

Car rental businesses often manage customer records, car availability, bookings, and billing manually or across disconnected tools. This creates frequent issues such as incorrect billing, double booking, delayed updates in car availability, and poor traceability of rental history.

The objective of this project is to build a complete full-stack web application that centralizes all key rental operations in one system. The application should allow users to:

- Add and manage customers
- Add and manage cars
- Create rental bookings
- Automatically calculate billing based on rental duration and car price per day
- Track rental history and car return status

This project demonstrates practical application of layered architecture, REST API design, frontend-backend integration, and relational database modeling.

## 4. Proposed Solution

The Car Rental Billing System is implemented as a full-stack application with:

- Backend: Spring Boot (Java)
- Frontend: React (JavaScript)
- Database: MySQL
- ORM: Spring Data JPA (Hibernate)
- API Communication: REST APIs with JSON

The backend follows a strict layered architecture:

- Controller Layer: Handles HTTP requests and responses
- Service Layer: Implements business logic
- Repository Layer: Handles database operations via JPA
- Entity Layer: Maps Java classes to database tables
- DTO Layer: Accepts structured booking input without exposing internal entity models directly

The frontend uses React functional components with hooks for state and lifecycle management. Axios is used for API calls.

## 5. Core Features Implemented

### 5.1 Customer Management

- Add new customer (name, phone, email)
- View all customers in a table
- Delete customer
- Backend validation for required fields and duplicate email

### 5.2 Car Management

- Add new car (brand, model, price per day)
- View all cars
- Track availability status
- Toggle availability status

### 5.3 Rental Booking

- Select customer and available car
- Enter number of rental days
- Save rental booking
- Car becomes unavailable immediately after successful booking

### 5.4 Billing System (Business Logic)

- Billing formula implemented in Service layer:

Total Amount = Price Per Day x Number Of Days

- Total amount is stored in database and returned in API response
- Billing details are displayed in frontend booking and billing views

### 5.5 Return Workflow

- Return a rented car from billing page
- Car availability is updated to available again

## 6. System Workflow (End-to-End)

1. User performs action in React UI (for example, create booking)
2. Frontend sends request to backend REST API
3. Controller receives request
4. Service validates data and applies business logic
5. Repository saves/reads data using JPA
6. MySQL stores/returns data
7. JSON response returned to React
8. UI updates with latest status, bill, or list

## 7. Database Design

### 7.1 Tables

- Customer: id, name, phone, email
- Car: id, brand, model, pricePerDay, available
- Rental: id, customer_id, car_id, numberOfDays, totalAmount, rentalDate

### 7.2 Relationships

- Rental to Customer: Many-to-One
- Rental to Car: Many-to-One

This enforces referential integrity and maintains accurate rental linkage.

## 8. API Summary

### Customer APIs

- POST /api/customers
- GET /api/customers
- GET /api/customers/{id}
- DELETE /api/customers/{id}

### Car APIs

- POST /api/cars
- GET /api/cars
- GET /api/cars/available
- GET /api/cars/{id}
- PUT /api/cars/{id}/availability?available=true|false
- DELETE /api/cars/{id}

### Rental APIs

- POST /api/rentals
- GET /api/rentals
- GET /api/rentals/{id}
- GET /api/rentals/customer/{customerId}
- PUT /api/rentals/{id}/return

## 9. Validation and Error Handling

### Backend Validation

- Customer: required fields, unique email
- Car: required fields, price per day greater than zero
- Rental: required IDs and number of days greater than or equal to one

### Error Handling Improvements

- User-friendly API error messages for invalid operations
- Constraint-safe delete behavior for customers with active or existing rentals

### Frontend Validation

- Empty field checks
- Positive number checks for price and rental days
- Graceful alerts for API failures

## 10. Project Structure

- backend/
  - controller/
  - service/
  - repository/
  - entity/
  - dto/
  - resources/application.properties
- frontend/
  - components/
  - pages/
  - services/api.js

The structure clearly reflects separation of concerns and full-stack integration.

## 11. Screenshots Section (Insert in Final PDF)

Add clear screenshots with captions in this order:

1. Home/Customer page with customer list
2. Car management page with availability status
3. Booking page with live estimate and bill generation
4. Billing page showing records and total revenue
5. Postman request/response for booking API
6. Database tables (customers, cars, rentals) in MySQL

Suggested caption format:

Figure 1: Customer Management - Add and View Customers
Figure 2: Car Management - Add Car and Availability Tracking
Figure 3: Booking Module - Bill Generation
Figure 4: Billing Records - Revenue and Return Flow
Figure 5: Rental API Test in Postman
Figure 6: Database Schema and Stored Records

## 12. Tech Stack

- Java 17+/Spring Boot
- Spring Data JPA/Hibernate
- MySQL 8
- React 18
- Axios
- Maven
- Node.js and npm
- Postman

## 13. Unique Points of the Project

- Strict layered architecture implementation
- Service-layer billing logic (proper separation from controller)
- Real-time car availability control through booking and return flow
- End-to-end integration from UI to database
- Clean and beginner-friendly code for academic demonstration

## 14. Future Improvements

- Add authentication and role-based access
- Add update endpoints for customer and car entities
- Add soft delete and audit logs
- Add invoice PDF download
- Add dashboard analytics (monthly rentals and revenue trends)
- Deploy application to cloud environment

## 15. Testing and Verification

### Functional Testing

- Add customer and verify listing
- Add car and verify availability
- Create rental and verify total amount formula
- Return car and verify availability reset

### API Testing

- Verified with REST requests for all major flows
- Booking response confirms bill calculation correctness

## 16. Originality Declaration

I confirm that this project is my individual work. I understand that plagiarism from friends, seniors, or internet sources will result in zero marks.

## 17. Submission Checklist

Before final submission, verify all items:

- Project ZIP file uploaded (complete working project)
- Public GitHub repository link added
- Project documentation PDF attached (4-5 pages, max 10 MB)
- Name, Roll Number, Batch/Program clearly mentioned
- Screenshots added with readable captions
- Final version only (no resubmission expected)

## 18. Conclusion

The Car Rental Billing System successfully meets the capstone objective by implementing a complete full-stack workflow with clean architecture and functional business logic. It demonstrates practical understanding of frontend-backend integration, database modeling, REST API development, and service-level billing computation. The system is operational, testable, and suitable for academic evaluation.
