// services/api.js
// ============================================================
// Centralized API service using Axios
// All backend communication goes through this file
// Base URL points to Spring Boot server on port 8080
// ============================================================

import axios from 'axios';

const BASE_URL = 'http://localhost:8080/api';

// Create a configured axios instance
const api = axios.create({
  baseURL: BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// ─── CUSTOMER APIs ───────────────────────────────────────────

export const customerAPI = {
  // POST /api/customers
  addCustomer: (customer) => api.post('/customers', customer),

  // GET /api/customers
  getAllCustomers: () => api.get('/customers'),

  // GET /api/customers/:id
  getById: (id) => api.get(`/customers/${id}`),

  // DELETE /api/customers/:id
  deleteCustomer: (id) => api.delete(`/customers/${id}`),
};

// ─── CAR APIs ────────────────────────────────────────────────

export const carAPI = {
  // POST /api/cars
  addCar: (car) => api.post('/cars', car),

  // GET /api/cars
  getAllCars: () => api.get('/cars'),

  // GET /api/cars/available
  getAvailableCars: () => api.get('/cars/available'),

  // PUT /api/cars/:id/availability?available=true/false
  updateAvailability: (id, available) =>
    api.put(`/cars/${id}/availability?available=${available}`),

  // DELETE /api/cars/:id
  deleteCar: (id) => api.delete(`/cars/${id}`),
};

// ─── RENTAL & BILLING APIs ───────────────────────────────────

export const rentalAPI = {
  // POST /api/rentals  → Creates rental and calculates bill
  createRental: (rentalData) => api.post('/rentals', rentalData),

  // GET /api/rentals
  getAllRentals: () => api.get('/rentals'),

  // GET /api/rentals/:id
  getById: (id) => api.get(`/rentals/${id}`),

  // GET /api/rentals/customer/:customerId
  getByCustomer: (customerId) => api.get(`/rentals/customer/${customerId}`),

  // PUT /api/rentals/:id/return
  returnCar: (id) => api.put(`/rentals/${id}/return`),
};

export default api;
