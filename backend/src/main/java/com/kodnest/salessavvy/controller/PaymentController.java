package com.kodnest.salessavvy.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.salessavvy.entity.OrderItem;
import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.repository.UserRepository;
import com.kodnest.salessavvy.service.PaymentService;
import com.razorpay.RazorpayException;
import com.kodnest.salessavvy.constant.ApiConstants;
import com.kodnest.salessavvy.constant.CorsConstants;
import com.kodnest.salessavvy.constant.MessageConstants;
import com.kodnest.salessavvy.constant.RequestConstants;
import com.kodnest.salessavvy.constant.ResponseConstants;
import com.kodnest.salessavvy.constant.ApplicationConstants;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin(origins = CorsConstants.LOCALHOST_5174, allowCredentials = CorsConstants.ALLOW_CREDENTIALS)
@RequestMapping(ApiConstants.API_PAYMENT)
public class PaymentController {

    private final PaymentService paymentService;

    private final UserRepository userRepository;

    PaymentController(PaymentService paymentService, UserRepository userRepository) {
        this.paymentService = paymentService;
        this.userRepository = userRepository;
    }

    /**
     * Create Razorpay Order
     * @param requestBody Map containing totalAmount and cartItems
     * @param request HttpServletRequest for authenticated user
     * @return ResponseEntity with Razorpay Order ID
     */
    @PostMapping(ApiConstants.PAYMENT_CREATE)
    public ResponseEntity<Map<String, Object>> createPaymentOrder(@RequestBody Map<String, Object> requestBody, HttpServletRequest request) {
        try {
            // Fetch authenticated user
            User user = (User) request.getAttribute(RequestConstants.AUTHENTICATED_USER);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of(ResponseConstants.ERROR, MessageConstants.USER_NOT_AUTHENTICATED));
            }

            // Extract totalAmount and cartItems from the request body
            BigDecimal totalAmount = new BigDecimal(requestBody.get(RequestConstants.TOTAL_AMOUNT).toString());
            List<Map<String, Object>> cartItemsRaw = (List<Map<String, Object>>) requestBody.get(RequestConstants.CART_ITEMS);

            // Convert cartItemsRaw to List<OrderItem>
            List<OrderItem> cartItems = cartItemsRaw.stream().map(item -> {
                OrderItem orderItem = new OrderItem();
                orderItem.setProductId((Integer) item.get(RequestConstants.PRODUCT_ID));
                orderItem.setQuantity((Integer) item.get(RequestConstants.QUANTITY));
                BigDecimal pricePerUnit = new BigDecimal(item.get(RequestConstants.PRICE).toString());
                orderItem.setPricePerUnit(pricePerUnit);
                orderItem.setTotalPrice(pricePerUnit.multiply(BigDecimal.valueOf((Integer) item.get(RequestConstants.QUANTITY))));
                return orderItem;
            }).collect(Collectors.toList());


            // Call the payment service to create a Razorpay order
            String razorpayOrderId = paymentService.createOrder(user.getUserId(), totalAmount, cartItems);

            return ResponseEntity.ok(Map.of(
                    ResponseConstants.ORDER_ID, razorpayOrderId,
                    ResponseConstants.KEY_ID, paymentService.getRazorpayKeyId(),
                    ResponseConstants.AMOUNT, totalAmount.multiply(BigDecimal.valueOf(ApplicationConstants.PAISA_PER_RUPEE)).intValueExact(),
                    ResponseConstants.CURRENCY, ApplicationConstants.CURRENCY_INR));
        } catch (RazorpayException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(ResponseConstants.ERROR, MessageConstants.RAZORPAY_ORDER_ERROR + ": " + e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(ResponseConstants.ERROR, MessageConstants.INVALID_REQUEST + ": " + e.getMessage()));
        }
    }

    /**
     * Verify Razorpay Payment
     * @param requestBody Map containing Razorpay payment details
     * @param request HttpServletRequest for authenticated user
     * @return ResponseEntity with success or failure message
     */
    @PostMapping(ApiConstants.PAYMENT_VERIFY)
    public ResponseEntity<String> verifyPayment(@RequestBody Map<String, Object> requestBody, HttpServletRequest request) {
        try {
            // Fetch authenticated user
            User user = (User) request.getAttribute(RequestConstants.AUTHENTICATED_USER);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(MessageConstants.USER_NOT_AUTHENTICATED);
            }
            int userId=user.getUserId();
            // Extract Razorpay payment details from the request body
            String razorpayOrderId = (String) requestBody.get(RequestConstants.RAZORPAY_ORDER_ID);
            String razorpayPaymentId = (String) requestBody.get(RequestConstants.RAZORPAY_PAYMENT_ID);
            String razorpaySignature = (String) requestBody.get(RequestConstants.RAZORPAY_SIGNATURE);

            // Call the payment service to verify the payment
            boolean isVerified = paymentService.verifyPayment(razorpayOrderId, razorpayPaymentId, razorpaySignature,userId);

            if (isVerified) {
                return ResponseEntity.ok(MessageConstants.PAYMENT_VERIFIED_SUCCESSFULLY);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(MessageConstants.PAYMENT_VERIFICATION_FAILED);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(MessageConstants.PAYMENT_ERROR + ": " + e.getMessage());
        }
    }
}
