package com.fooddelivery.service;

import com.fooddelivery.entity.Food;
import com.fooddelivery.entity.Category;
import com.fooddelivery.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class FoodService {
    
    @Autowired
    private FoodRepository foodRepository;
    
    public Food createFood(Food food) {
        return foodRepository.save(food);
    }
    
    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }
    
    public List<Food> getAvailableFoods() {
        return foodRepository.findByIsAvailable(true);
    }
    
    public List<Food> getFoodsByCategory(Category category) {
        return foodRepository.findByCategoryAndIsAvailable(category, true);
    }
    
    public List<Food> getFoodsByCategoryName(String categoryName) {
        return foodRepository.findByCategoryNameAndAvailable(categoryName);
    }
    
    public List<Food> getTopRatedFoods() {
        return foodRepository.findAllAvailableOrderByRating();
    }
    
    public List<Food> getFoodsByPriceRange(Double minPrice, Double maxPrice) {
        return foodRepository.findByPriceRange(minPrice, maxPrice);
    }
    
    public Optional<Food> findById(Long id) {
        return foodRepository.findById(id);
    }
    
    public Food updateFood(Food food) {
        return foodRepository.save(food);
    }
    
    public void deleteFood(Long id) {
        foodRepository.deleteById(id);
    }
    
    public List<Food> searchFoodsByName(String name) {
        return foodRepository.findByNameContaining(name);
    }
    
    public Food toggleFoodAvailability(Long id) {
        Optional<Food> foodOpt = foodRepository.findById(id);
        if (foodOpt.isPresent()) {
            Food food = foodOpt.get();
            food.setIsAvailable(!food.getIsAvailable());
            return foodRepository.save(food);
        }
        throw new RuntimeException("Food not found with id: " + id);
    }
    
    public Food updateFoodPrice(Long id, BigDecimal newPrice) {
        Optional<Food> foodOpt = foodRepository.findById(id);
        if (foodOpt.isPresent()) {
            Food food = foodOpt.get();
            food.setPrice(newPrice);
            return foodRepository.save(food);
        }
        throw new RuntimeException("Food not found with id: " + id);
    }
    
    public Long countFoodsByCategory(Category category) {
        return foodRepository.countByCategory(category);
    }
}
