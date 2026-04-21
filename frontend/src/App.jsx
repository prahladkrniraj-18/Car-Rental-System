// App.jsx
// ============================================================
// Root component — manages page navigation via useState
// No react-router needed; page switching is done with state
// ============================================================

import React, { useState } from 'react';
import Navbar from './components/Navbar';
import CustomerPage from './pages/CustomerPage';
import CarPage from './pages/CarPage';
import BookingPage from './pages/BookingPage';
import BillingPage from './pages/BillingPage';
import './App.css';

function App() {
  // 'activePage' controls which page is shown
  const [activePage, setActivePage] = useState('customers');

  const renderPage = () => {
    switch (activePage) {
      case 'customers': return <CustomerPage />;
      case 'cars':      return <CarPage />;
      case 'booking':   return <BookingPage />;
      case 'billing':   return <BillingPage />;
      default:          return <CustomerPage />;
    }
  };

  return (
    <div className="app">
      <Navbar activePage={activePage} setActivePage={setActivePage} />
      <main className="main-content">
        {renderPage()}
      </main>
      <footer className="footer">
        Car Rental Billing System — Full-Stack Capstone Project | Spring Boot + React + MySQL
      </footer>
    </div>
  );
}

export default App;
