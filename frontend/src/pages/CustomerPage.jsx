// pages/CustomerPage.jsx
// ============================================================
// Customer Management Page
// Features: Add customer form + display all customers in table
// Hooks used: useState, useEffect
// ============================================================

import React, { useState, useEffect } from 'react';
import { customerAPI } from '../services/api';

function CustomerPage() {
  // ─── STATE ───────────────────────────────────────────────
  const [customers, setCustomers] = useState([]);      // List of all customers
  const [formData, setFormData] = useState({           // Form input state
    name: '',
    phone: '',
    email: '',
  });
  const [message, setMessage] = useState({ text: '', type: '' }); // Success/Error msg
  const [loading, setLoading] = useState(false);

  // ─── LOAD CUSTOMERS ON MOUNT ─────────────────────────────
  // useEffect with empty [] runs once when component first renders
  useEffect(() => {
    fetchCustomers();
  }, []);

  const fetchCustomers = async () => {
    try {
      const response = await customerAPI.getAllCustomers();
      setCustomers(response.data);
    } catch (error) {
      showMessage('Failed to load customers.', 'error');
    }
  };

  // ─── FORM HANDLERS ───────────────────────────────────────
  const handleChange = (e) => {
    // Updates only the changed field, keeps others intact
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault(); // Prevent page reload

    // Basic validation
    if (!formData.name || !formData.phone || !formData.email) {
      showMessage('Please fill in all fields.', 'error');
      return;
    }

    setLoading(true);
    try {
      await customerAPI.addCustomer(formData);
      showMessage('Customer added successfully!', 'success');
      setFormData({ name: '', phone: '', email: '' }); // Reset form
      fetchCustomers(); // Refresh list
    } catch (error) {
      const msg = error.response?.data || 'Failed to add customer.';
      showMessage(msg, 'error');
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Delete this customer?')) return;
    try {
      await customerAPI.deleteCustomer(id);
      showMessage('Customer deleted.', 'success');
      fetchCustomers();
    } catch (error) {
      const msg = error.response?.data || 'Failed to delete customer.';
      showMessage(msg, 'error');
    }
  };

  const showMessage = (text, type) => {
    setMessage({ text, type });
    setTimeout(() => setMessage({ text: '', type: '' }), 4000);
  };

  // ─── RENDER ──────────────────────────────────────────────
  return (
    <div className="page-container">
      <h2 className="page-title">👤 Customer Management</h2>

      {/* Alert Message */}
      {message.text && (
        <div className={`alert alert-${message.type}`}>{message.text}</div>
      )}

      {/* ADD CUSTOMER FORM */}
      <div className="card">
        <h3>Add New Customer</h3>
        <form onSubmit={handleSubmit} className="form-grid">
          <div className="form-group">
            <label>Full Name *</label>
            <input
              type="text"
              name="name"
              placeholder="e.g. Prahlad Kumar"
              value={formData.name}
              onChange={handleChange}
            />
          </div>
          <div className="form-group">
            <label>Phone Number *</label>
            <input
              type="text"
              name="phone"
              placeholder="e.g. 9876543210"
              value={formData.phone}
              onChange={handleChange}
            />
          </div>
          <div className="form-group">
            <label>Email Address *</label>
            <input
              type="email"
              name="email"
              placeholder="e.g. prahlad@email.com"
              value={formData.email}
              onChange={handleChange}
            />
          </div>
          <div className="form-group form-submit">
            <button type="submit" className="btn btn-primary" disabled={loading}>
              {loading ? 'Adding...' : '+ Add Customer'}
            </button>
          </div>
        </form>
      </div>

      {/* CUSTOMER LIST TABLE */}
      <div className="card">
        <h3>All Customers ({customers.length})</h3>
        {customers.length === 0 ? (
          <p className="empty-msg">No customers yet. Add one above.</p>
        ) : (
          <div className="table-wrapper">
            <table className="data-table">
              <thead>
                <tr>
                  <th>#ID</th>
                  <th>Name</th>
                  <th>Phone</th>
                  <th>Email</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {customers.map((c) => (
                  <tr key={c.id}>
                    <td>{c.id}</td>
                    <td>{c.name}</td>
                    <td>{c.phone}</td>
                    <td>{c.email}</td>
                    <td>
                      <button
                        className="btn btn-danger btn-sm"
                        onClick={() => handleDelete(c.id)}
                      >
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

export default CustomerPage;
