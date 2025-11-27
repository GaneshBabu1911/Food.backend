package com.fooddelivery.repository;

import com.fooddelivery.entity.Food;
import com.fooddelivery.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FoodRepository extends JpaRepository<Food, Long> {
    
    List<Food> findByCategory(Category category);
    
    List<Food> findByCategoryAndIsAvailable(Category category, Boolean isAvailable);
    
    List<Food> findByIsAvailable(Boolean isAvailable);
    
    @Query("SELECT f FROM Food f WHERE f.name LIKE %:name%")
    List<Food> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT f FROM Food f WHERE f.category.name = :categoryName AND f.isAvailable = true")
    List<Food> findByCategoryNameAndAvailable(@Param("categoryName") String categoryName);
    
    @Query("SELECT f FROM Food f WHERE f.isAvailable = true ORDER BY f.rating DESC")
    List<Food> findAllAvailableOrderByRating();
    
    @Query("SELECT f FROM Food f WHERE f.price BETWEEN :minPrice AND :maxPrice AND f.isAvailable = true")
    List<Food> findByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);
    
    @Query("SELECT COUNT(f) FROM Food f WHERE f.category = :category")
    Long countByCategory(@Param("category") Category category);
}
