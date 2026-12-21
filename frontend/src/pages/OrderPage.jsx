import React, { useState, useEffect } from 'react';
import { Header } from '../components/Header';
import { Footer } from '../components/Footer';
import '../assets/styles.css';
import { API_ENDPOINTS } from '../constants/appConstants';

export default function OrdersPage() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [cartCount, setCartCount] = useState(0);
  const [username, setUsername] = useState('');
  const [cartError, setCartError] = useState(false); // State for cart fetch error
  const [isCartLoading, setIsCartLoading] = useState(true); // State for cart loading

  useEffect(() => {
    const fetchOrders = async () => {
      try {
        const response = await fetch(API_ENDPOINTS.ORDERS, {
          credentials: 'include',
        });
        const data = await response.json().catch(() => ({}));
        if (!response.ok) {
          throw new Error(data.error || `Failed to fetch orders (${response.status})`);
        }
        setOrders(Array.isArray(data.products) ? data.products : []);
        setUsername(data.username || '');
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchOrders();
  }, []);

  useEffect(() => {
    if (!username) return;

    const fetchCartCount = async () => {
      setIsCartLoading(true);
      try {
        const response = await fetch(`${API_ENDPOINTS.CART_ITEM_COUNT}?username=${encodeURIComponent(username)}`, {
          credentials: 'include',
        });
        if (!response.ok) throw new Error(`Request failed with status ${response.status}`);
        const count = await response.json();
        setCartCount(count);
        setCartError(false);
      } catch (error) {
        console.error('Error fetching cart count:', error);
        setCartError(true);
      } finally {
        setIsCartLoading(false);
      }
    };

    fetchCartCount();
  }, [username]);

  return (
    <div className="maindiv">
    <div className="customer-homepage">
      <Header
        cartCount={isCartLoading ? '...' : cartError ? 'Error' : cartCount}
        username={username}
      />
      <main className="main-content">
        <h1 className="form-title">Your Orders</h1>
        {loading && <p>Loading orders...</p>}
        {error && <p className="error-message">{error}</p>}
        {!loading && !error && orders.length === 0 && (
          <p>No orders found. Start shopping now!</p>
        )}
        {!loading && !error && orders.length > 0 && (
          <div className="orders-list">
            {orders.map((order, index) => (
              <div key={`${order.order_id}-${order.product_id}-${index}`} className="order-card">
                <div className="order-card-header">
                  <h3>Order Id : {order.order_id}</h3>
                </div>
                <div className="order-card-body">
                  <img
                    src={order.image_url}
                    alt={order.name}
                    className="order-product-image"
                  />
                  <div className="order-details">
                    <h3 className="product-name">ProductName : {order.name}</h3>
                    <h3>Description : {order.description}</h3>
                    <h3>Quantity : {order.quantity}</h3>
                    <h3>Price per Unit : ₹{Number(order.price_per_unit || 0).toFixed(2)}</h3>
                    <h3>Total Price : ₹{Number(order.total_price || 0).toFixed(2)}</h3>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </main>
      <Footer />
    </div>
    </div>
  );
}
