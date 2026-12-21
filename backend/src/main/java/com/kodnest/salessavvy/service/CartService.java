package com.kodnest.salessavvy.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.kodnest.salessavvy.entity.CartItem;
import com.kodnest.salessavvy.entity.Product;
import com.kodnest.salessavvy.entity.ProductImage;
import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.repository.CartRepository;
import com.kodnest.salessavvy.repository.ProductImageRepository;
import com.kodnest.salessavvy.repository.ProductRepository;
import com.kodnest.salessavvy.repository.UserRepository;
import com.kodnest.salessavvy.constant.MessageConstants;
import com.kodnest.salessavvy.constant.ResponseConstants;
import com.kodnest.salessavvy.constant.ApplicationConstants;

@Service
public class CartService {

	private final CartRepository cartRepository;

	private final UserRepository userRepository;

	private final ProductRepository productRepository;

	private final ProductImageRepository productImageRepository;

	CartService(CartRepository cartRepository, UserRepository userRepository, ProductRepository productRepository, ProductImageRepository productImageRepository) {
		this.cartRepository = cartRepository;
		this.userRepository = userRepository;
		this.productRepository = productRepository;
		this.productImageRepository = productImageRepository;
	}

	// Get the total cart item count for a user
	public int getCartItemCount(int userId) {
		return cartRepository.countTotalItems(userId);
	}

	// Add an item to the cart
	public void addToCart(int userId, int productId, int quantity) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));

		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + productId));

		// Fetch cart item for this userId and productId
		Optional<CartItem> existingItem = cartRepository.findByUserAndProduct(userId, productId);

		if (existingItem.isPresent()) {
			CartItem cartItem = existingItem.get();
			cartItem.setQuantity(cartItem.getQuantity() + quantity);
			cartRepository.save(cartItem);
		} else {
			CartItem newItem = new CartItem(user, product, quantity);
			cartRepository.save(newItem);
		}
	}

	// Get Cart Items for a User
	public Map<String, Object> getCartItems(int userId) {
		// Fetch the cart items for the user with product details
		List<CartItem> cartItems = cartRepository.findCartItemsWithProductDetails(userId);

		// Create a response map to hold the cart details
		Map<String, Object> response = new HashMap<>();
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new IllegalArgumentException(MessageConstants.USER_NOT_FOUND));

		response.put(ResponseConstants.USERNAME, user.getUsername());
		response.put(ResponseConstants.ROLE, user.getRole().toString());

		// List to hold the product details
		List<Map<String, Object>> products = new ArrayList<>();
		int overallTotalPrice = 0;

		for (CartItem cartItem : cartItems) {
			Map<String, Object> productDetails = new HashMap<>();

			// Get product details
			Product product = cartItem.getProduct();

			// Fetch product images from the ProductImageRepository
			List<ProductImage> productImages = productImageRepository.findByProduct_ProductId(product.getProductId());
			String imageUrl = null;

			if (productImages != null && !productImages.isEmpty()) {
				// If there are images, get the first image's URL
				imageUrl = productImages.get(0).getImageUrl();
			} else {
				// Set a default image if no images are available
				imageUrl = ApplicationConstants.DEFAULT_IMAGE_URL;
			}

			// Populate product details into the map
			productDetails.put(ResponseConstants.PRODUCT_ID, product.getProductId());
			productDetails.put(ResponseConstants.IMAGE_URL, imageUrl);
			productDetails.put(ResponseConstants.NAME, product.getName());
			productDetails.put(ResponseConstants.DESCRIPTION, product.getDescription());
			productDetails.put(ResponseConstants.PRICE_PER_UNIT, product.getPrice());
			productDetails.put(ResponseConstants.QUANTITY, cartItem.getQuantity());
			productDetails.put(ResponseConstants.TOTAL_PRICE, cartItem.getQuantity() * product.getPrice().doubleValue());

			// Add the product details to the products list
			products.add(productDetails);

			// Add to the overall total price
			overallTotalPrice += cartItem.getQuantity() * product.getPrice().doubleValue();
		}

		// Prepare the final cart response
		Map<String, Object> cart = new HashMap<>();
		cart.put(ResponseConstants.PRODUCTS, products);
		cart.put(ResponseConstants.OVERALL_TOTAL_PRICE, overallTotalPrice);

		// Add the cart details to the response
		response.put(ResponseConstants.CART, cart);

		return response;
	}

	// Update Cart Item Quantity
	@SuppressWarnings("unused")
	public void updateCartItemQuantity(int userId, int productId, int quantity) {
		
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new IllegalArgumentException("User not found"));

		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new IllegalArgumentException("Product not found"));

		// Fetch cart item for this userId and productId
		Optional<CartItem> existingItem = cartRepository.findByUserAndProduct(userId, productId);

		if (existingItem.isPresent()) {
			CartItem cartItem = existingItem.get();
			if (quantity == 0) {
				deleteCartItem(userId, productId);
			} else {
				cartItem.setQuantity(quantity);
				cartRepository.save(cartItem);
			}
		}
	}

	// Delete Cart Item
	@SuppressWarnings("unused")
	public void deleteCartItem(int userId, int productId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new IllegalArgumentException("User not found"));

		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new IllegalArgumentException("Product not found"));

		cartRepository.deleteCartItem(userId, productId);
	}
}
