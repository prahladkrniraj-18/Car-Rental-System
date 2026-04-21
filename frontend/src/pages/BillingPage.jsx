// pages/BillingPage.jsx
// ============================================================
// Billing Records Page — View all rental bills + return car
// ============================================================

import React, { useState, useEffect } from 'react';
import { rentalAPI } from '../services/api';

function BillingPage() {
  const [rentals, setRentals] = useState([]);
  const [message, setMessage] = useState({ text: '', type: '' });
  const [loading, setLoading] = useState(true);

  useEffect(() => { fetchRentals(); }, []);

  const fetchRentals = async () => {
    setLoading(true);
    try {
      const res = await rentalAPI.getAllRentals();
      setRentals(res.data);
    } catch { showMessage('Failed to load rental records.', 'error'); }
    finally { setLoading(false); }
  };

  const handleReturn = async (id) => {
    if (!window.confirm('Mark this car as returned?')) return;
    try {
      await rentalAPI.returnCar(id);
      showMessage('Car returned successfully. It is now available.', 'success');
      fetchRentals();
    } catch (err) {
      showMessage(err.response?.data || 'Failed to return car.', 'error');
    }
  };

  const showMessage = (text, type) => {
    setMessage({ text, type });
    setTimeout(() => setMessage({ text: '', type: '' }), 4000);
  };

  // Calculate total revenue from all rentals
  const totalRevenue = rentals.reduce((sum, r) => sum + r.totalAmount, 0);

  return (
    <div className="page-container">
      <h2 className="page-title">💰 Billing Records</h2>

      {message.text && <div className={`alert alert-${message.type}`}>{message.text}</div>}

      {/* Summary Stats */}
      <div className="stats-row">
        <div className="stat-card">
          <div className="stat-number">{rentals.length}</div>
          <div className="stat-label">Total Bookings</div>
        </div>
        <div className="stat-card">
          <div className="stat-number">₹{totalRevenue.toLocaleString()}</div>
          <div className="stat-label">Total Revenue</div>
        </div>
        <div className="stat-card">
          <div className="stat-number">{rentals.filter(r => !r.car.available).length}</div>
          <div className="stat-label">Cars Currently Out</div>
        </div>
      </div>

      <div className="card">
        <div className="card-header-row">
          <h3>All Rental Bills</h3>
          <button className="btn btn-secondary btn-sm" onClick={fetchRentals}>🔄 Refresh</button>
        </div>

        {loading ? (
          <p className="empty-msg">Loading...</p>
        ) : rentals.length === 0 ? (
          <p className="empty-msg">No rentals yet. Create a booking first.</p>
        ) : (
          <div className="table-wrapper">
            <table className="data-table">
              <thead>
                <tr>
                  <th>Bill #</th>
                  <th>Customer</th>
                  <th>Car</th>
                  <th>Days</th>
                  <th>Rate/Day</th>
                  <th>Total Amount</th>
                  <th>Date</th>
                  <th>Car Status</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {rentals.map((r) => (
                  <tr key={r.id}>
                    <td><strong>#{r.id}</strong></td>
                    <td>{r.customer.name}<br/><small>{r.customer.phone}</small></td>
                    <td>{r.car.brand} {r.car.model}</td>
                    <td>{r.numberOfDays} days</td>
                    <td>₹{r.car.pricePerDay.toLocaleString()}</td>
                    <td><strong className="amount-highlight">₹{r.totalAmount.toLocaleString()}</strong></td>
                    <td>{r.rentalDate}</td>
                    <td>
                      <span className={`badge ${r.car.available ? 'badge-success' : 'badge-danger'}`}>
                        {r.car.available ? '✅ Returned' : '🔴 Out'}
                      </span>
                    </td>
                    <td>
                      {!r.car.available && (
                        <button className="btn btn-secondary btn-sm" onClick={() => handleReturn(r.id)}>
                          Return Car
                        </button>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}

export default BillingPage;
