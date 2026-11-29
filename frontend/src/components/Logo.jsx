import React from 'react';
import { useNavigate } from 'react-router-dom';
import logo from '../assets/logo-sunil.png';
import '../assets/styles.css';

export default function Logo() {
  const navigate = useNavigate();

  return (
    <div className="logo-container" onClick={() => navigate('/customerhome')}>
      <img
        src={logo}
        alt="SalesSavvy Logo"
        className="logo-image"
      />
      <span className="logo-text">SalesSavvy</span>
    </div>
  );
}
