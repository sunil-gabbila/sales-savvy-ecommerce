package com.kodnest.salessavvy.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.service.OrderService;
import com.kodnest.salessavvy.constant.ApiConstants;
import com.kodnest.salessavvy.constant.CorsConstants;
import com.kodnest.salessavvy.constant.MessageConstants;
import com.kodnest.salessavvy.constant.RequestConstants;
import com.kodnest.salessavvy.constant.ResponseConstants;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin(origins = CorsConstants.LOCALHOST_5174, allowCredentials = CorsConstants.ALLOW_CREDENTIALS)
@RequestMapping(ApiConstants.API_ORDERS)
public class OrderController {

    private final OrderService orderService;

    OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * Fetches all successful orders for the authenticated user.
     *
     * @param request HttpServletRequest containing the authenticated user details.
     * @return A ResponseEntity containing the user's role, username, and their orders.
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getOrdersForUser(HttpServletRequest request) {
        try {
            // Retrieve the authenticated user from the request
            User authenticatedUser = (User) request.getAttribute(RequestConstants.AUTHENTICATED_USER);

            // Handle unauthenticated requests
            if (authenticatedUser == null) {
                return ResponseEntity.status(401).body(Map.of(ResponseConstants.ERROR, MessageConstants.USER_NOT_AUTHENTICATED));
            }

            // Fetch orders for the user via the service layer
            Map<String, Object> response = orderService.getOrdersForUser(authenticatedUser);

            // Return the response with HTTP 200 OK
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            // Handle cases where user details are invalid or missing
            return ResponseEntity.status(400).body(Map.of(ResponseConstants.ERROR, e.getMessage()));
        } catch (Exception e) {
            // Handle unexpected exceptions
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of(ResponseConstants.ERROR, MessageConstants.UNEXPECTED_ERROR));
        }
    }
}
