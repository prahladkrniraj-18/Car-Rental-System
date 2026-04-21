# 🚘 Car Rental Billing System
### Full-Stack Capstone Project | Spring Boot + React + MySQL

---

## 📁 Project Structure

```
car-rental-System/
├── backend/                         ← Spring Boot Project
│   ├── pom.xml                      ← Maven dependencies
│   └── src/main/
│       ├── java/com/carrental/
│       │   ├── CarRentalApplication.java     ← Main entry point
│       │   ├── entity/
│       │   │   ├── Customer.java             ← DB table mapping
│       │   │   ├── Car.java
│       │   │   └── Rental.java               ← Has FK to Customer + Car
│       │   ├── repository/
│       │   │   ├── CustomerRepository.java   ← JPA DB operations
│       │   │   ├── CarRepository.java
│       │   │   └── RentalRepository.java
│       │   ├── service/
│       │   │   ├── CustomerService.java      ← Business logic
│       │   │   ├── CarService.java
│       │   │   └── RentalService.java        ← BILLING CALCULATION HERE
│       │   ├── controller/
│       │   │   ├── CustomerController.java   ← REST endpoints
│       │   │   ├── CarController.java
│       │   │   └── RentalController.java
│       │   └── dto/
│       │       └── RentalRequestDTO.java     ← Request body for booking
│       └── resources/
│           └── application.properties        ← DB config
│
└── frontend/                        ← React Project
    ├── package.json
    └── src/
        ├── App.jsx                   ← Root component + navigation
        ├── App.css                   ← All styles
        ├── index.js                  ← React DOM entry
        ├── components/
        │   └── Navbar.jsx            ← Navigation bar
        ├── pages/
        │   ├── CustomerPage.jsx      ← Add/View customers
        │   ├── CarPage.jsx           ← Add/View cars + availability
        │   ├── BookingPage.jsx       ← Create booking + see bill
        │   └── BillingPage.jsx       ← All rental records + revenue
        └── services/
            └── api.js                ← All Axios API calls
```

---

## 🏗️ Layered Architecture (Backend)

```
HTTP Request from React
        ↓
  [CONTROLLER LAYER]        ← Receives request, sends response (JSON)
  CustomerController
  CarController
  RentalController
        ↓
  [SERVICE LAYER]           ← Business logic lives here
  CustomerService           ← e.g., validate email uniqueness
  CarService                ← e.g., set available=true on add
  RentalService             ← BILLING: total = pricePerDay × days
        ↓
  [REPOSITORY LAYER]        ← JPA/Hibernate handles SQL
  CustomerRepository        ← extends JpaRepository → free CRUD
  CarRepository
  RentalRepository
        ↓
  [ENTITY LAYER]            ← Java classes = Database tables
  Customer / Car / Rental   ← @Entity, @Table, @Column, @ManyToOne
        ↓
     MySQL Database
```

---

## ⚙️ Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+
- Node.js 18+
- npm

---

### STEP 1 — Set Up MySQL Database

Open MySQL Workbench or terminal and run:

```sql
CREATE DATABASE car_rental_db;
```

That's it. Spring Boot will auto-create the tables on first run.

---

### STEP 2 — Configure Backend

Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/car_rental_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD    ← CHANGE THIS
```

---

### STEP 3 — Run the Backend

```bash
cd backend
mvn spring-boot:run
```

If Maven is not installed, install Apache Maven and ensure `mvn -v` works in terminal.

Expected output:
```
Tomcat started on port(s): 8080
Started CarRentalApplication in 3.2 seconds
```

Tables auto-created in MySQL: `customers`, `cars`, `rentals`

---

### STEP 4 — Run the Frontend

```bash
cd frontend
npm.cmd install        ← installs react, axios, etc. (Windows PowerShell-safe)
npm.cmd start          ← starts on http://localhost:3000
```

If PowerShell blocks npm scripts, use `npm.cmd` (as above) or run:

```powershell
Set-ExecutionPolicy -Scope CurrentUser RemoteSigned
```

Open browser → http://localhost:3000

---

## 🔌 REST API Reference

### Customer APIs

| Method | Endpoint                 | Description          | Request Body |
|--------|--------------------------|----------------------|--------------|
| POST   | /api/customers           | Add new customer     | `{"name":"John","phone":"9876543210","email":"john@email.com"}` |
| GET    | /api/customers           | Get all customers    | — |
| GET    | /api/customers/{id}      | Get by ID            | — |
| DELETE | /api/customers/{id}      | Delete customer      | — |

### Car APIs

| Method | Endpoint                            | Description              | Request Body |
|--------|-------------------------------------|--------------------------|--------------|
| POST   | /api/cars                           | Add car                  | `{"brand":"Toyota","model":"Camry","pricePerDay":2500}` |
| GET    | /api/cars                           | Get all cars             | — |
| GET    | /api/cars/available                 | Get available only       | — |
| PUT    | /api/cars/{id}/availability?available=true | Toggle availability | — |
| DELETE | /api/cars/{id}                      | Delete car               | — |

### Rental & Billing APIs

| Method | Endpoint                          | Description               | Request Body |
|--------|-----------------------------------|---------------------------|--------------|
| POST   | /api/rentals                      | Create rental + bill      | `{"customerId":1,"carId":2,"numberOfDays":5}` |
| GET    | /api/rentals                      | All billing records       | — |
| GET    | /api/rentals/{id}                 | Specific bill             | — |
| GET    | /api/rentals/customer/{id}        | Customer history          | — |
| PUT    | /api/rentals/{id}/return          | Return car                | — |

---

## 🧪 Postman Testing Guide

Test APIs in this exact order:

### 1. Add a Customer
```
POST http://localhost:8080/api/customers
Body (JSON):
{
  "name": "Prahlad Kumar",
  "phone": "9876543210",
  "email": "prahlad@email.com"
}
Expected: 201 Created, customer object with id=1
```

### 2. Add a Car
```
POST http://localhost:8080/api/cars
Body (JSON):
{
  "brand": "Toyota",
  "model": "Camry",
  "pricePerDay": 2500
}
Expected: 201 Created, car object with id=1, available=true
```

### 3. View Available Cars
```
GET http://localhost:8080/api/cars/available
Expected: Array with the Toyota Camry
```

### 4. Create Rental (BILLING CALCULATION)
```
POST http://localhost:8080/api/rentals
Body (JSON):
{
  "customerId": 1,
  "carId": 1,
  "numberOfDays": 5
}
Expected: 201 Created
Response will include:
{
  "id": 1,
  "customer": { "name": "Prahlad Kumar", ... },
  "car": { "model": "Camry", "pricePerDay": 2500, ... },
  "numberOfDays": 5,
  "totalAmount": 12500.0,    ← 2500 × 5 = 12500 ✅
  "rentalDate": "2024-01-15"
}
```

### 5. Check Car Availability Changed
```
GET http://localhost:8080/api/cars/available
Expected: Empty array (car is now rented out)
```

### 6. View All Bills
```
GET http://localhost:8080/api/rentals
Expected: Array with the rental record
```

### 7. Return Car
```
PUT http://localhost:8080/api/rentals/1/return
Expected: 200 OK, car becomes available again
```

---

## 💡 Billing Calculation (Core Logic)

Located in `RentalService.java`:

```java
// BILLING CALCULATION
double totalAmount = car.getPricePerDay() * dto.getNumberOfDays();
```

**Example:**
- Car: Toyota Camry → ₹2,500/day
- Duration: 5 days
- **Total = 2500 × 5 = ₹12,500** (stored in DB, returned to React)

---

## 🗄️ Database Schema (Auto-Created)

```sql
-- customers table
CREATE TABLE customers (
  id    BIGINT PRIMARY KEY AUTO_INCREMENT,
  name  VARCHAR(255) NOT NULL,
  phone VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE
);

-- cars table
CREATE TABLE cars (
  id           BIGINT PRIMARY KEY AUTO_INCREMENT,
  brand        VARCHAR(255) NOT NULL,
  model        VARCHAR(255) NOT NULL,
  price_per_day DOUBLE NOT NULL,
  available    BIT NOT NULL
);

-- rentals table (with foreign keys)
CREATE TABLE rentals (
  id             BIGINT PRIMARY KEY AUTO_INCREMENT,
  customer_id    BIGINT NOT NULL,
  car_id         BIGINT NOT NULL,
  number_of_days INT NOT NULL,
  total_amount   DOUBLE NOT NULL,
  rental_date    DATE NOT NULL,
  FOREIGN KEY (customer_id) REFERENCES customers(id),
  FOREIGN KEY (car_id) REFERENCES cars(id)
);
```

---

## 🎯 End-to-End Flow

```
User fills BookingPage form in React
         ↓
React collects: { customerId, carId, numberOfDays }
         ↓
Axios POST → http://localhost:8080/api/rentals
         ↓
RentalController.createRental(@RequestBody dto)
         ↓
RentalService.createRental(dto):
  1. Fetch Customer from DB
  2. Fetch Car, check available == true
  3. totalAmount = pricePerDay × numberOfDays   ← BILLING
  4. Save Rental to DB
  5. Set car.available = false
         ↓
JSON response sent back to React:
{ id, customer, car, numberOfDays, totalAmount, rentalDate }
         ↓
React displays the bill on screen ✅
```

---

## 🧑‍🏫 Evaluation Talking Points

1. **Layered Architecture** — Controller → Service → Repository → Entity, each layer has one responsibility
2. **Dependency Injection** — `@Autowired` on constructors, Spring manages object lifecycle
3. **JPA/Hibernate** — No SQL written manually; `JpaRepository` provides all CRUD
4. **REST API** — HTTP verbs (GET/POST/PUT/DELETE) map to CRUD operations
5. **Billing Logic** — Lives in Service layer (not Controller), calculation formula is `pricePerDay × days`
6. **Relationships** — `@ManyToOne` in Rental creates FK to Customer and Car
7. **DTOs** — `RentalRequestDTO` decouples API input from entity structure
8. **CORS** — `@CrossOrigin` allows React (port 3000) to call Spring Boot (port 8080)
9. **React Hooks** — `useState` for local state, `useEffect` for API calls on mount
10. **Axios Service Layer** — All API calls centralized in `services/api.js`
