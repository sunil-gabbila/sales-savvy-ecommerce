import React from "react";
import { Routes, Route, Navigate } from "react-router-dom";
import LoginPage from "../pages/LoginPage";
import RegistrationPage from "../pages/RegistrationPage";
import CustomerHomePage from "../pages/CustomerHomePage";
import CartPage from "../pages/CartPage";
import OrderPage from "../pages/OrderPage";
import AdminLogin from "../pages/AdminLogin"; 
import AdminDashboard from "../pages/AdminDashboard";

const RoleProtectedRoute = ({ role, children }) => {
  if (sessionStorage.getItem("role") !== role) {
    return <Navigate to={role === "ADMIN" ? "/admin" : "/"} replace />;
  }

  return children;
};

const AppRoutes = () => {
  return (
    <Routes>
      <Route path="/" element={<LoginPage />} />
      <Route path="/register" element={<RegistrationPage />} />
      <Route path="/customerhome" element={<RoleProtectedRoute role="CUSTOMER"><CustomerHomePage /></RoleProtectedRoute>} />
      <Route path="/UserCartPage" element={<RoleProtectedRoute role="CUSTOMER"><CartPage /></RoleProtectedRoute>} />
      <Route path="/orders" element={<RoleProtectedRoute role="CUSTOMER"><OrderPage /></RoleProtectedRoute>} />
      <Route path="/admin" element={<AdminLogin />} />
      <Route path="/admindashboard" element={<RoleProtectedRoute role="ADMIN"><AdminDashboard /></RoleProtectedRoute>} />
      <Route path="/adminhome" element={<RoleProtectedRoute role="ADMIN"><AdminDashboard /></RoleProtectedRoute>} />
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
};

export default AppRoutes;
