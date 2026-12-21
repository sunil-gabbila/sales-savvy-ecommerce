package com.kodnest.salessavvy.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.salessavvy.entity.Product;
import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.service.ProductService;
import com.kodnest.salessavvy.constant.ApiConstants;
import com.kodnest.salessavvy.constant.CorsConstants;
import com.kodnest.salessavvy.constant.MessageConstants;
import com.kodnest.salessavvy.constant.RequestConstants;
import com.kodnest.salessavvy.constant.ResponseConstants;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin(origins = CorsConstants.LOCALHOST_5174, allowCredentials = CorsConstants.ALLOW_CREDENTIALS)
@RequestMapping(ApiConstants.API_PRODUCTS)
public class ProductController {

    private final ProductService productService;

    ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getProducts(
            @RequestParam(required = false) String category,
            HttpServletRequest request) {
        try {
            // Retrieve authenticated user from the request attribute set by the filter
            User authenticatedUser = (User) request.getAttribute(RequestConstants.AUTHENTICATED_USER);
            if (authenticatedUser == null) {
                return ResponseEntity.status(401).body(Map.of(ResponseConstants.ERROR, MessageConstants.UNAUTHORIZED_ACCESS));
            }

            // Fetch products based on the category filter
            List<Product> products = productService.getProductsByCategory(category);

            // Build the response
            Map<String, Object> response = new HashMap<>();
            
            // Add user info
            Map<String, String> userInfo = new HashMap<>();
            userInfo.put(ResponseConstants.NAME, authenticatedUser.getUsername());
            userInfo.put(ResponseConstants.ROLE, authenticatedUser.getRole().name());
            response.put(ResponseConstants.USER, userInfo);

            // Add product details
            List<Map<String, Object>> productList = new ArrayList<>();
            for (Product product : products) {
                Map<String, Object> productDetails = new HashMap<>();
                productDetails.put("product_id", product.getProductId());
                productDetails.put(ResponseConstants.NAME, product.getName());
                productDetails.put(ResponseConstants.DESCRIPTION, product.getDescription());
                productDetails.put(ResponseConstants.PRICE, product.getPrice());
                productDetails.put(ResponseConstants.STOCK, product.getStock());

                // Fetch product images
                List<String> images = productService.getProductImages(product.getProductId());
                productDetails.put(ResponseConstants.IMAGES, images);

                productList.add(productDetails);
            }
            response.put(ResponseConstants.PRODUCTS, productList);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
