package com.fooddelivery.controller;

import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.OrderStatus;
import com.fooddelivery.entity.PaymentStatus;
import com.fooddelivery.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest request, Authentication authentication) {
        try {
            String email = authentication.getName();
            // Get user ID from authentication (you might need to modify this based on your implementation)
            Long userId = getUserIdFromAuthentication(authentication);
            
            Order order = orderService.createOrder(
                userId,
                request.getOrderItems(),
                request.getDeliveryAddress(),
                request.getDeliveryPhone(),
                request.getSpecialInstructions(),
                request.getPaymentMethod()
            );
            
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/my-orders")
    public ResponseEntity<List<Order>> getMyOrders(Authentication authentication) {
        try {
            Long userId = getUserIdFromAuthentication(authentication);
            List<Order> orders = orderService.getOrdersByUser(userId);
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Optional<Order> order = orderService.findById(id);
        return order.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/order-number/{orderNumber}")
    public ResponseEntity<Order> getOrderByOrderNumber(@PathVariable String orderNumber) {
        Optional<Order> order = orderService.findByOrderNumber(orderNumber);
        return order.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/admin/all")
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }
    
    @GetMapping("/admin/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByStatus(@PathVariable OrderStatus status) {
        List<Order> orders = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(orders);
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        try {
            Order order = orderService.updateOrderStatus(id, status);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PatchMapping("/{id}/payment-status")
    public ResponseEntity<Order> updatePaymentStatus(@PathVariable Long id, @RequestParam PaymentStatus paymentStatus) {
        try {
            Order order = orderService.updatePaymentStatus(id, paymentStatus);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/admin/analytics/most-ordered")
    public ResponseEntity<List<Object[]>> getMostOrderedFoods() {
        List<Object[]> mostOrdered = orderService.getMostOrderedFoods();
        return ResponseEntity.ok(mostOrdered);
    }
    
    @GetMapping("/admin/analytics/most-ordered-since")
    public ResponseEntity<List<Object[]>> getMostOrderedFoodsSince(@RequestParam LocalDateTime since) {
        List<Object[]> mostOrdered = orderService.getMostOrderedFoodsSince(since);
        return ResponseEntity.ok(mostOrdered);
    }
    
    // Helper method to get user ID from authentication
    private Long getUserIdFromAuthentication(Authentication authentication) {
        // Resolve user id via principal's username (email) from the database
        String email = authentication.getName();
        return com.fooddelivery.util.SecurityUtils.getUserIdByEmail(email);
    }
    
    // Request DTOs
    public static class CreateOrderRequest {
        private java.util.List<OrderService.OrderItemRequest> orderItems;
        private String deliveryAddress;
        private String deliveryPhone;
        private String specialInstructions;
        private com.fooddelivery.entity.PaymentMethod paymentMethod;
        
        // Constructors
        public CreateOrderRequest() {}
        
        // Getters and Setters
        public java.util.List<OrderService.OrderItemRequest> getOrderItems() {
            return orderItems;
        }
        
        public void setOrderItems(java.util.List<OrderService.OrderItemRequest> orderItems) {
            this.orderItems = orderItems;
        }
        
        public String getDeliveryAddress() {
            return deliveryAddress;
        }
        
        public void setDeliveryAddress(String deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
        }
        
        public String getDeliveryPhone() {
            return deliveryPhone;
        }
        
        public void setDeliveryPhone(String deliveryPhone) {
            this.deliveryPhone = deliveryPhone;
        }
        
        public String getSpecialInstructions() {
            return specialInstructions;
        }
        
        public void setSpecialInstructions(String specialInstructions) {
            this.specialInstructions = specialInstructions;
        }
        
        public com.fooddelivery.entity.PaymentMethod getPaymentMethod() {
            return paymentMethod;
        }
        
        public void setPaymentMethod(com.fooddelivery.entity.PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
        }
    }
}
