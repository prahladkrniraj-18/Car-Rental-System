// pages/BookingPage.jsx
// ============================================================
// Booking Page — Select customer + car + days → Calculate Bill
// This is the core feature of the application.
// ============================================================

import React, { useState, useEffect } from 'react';
import { customerAPI, carAPI, rentalAPI } from '../services/api';

function BookingPage() {
  const [customers, setCustomers] = useState([]);
  const [availableCars, setAvailableCars] = useState([]);
  const [formData, setFormData] = useState({ customerId: '', carId: '', numberOfDays: '' });
  const [billResult, setBillResult] = useState(null);   // Holds the calculated bill from API
  const [message, setMessage] = useState({ text: '', type: '' });
  const [loading, setLoading] = useState(false);

  // Load customers and available cars on mount
  useEffect(() => {
    const loadData = async () => {
      try {
        const [custRes, carRes] = await Promise.all([
          customerAPI.getAllCustomers(),
          carAPI.getAvailableCars(),
        ]);
        setCustomers(custRes.data);
        setAvailableCars(carRes.data);
      } catch { showMessage('Failed to load data. Is the backend running?', 'error'); }
    };
    loadData();
  }, []);

  const handleChange = (e) => setFormData({ ...formData, [e.target.name]: e.target.value });

  // Get selected car's price for live preview
  const selectedCar = availableCars.find((c) => c.id === parseInt(formData.carId));
  const previewAmount = selectedCar && formData.numberOfDays
    ? (selectedCar.pricePerDay * parseInt(formData.numberOfDays)).toLocaleString()
    : null;

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!formData.customerId || !formData.carId || !formData.numberOfDays) {
      showMessage('Please fill in all fields.', 'error'); return;
    }
    if (parseInt(formData.numberOfDays) < 1) {
      showMessage('Number of days must be at least 1.', 'error'); return;
    }

    setLoading(true);
    setBillResult(null);
    try {
      const payload = {
        customerId: parseInt(formData.customerId),
        carId: parseInt(formData.carId),
        numberOfDays: parseInt(formData.numberOfDays),
      };
      const res = await rentalAPI.createRental(payload);
      setBillResult(res.data);          // Show the bill returned from backend
      showMessage('Booking confirmed! Bill generated.', 'success');
      setFormData({ customerId: '', carId: '', numberOfDays: '' });
      // Refresh available cars list (booked car won't appear anymore)
      const carRes = await carAPI.getAvailableCars();
      setAvailableCars(carRes.data);
    } catch (err) {
      showMessage(err.response?.data || 'Booking failed. Please try again.', 'error');
    } finally { setLoading(false); }
  };

  const showMessage = (text, type) => {
    setMessage({ text, type });
    setTimeout(() => setMessage({ text: '', type: '' }), 5000);
  };

  return (
    <div className="page-container">
      <h2 className="page-title">📋 New Rental Booking</h2>

      {message.text && <div className={`alert alert-${message.type}`}>{message.text}</div>}

      <div className="card">
        <h3>Booking Details</h3>
        <form onSubmit={handleSubmit} className="form-grid">
          <div className="form-group">
            <label>Select Customer *</label>
            <select name="customerId" value={formData.customerId} onChange={handleChange}>
              <option value="">-- Choose Customer --</option>
              {customers.map((c) => (
                <option key={c.id} value={c.id}>{c.name} ({c.phone})</option>
              ))}
            </select>
            {customers.length === 0 && <small className="hint">No customers found. Add customers first.</small>}
          </div>

          <div className="form-group">
            <label>Select Car *</label>
            <select name="carId" value={formData.carId} onChange={handleChange}>
              <option value="">-- Choose Available Car --</option>
              {availableCars.map((car) => (
                <option key={car.id} value={car.id}>
                  {car.brand} {car.model} — ₹{car.pricePerDay.toLocaleString()}/day
                </option>
              ))}
            </select>
            {availableCars.length === 0 && <small className="hint">No cars available currently.</small>}
          </div>

          <div className="form-group">
            <label>Number of Days *</label>
            <input
              type="number"
              name="numberOfDays"
              placeholder="e.g. 5"
              value={formData.numberOfDays}
              onChange={handleChange}
              min="1"
            />
          </div>

          {/* LIVE BILL PREVIEW */}
          {previewAmount && (
            <div className="form-group preview-box">
              <label>Estimated Total</label>
              <div className="preview-amount">
                ₹{previewAmount}
                <span className="preview-calc">
                  ({selectedCar.brand} {selectedCar.model}: ₹{selectedCar.pricePerDay.toLocaleString()} × {formData.numberOfDays} days)
                </span>
              </div>
            </div>
          )}

          <div className="form-group form-submit">
            <button type="submit" className="btn btn-primary" disabled={loading}>
              {loading ? 'Processing...' : '✅ Confirm Booking & Generate Bill'}
            </button>
          </div>
        </form>
      </div>

      {/* BILL RESULT — shown after successful booking */}
      {billResult && (
        <div className="card bill-card">
          <div className="bill-header">
            <h3>🧾 Rental Bill</h3>
            <span className="bill-id">Bill #{billResult.id}</span>
          </div>
          <div className="bill-grid">
            <div className="bill-row">
              <span className="bill-label">Customer</span>
              <span className="bill-value">{billResult.customer.name}</span>
            </div>
            <div className="bill-row">
              <span className="bill-label">Phone</span>
              <span className="bill-value">{billResult.customer.phone}</span>
            </div>
            <div className="bill-row">
              <span className="bill-label">Car</span>
              <span className="bill-value">{billResult.car.brand} {billResult.car.model}</span>
            </div>
            <div className="bill-row">
              <span className="bill-label">Rate</span>
              <span className="bill-value">₹{billResult.car.pricePerDay.toLocaleString()} / day</span>
            </div>
            <div className="bill-row">
              <span className="bill-label">Duration</span>
              <span className="bill-value">{billResult.numberOfDays} days</span>
            </div>
            <div className="bill-row">
              <span className="bill-label">Rental Date</span>
              <span className="bill-value">{billResult.rentalDate}</span>
            </div>
            <div className="bill-row bill-total">
              <span className="bill-label">TOTAL AMOUNT</span>
              <span className="bill-value total-highlight">₹{billResult.totalAmount.toLocaleString()}</span>
            </div>
          </div>
          <p className="bill-formula">
            Formula: ₹{billResult.car.pricePerDay.toLocaleString()} × {billResult.numberOfDays} days = ₹{billResult.totalAmount.toLocaleString()}
          </p>
        </div>
      )}
    </div>
  );
}

export default BookingPage;
