// RegistrationPage.jsx
import React, { useState } from 'react';
import '../assets/styles.css';
import { API_ENDPOINTS, ROUTES, ROLES } from '../constants/appConstants';

export default function RegistrationPage() {
  const [username, setUsername] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [role, setRole] = useState('');
  const [adminRegistrationKey, setAdminRegistrationKey] = useState('');
  const [error, setError] = useState(null);
  const [success, setSuccess] = useState(null);

  const handleSignUp = async (e) => {
    e.preventDefault();
    setError(null);
    setSuccess(null);

    try {
      const response = await fetch(API_ENDPOINTS.REGISTER, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          username,
          email,
          password,
          role,
          adminRegistrationKey
        }),
      });

      const data = await response.json();

      if (response.ok) {
        console.log('User registered successfully:', data);

        if (role === ROLES.ADMIN) {
          setSuccess(
            'Admin registered successfully! Your account has been created. Redirecting to Admin Login...'
          );

          setTimeout(() => {
            window.location.assign(ROUTES.ADMIN_LOGIN);
          }, 3000);
        } else {
          window.location.assign(ROUTES.LOGIN);
        }
      } else {
        throw new Error(data.error || 'Registration failed');
      }
    } catch (err) {
      setError(err.message);
    }
  };
  return (
    <div className="page-container">
      <div className="form-container">
        <h1 className="form-title">Register</h1>
        {error && <p className="error-message">{error}</p>}

        {success && (
          <p
            className="success-message"
            role="status"
            style={{ color: 'green', fontWeight: 'bold' }}
          >
            {success}
          </p>
        )}
        <form onSubmit={handleSignUp} className="form-content">
          <div className="form-group">
            <label htmlFor="username" className="form-label">Username</label>
            <input
              id="username"
              type="text"
              placeholder="Enter your username"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              required
              className="form-input"
            />
          </div>
          <div className="form-group">
            <label htmlFor="email" className="form-label">Email</label>
            <input
              id="email"
              type="email"
              placeholder="Enter your email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              required
              className="form-input"
            />
          </div>
          <div className="form-group">
            <label htmlFor="password" className="form-label">Password</label>
            <input
              id="password"
              type="password"
              placeholder="Enter your password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
              className="form-input"
            />
          </div>
          <div className="form-group">
            <label htmlFor="role" className="form-label">Role</label>
            <select
              id="role"
              value={role}
              onChange={(e) => setRole(e.target.value)}
              required
              className="form-select"
            >
              <option value="" disabled>Select your role</option>
              <option value="CUSTOMER">Customer</option>
              <option value="ADMIN">Admin</option>
            </select>
          </div>
          {role === 'ADMIN' && (
            <div className="form-group">
              <label htmlFor="adminRegistrationKey" className="form-label">Admin registration key</label>
              <input
                id="adminRegistrationKey"
                type="password"
                value={adminRegistrationKey}
                onChange={(e) => setAdminRegistrationKey(e.target.value)}
                required
                className="form-input"
                autoComplete="off"
              />
            </div>
          )}
          <button type="submit" className="form-button">Sign Up</button>
        </form>
        <p className="form-footer">
          Already a user?{' '}
          <a href="/" className="form-link">Log in here</a>
        </p>
      </div>
    </div>
  );
}



