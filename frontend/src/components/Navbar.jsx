// components/Navbar.jsx
import React from 'react';

function Navbar({ activePage, setActivePage }) {
  const navItems = [
    { key: 'customers', label: '👤 Customers' },
    { key: 'cars',      label: '🚗 Cars' },
    { key: 'booking',   label: '📋 New Booking' },
    { key: 'billing',   label: '💰 Billing' },
  ];

  return (
    <nav className="navbar">
      <div className="navbar-brand">🚘 CarRental Pro</div>
      <div className="navbar-links">
        {navItems.map((item) => (
          <button
            key={item.key}
            className={`nav-btn ${activePage === item.key ? 'active' : ''}`}
            onClick={() => setActivePage(item.key)}
          >
            {item.label}
          </button>
        ))}
      </div>
    </nav>
  );
}

export default Navbar;
