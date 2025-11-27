package com.fooddelivery.repository;

import com.fooddelivery.entity.OrderItem;
import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    List<OrderItem> findByOrder(Order order);
    
    List<OrderItem> findByFood(Food food);
    
    @Query("SELECT oi FROM OrderItem oi WHERE oi.order = :order ORDER BY oi.createdAt")
    List<OrderItem> findByOrderOrderByCreatedAt(@Param("order") Order order);
    
    @Query("SELECT oi.food, SUM(oi.quantity) as totalQuantity FROM OrderItem oi GROUP BY oi.food ORDER BY totalQuantity DESC")
    List<Object[]> findMostOrderedFoods();
    
    @Query("SELECT oi.food, SUM(oi.quantity) as totalQuantity FROM OrderItem oi WHERE oi.order.createdAt >= :since GROUP BY oi.food ORDER BY totalQuantity DESC")
    List<Object[]> findMostOrderedFoodsSince(@Param("since") java.time.LocalDateTime since);
}
