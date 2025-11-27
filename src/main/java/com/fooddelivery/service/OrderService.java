package com.fooddelivery.service;

import com.fooddelivery.entity.*;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private FoodService foodService;
    
    @Value("${delivery.base-fee:2.0}")
    private Double baseDeliveryFee;
    
    @Value("${delivery.free-delivery-threshold:50.0}")
    private Double freeDeliveryThreshold;
    
    public Order createOrder(Long userId, List<OrderItemRequest> orderItems, String deliveryAddress, 
                           String deliveryPhone, String specialInstructions, PaymentMethod paymentMethod) {
        
        User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        Order order = new Order();
        order.setUser(user);
        order.setDeliveryAddress(deliveryAddress);
        order.setDeliveryPhone(deliveryPhone);
        order.setSpecialInstructions(specialInstructions);
        order.setPaymentMethod(paymentMethod);
        
        BigDecimal subtotal = BigDecimal.ZERO;
        
        // Create order items and calculate subtotal
        for (OrderItemRequest itemRequest : orderItems) {
            Food food = foodService.findById(itemRequest.getFoodId())
                    .orElseThrow(() -> new RuntimeException("Food not found with id: " + itemRequest.getFoodId()));
            
            if (!food.getIsAvailable()) {
                throw new RuntimeException("Food item " + food.getName() + " is not available");
            }
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setFood(food);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(food.getPrice());
            orderItem.setSpecialInstructions(itemRequest.getSpecialInstructions());
            
            subtotal = subtotal.add(orderItem.getTotalPrice());
        }
        
        order.setSubtotal(subtotal);
        
        // Calculate delivery fee
        BigDecimal deliveryFee = BigDecimal.ZERO;
        if (subtotal.doubleValue() < freeDeliveryThreshold) {
            deliveryFee = BigDecimal.valueOf(baseDeliveryFee);
        }
        order.setDeliveryFee(deliveryFee);
        
        // Calculate total amount
        BigDecimal totalAmount = subtotal.add(deliveryFee);
        order.setTotalAmount(totalAmount);
        
        // Set estimated delivery time (30 minutes from now)
        order.setEstimatedDeliveryTime(LocalDateTime.now().plusMinutes(30));
        
        Order savedOrder = orderRepository.save(order);
        
        // Save order items
        for (OrderItemRequest itemRequest : orderItems) {
            Food food = foodService.findById(itemRequest.getFoodId()).get();
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setFood(food);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(food.getPrice());
            orderItem.setSpecialInstructions(itemRequest.getSpecialInstructions());
            orderItemRepository.save(orderItem);
        }
        
        return savedOrder;
    }
    
    public List<Order> getOrdersByUser(Long userId) {
        User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return orderRepository.findByUserOrderByCreatedAtDesc(user);
    }
    
    public List<Order> getAllOrders() {
        return orderRepository.findAllOrderByCreatedAtDesc();
    }
    
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }
    
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }
    
    public Optional<Order> findByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
    
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        
        order.setStatus(newStatus);
        
        if (newStatus == OrderStatus.DELIVERED) {
            order.setDeliveredAt(LocalDateTime.now());
        }
        
        return orderRepository.save(order);
    }
    
    public Order updatePaymentStatus(Long orderId, PaymentStatus paymentStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        
        order.setPaymentStatus(paymentStatus);
        return orderRepository.save(order);
    }
    
    public List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return orderRepository.findByCreatedAtBetween(startDate, endDate);
    }
    
    public Long countOrdersByStatus(OrderStatus status) {
        return orderRepository.countByStatus(status);
    }
    
    public List<Object[]> getMostOrderedFoods() {
        return orderItemRepository.findMostOrderedFoods();
    }
    
    public List<Object[]> getMostOrderedFoodsSince(LocalDateTime since) {
        return orderItemRepository.findMostOrderedFoodsSince(since);
    }
    
    // Inner class for order item requests
    public static class OrderItemRequest {
        private Long foodId;
        private Integer quantity;
        private String specialInstructions;
        
        // Constructors
        public OrderItemRequest() {}
        
        public OrderItemRequest(Long foodId, Integer quantity, String specialInstructions) {
            this.foodId = foodId;
            this.quantity = quantity;
            this.specialInstructions = specialInstructions;
        }
        
        // Getters and Setters
        public Long getFoodId() {
            return foodId;
        }
        
        public void setFoodId(Long foodId) {
            this.foodId = foodId;
        }
        
        public Integer getQuantity() {
            return quantity;
        }
        
        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }
        
        public String getSpecialInstructions() {
            return specialInstructions;
        }
        
        public void setSpecialInstructions(String specialInstructions) {
            this.specialInstructions = specialInstructions;
        }
    }
}
