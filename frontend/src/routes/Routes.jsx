import React from "react";
import { Routes, Route, Navigate } from "react-router-dom";
import LoginPage from "../pages/LoginPage";
import RegistrationPage from "../pages/RegistrationPage";
import CustomerHomePage from "../pages/CustomerHomePage";
import CartPage from "../pages/CartPage";
import OrderPage from "../pages/OrderPage";
import AdminLogin from "../pages/AdminLogin"; 
import AdminDashboard from "../pages/AdminDashboard";
import { ROUTES, ROLES, STORAGE_KEYS } from "../constants/appConstants";

const RoleProtectedRoute = ({ role, children }) => {
  if (sessionStorage.getItem(STORAGE_KEYS.ROLE) !== role) {
    return <Navigate to={role === ROLES.ADMIN ? ROUTES.ADMIN_LOGIN : ROUTES.LOGIN} replace />;
  }

  return children;
};

const AppRoutes = () => {
  return (
    <Routes>
      <Route path={ROUTES.LOGIN} element={<LoginPage />} />
      <Route path={ROUTES.REGISTER} element={<RegistrationPage />} />
      <Route path={ROUTES.CUSTOMER_HOME} element={<RoleProtectedRoute role={ROLES.CUSTOMER}><CustomerHomePage /></RoleProtectedRoute>} />
      <Route path={ROUTES.CART} element={<RoleProtectedRoute role={ROLES.CUSTOMER}><CartPage /></RoleProtectedRoute>} />
      <Route path={ROUTES.ORDERS} element={<RoleProtectedRoute role={ROLES.CUSTOMER}><OrderPage /></RoleProtectedRoute>} />
      <Route path={ROUTES.ADMIN_LOGIN} element={<AdminLogin />} />
      <Route path={ROUTES.ADMIN_DASHBOARD} element={<RoleProtectedRoute role={ROLES.ADMIN}><AdminDashboard /></RoleProtectedRoute>} />
      <Route path="/adminhome" element={<RoleProtectedRoute role={ROLES.ADMIN}><AdminDashboard /></RoleProtectedRoute>} />
      <Route path="*" element={<Navigate to={ROUTES.LOGIN} replace />} />
    </Routes>
  );
};

export default AppRoutes;
