package com.fooddelivery.controller;

import com.fooddelivery.entity.Food;
import com.fooddelivery.entity.Category;
import com.fooddelivery.service.FoodService;
import com.fooddelivery.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/foods")
@CrossOrigin(origins = "*")
public class FoodController {
    
    @Autowired
    private FoodService foodService;
    
    @Autowired
    private CategoryService categoryService;
    
    @GetMapping
    public ResponseEntity<List<Food>> getAllFoods() {
        List<Food> foods = foodService.getAvailableFoods();
        return ResponseEntity.ok(foods);
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<Food>> getAllFoodsIncludingUnavailable() {
        List<Food> foods = foodService.getAllFoods();
        return ResponseEntity.ok(foods);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Food> getFoodById(@PathVariable Long id) {
        Optional<Food> food = foodService.findById(id);
        return food.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Food>> getFoodsByCategory(@PathVariable String categoryName) {
        List<Food> foods = foodService.getFoodsByCategoryName(categoryName);
        return ResponseEntity.ok(foods);
    }
    
    @GetMapping("/category-id/{categoryId}")
    public ResponseEntity<List<Food>> getFoodsByCategoryId(@PathVariable Long categoryId) {
        Optional<Category> category = categoryService.findById(categoryId);
        if (category.isPresent()) {
            List<Food> foods = foodService.getFoodsByCategory(category.get());
            return ResponseEntity.ok(foods);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Food>> searchFoods(@RequestParam String name) {
        List<Food> foods = foodService.searchFoodsByName(name);
        return ResponseEntity.ok(foods);
    }
    
    @GetMapping("/top-rated")
    public ResponseEntity<List<Food>> getTopRatedFoods() {
        List<Food> foods = foodService.getTopRatedFoods();
        return ResponseEntity.ok(foods);
    }
    
    @GetMapping("/price-range")
    public ResponseEntity<List<Food>> getFoodsByPriceRange(
            @RequestParam Double minPrice, 
            @RequestParam Double maxPrice) {
        List<Food> foods = foodService.getFoodsByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(foods);
    }
    
    @PostMapping
    public ResponseEntity<Food> createFood(@RequestBody Food food) {
        Food createdFood = foodService.createFood(food);
        return ResponseEntity.ok(createdFood);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Food> updateFood(@PathVariable Long id, @RequestBody Food food) {
        Optional<Food> existingFood = foodService.findById(id);
        if (existingFood.isPresent()) {
            food.setId(id);
            Food updatedFood = foodService.updateFood(food);
            return ResponseEntity.ok(updatedFood);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFood(@PathVariable Long id) {
        Optional<Food> food = foodService.findById(id);
        if (food.isPresent()) {
            foodService.deleteFood(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<Food> toggleFoodAvailability(@PathVariable Long id) {
        try {
            Food food = foodService.toggleFoodAvailability(id);
            return ResponseEntity.ok(food);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PatchMapping("/{id}/price")
    public ResponseEntity<Food> updateFoodPrice(@PathVariable Long id, @RequestParam BigDecimal newPrice) {
        try {
            Food food = foodService.updateFoodPrice(id, newPrice);
            return ResponseEntity.ok(food);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
