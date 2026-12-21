package com.kodnest.salessavvy.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.repository.UserRepository;
import com.kodnest.salessavvy.service.CartService;
import com.kodnest.salessavvy.constant.ApiConstants;
import com.kodnest.salessavvy.constant.CorsConstants;
import com.kodnest.salessavvy.constant.RequestConstants;
import com.kodnest.salessavvy.constant.ApplicationConstants;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin(origins = CorsConstants.LOCALHOST_5174, allowCredentials = CorsConstants.ALLOW_CREDENTIALS)
@RequestMapping(ApiConstants.API_CART)
public class CartController {

    private final CartService cartService;

    private final UserRepository userRepository;

    CartController(UserRepository userRepository, CartService cartService) {
        this.cartService = cartService;
        this.userRepository = userRepository;
    }

    // Fetch userId from username coming from the filter and get cart item count
    @GetMapping(ApiConstants.CART_ITEM_COUNT)
    public ResponseEntity<Integer> getCartItemCount(@RequestParam String username) {
        // Fetch user by username to get the userId
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

        // Call the service to get the total cart item count
        int count = cartService.getCartItemCount(user.getUserId());
        return ResponseEntity.ok(count);
    }

    // Fetch all cart items for the user (based on username)
    @GetMapping(ApiConstants.CART_ITEMS)
    public ResponseEntity<Map<String, Object>> getCartItems(HttpServletRequest request) {
        // Fetch user by username to get the userId
    	User user= (User) request.getAttribute(RequestConstants.AUTHENTICATED_USER);
     //   User user = userRepository.findByUsername(un)
       //         .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

        // Call the service to get cart items for the user
        Map<String, Object> cartItems = cartService.getCartItems(user.getUserId());
        return ResponseEntity.ok(cartItems);
    }

    // Add an item to the cart
    @PostMapping(ApiConstants.CART_ADD)
    @CrossOrigin(origins = CorsConstants.LOCALHOST_5174, allowCredentials = CorsConstants.ALLOW_CREDENTIALS)
    public ResponseEntity<Void> addToCart(@RequestBody Map<String, Object> request) {
        String username = (String) request.get(RequestConstants.USERNAME);
        int productId = (int) request.get(RequestConstants.PRODUCT_ID);

        // Handle quantity: Default to 1 if not provided
        int quantity = request.containsKey(RequestConstants.QUANTITY)
                ? (int) request.get(RequestConstants.QUANTITY)
                : ApplicationConstants.DEFAULT_CART_QUANTITY;

        // Fetch the user using username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

        // Add the product to the cart
        cartService.addToCart(user.getUserId(), productId, quantity);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // Update Cart Item Quantity
    @PutMapping(ApiConstants.CART_UPDATE)
    public ResponseEntity<Void> updateCartItemQuantity(@RequestBody Map<String, Object> request) {
        String username = (String) request.get(RequestConstants.USERNAME);
        int productId = (int) request.get(RequestConstants.PRODUCT_ID);
        int quantity = (int) request.get(RequestConstants.QUANTITY);

        // Fetch the user using username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

        // Update the cart item quantity
        cartService.updateCartItemQuantity(user.getUserId(), productId, quantity);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    // Delete Cart Item
    @DeleteMapping(ApiConstants.CART_DELETE)
    public ResponseEntity<Void> deleteCartItem(@RequestBody Map<String, Object> request) {
        String username = (String) request.get(RequestConstants.USERNAME);
        int productId = (int) request.get(RequestConstants.PRODUCT_ID);

        // Fetch the user using username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));

        // Delete the cart item
        cartService.deleteCartItem(user.getUserId(), productId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
