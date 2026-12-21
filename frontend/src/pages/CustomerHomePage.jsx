import React, { useState, useEffect } from 'react';
import { CategoryNavigation } from '../components/CategoryNavigation';
import { ProductList } from '../components/ProductList';
import { Footer } from '../components/Footer';
import { Header } from '../components/Header';
import '../assets/styles.css';
import { API_ENDPOINTS } from '../constants/appConstants';

export default function CustomerHomePage() {
  const [products, setProducts] = useState([]);
  const [cartCount, setCartCount] = useState(0);
  const [username, setUsername] = useState('');
  const [cartError, setCartError] = useState(false); // State for cart fetch error
  const [isCartLoading, setIsCartLoading] = useState(true); // State for cart loading


  useEffect(() => {
    fetchProducts();
    if (username) {
      fetchCartCount(); // Fetch cart count only if username is available
    }
  }, [username]); // Re-run cart count fetch if username changes

  const fetchProducts = async (category = '') => {
    try {
      const response = await fetch(
        `${API_ENDPOINTS.PRODUCTS}${category ? `?category=${encodeURIComponent(category)}` : ''}`,
        { credentials: 'include' } // Include authToken as a cookie
      );
      const data = await response.json();
      if (!response.ok) {
        throw new Error(data.error || `Request failed with status ${response.status}`);
      }
      setUsername(data.user?.name || 'Guest'); // Extract username
      setProducts(data.products || []);
    } catch (error) {
      console.error('Error fetching products:', error);
      setProducts([]);
    }
  };

  const fetchCartCount = async () => {
    setIsCartLoading(true); // Set loading state
    try {
      const response = await fetch(`${API_ENDPOINTS.CART_ITEM_COUNT}?username=${encodeURIComponent(username)}`, {
        credentials: 'include', // Include authToken as a cookie
      });
      if (!response.ok) {
        throw new Error(`Request failed with status ${response.status}`);
      }
      const count = await response.json();
      setCartCount(count);
      setCartError(false); // Reset error state if successful
    } catch (error) {
      console.error('Error fetching cart count:', error);
      setCartError(true); // Set error state
    } finally {
      setIsCartLoading(false); // Remove loading state
    }
  };

  const handleCategoryClick = (category) => {
    fetchProducts(category);
  };

  const handleAddToCart = async (productId) => {
    if (!username) {
      console.error('Username is required to add items to the cart');
      return;
    }
    try {
      const response = await fetch(API_ENDPOINTS.CART_ADD, {
        credentials: 'include',
        method: 'POST',
        body: JSON.stringify({ username, productId }), // Include username and productId in the request
        headers: { 'Content-Type': 'application/json' },
        // Include authToken as a cookie
      });

      if (response.ok) {
        fetchCartCount(); // Update cart count
      } else {
        console.error('Failed to add product to cart');
      }
    } catch (error) {
      console.error('Error adding product to cart:', error);
    }
  };

  return (
    <div className="customer-homepage">
      <Header
        cartCount={isCartLoading ? '...' : cartError ? 'Error' : cartCount}
        username={username}
      />
      <nav className="navigation">
        <CategoryNavigation onCategoryClick={handleCategoryClick} />
      </nav>
      <main className="main-content">
        <ProductList products={products} onAddToCart={handleAddToCart} />
      </main>
      <Footer />
    </div>
  );
}
