// pages/CarPage.jsx
import React, { useState, useEffect } from 'react';
import { carAPI } from '../services/api';

function CarPage() {
  const [cars, setCars] = useState([]);
  const [formData, setFormData] = useState({ brand: '', model: '', pricePerDay: '' });
  const [message, setMessage] = useState({ text: '', type: '' });
  const [loading, setLoading] = useState(false);

  useEffect(() => { fetchCars(); }, []);

  const fetchCars = async () => {
    try {
      const res = await carAPI.getAllCars();
      setCars(res.data);
    } catch { showMessage('Failed to load cars.', 'error'); }
  };

  const handleChange = (e) => setFormData({ ...formData, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!formData.brand || !formData.model || !formData.pricePerDay) {
      showMessage('Please fill in all fields.', 'error'); return;
    }
    if (isNaN(formData.pricePerDay) || Number(formData.pricePerDay) <= 0) {
      showMessage('Price per day must be a positive number.', 'error'); return;
    }
    setLoading(true);
    try {
      await carAPI.addCar({ ...formData, pricePerDay: parseFloat(formData.pricePerDay) });
      showMessage('Car added successfully!', 'success');
      setFormData({ brand: '', model: '', pricePerDay: '' });
      fetchCars();
    } catch (err) {
      showMessage(err.response?.data || 'Failed to add car.', 'error');
    } finally { setLoading(false); }
  };

  const handleToggleAvailability = async (car) => {
    try {
      await carAPI.updateAvailability(car.id, !car.available);
      showMessage(`Car marked as ${!car.available ? 'Available' : 'Unavailable'}.`, 'success');
      fetchCars();
    } catch { showMessage('Failed to update availability.', 'error'); }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Delete this car?')) return;
    try {
      await carAPI.deleteCar(id);
      showMessage('Car deleted.', 'success');
      fetchCars();
    } catch { showMessage('Failed to delete car.', 'error'); }
  };

  const showMessage = (text, type) => {
    setMessage({ text, type });
    setTimeout(() => setMessage({ text: '', type: '' }), 4000);
  };

  return (
    <div className="page-container">
      <h2 className="page-title">🚗 Car Management</h2>

      {message.text && <div className={`alert alert-${message.type}`}>{message.text}</div>}

      <div className="card">
        <h3>Add New Car</h3>
        <form onSubmit={handleSubmit} className="form-grid">
          <div className="form-group">
            <label>Brand *</label>
            <input type="text" name="brand" placeholder="e.g. Toyota" value={formData.brand} onChange={handleChange} />
          </div>
          <div className="form-group">
            <label>Model *</label>
            <input type="text" name="model" placeholder="e.g. Camry" value={formData.model} onChange={handleChange} />
          </div>
          <div className="form-group">
            <label>Price Per Day (₹) *</label>
            <input type="number" name="pricePerDay" placeholder="e.g. 2500" value={formData.pricePerDay} onChange={handleChange} min="1" />
          </div>
          <div className="form-group form-submit">
            <button type="submit" className="btn btn-primary" disabled={loading}>
              {loading ? 'Adding...' : '+ Add Car'}
            </button>
          </div>
        </form>
      </div>

      <div className="card">
        <h3>Fleet Overview ({cars.length} cars)</h3>
        {cars.length === 0 ? (
          <p className="empty-msg">No cars in the fleet yet.</p>
        ) : (
          <div className="table-wrapper">
            <table className="data-table">
              <thead>
                <tr><th>#ID</th><th>Brand</th><th>Model</th><th>Price/Day</th><th>Status</th><th>Actions</th></tr>
              </thead>
              <tbody>
                {cars.map((car) => (
                  <tr key={car.id}>
                    <td>{car.id}</td>
                    <td>{car.brand}</td>
                    <td>{car.model}</td>
                    <td>₹{car.pricePerDay.toLocaleString()}</td>
                    <td>
                      <span className={`badge ${car.available ? 'badge-success' : 'badge-danger'}`}>
                        {car.available ? '✅ Available' : '🔴 Rented'}
                      </span>
                    </td>
                    <td className="action-cell">
                      <button className="btn btn-secondary btn-sm" onClick={() => handleToggleAvailability(car)}>
                        Toggle
                      </button>
                      <button className="btn btn-danger btn-sm" onClick={() => handleDelete(car.id)}>
                        Delete
                      </button>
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

export default CarPage;
