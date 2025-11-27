package com.fooddelivery.config;

import com.fooddelivery.entity.*;
import com.fooddelivery.service.AuthService;
import com.fooddelivery.service.CategoryService;
import com.fooddelivery.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private AuthService authService;
    
    @Autowired
    private CategoryService categoryService;
    
    @Autowired
    private FoodService foodService;
    
    @Override
    public void run(String... args) throws Exception {
        initializeAdminUser();
        initializeCategories();
        initializeFoods();
    }
    
    private void initializeAdminUser() {
        authService.initializeAdminUser();
    }
    
    private void initializeCategories() {
        List<Category> categories = Arrays.asList(
            new Category("Salad", "Fresh and healthy salads"),
            new Category("Rolls", "Delicious rolls and wraps"),
            new Category("Deserts", "Sweet desserts and treats"),
            new Category("Sandwich", "Tasty sandwiches"),
            new Category("Cake", "Beautiful cakes"),
            new Category("Pure Veg", "Pure vegetarian dishes"),
            new Category("Pasta", "Italian pasta dishes"),
            new Category("Noodles", "Asian noodle dishes")
        );
        
        for (Category category : categories) {
            if (!categoryService.existsByName(category.getName())) {
                categoryService.createCategory(category);
            }
        }
    }
    
    private void initializeFoods() {
        // Get categories
        Category salad = categoryService.findByName("Salad").orElse(null);
        Category rolls = categoryService.findByName("Rolls").orElse(null);
        Category deserts = categoryService.findByName("Deserts").orElse(null);
        Category sandwich = categoryService.findByName("Sandwich").orElse(null);
        Category cake = categoryService.findByName("Cake").orElse(null);
        Category pureVeg = categoryService.findByName("Pure Veg").orElse(null);
        Category pasta = categoryService.findByName("Pasta").orElse(null);
        Category noodles = categoryService.findByName("Noodles").orElse(null);
        
        List<Food> foods = Arrays.asList(
            // Salads
            new Food("Greek salad", "Fresh Greek salad with olives and feta", new BigDecimal("12.00"), salad),
            new Food("Veg salad", "Mixed vegetable salad", new BigDecimal("18.00"), salad),
            new Food("Clover Salad", "Fresh clover salad", new BigDecimal("16.00"), salad),
            new Food("Chicken Salad", "Grilled chicken salad", new BigDecimal("24.00"), salad),
            
            // Rolls
            new Food("Lasagna Rolls", "Delicious lasagna rolls", new BigDecimal("14.00"), rolls),
            new Food("Peri Peri Rolls", "Spicy peri peri rolls", new BigDecimal("12.00"), rolls),
            new Food("Chicken Rolls", "Tender chicken rolls", new BigDecimal("20.00"), rolls),
            new Food("Veg Rolls", "Vegetarian rolls", new BigDecimal("15.00"), rolls),
            
            // Desserts
            new Food("Ripple Ice Cream", "Creamy ripple ice cream", new BigDecimal("14.00"), deserts),
            new Food("Fruit Ice Cream", "Fresh fruit ice cream", new BigDecimal("22.00"), deserts),
            new Food("Jar Ice Cream", "Ice cream in a jar", new BigDecimal("10.00"), deserts),
            new Food("Vanilla Ice Cream", "Classic vanilla ice cream", new BigDecimal("12.00"), deserts),
            
            // Sandwiches
            new Food("Chicken Sandwich", "Grilled chicken sandwich", new BigDecimal("12.00"), sandwich),
            new Food("Vegan Sandwich", "Plant-based vegan sandwich", new BigDecimal("18.00"), sandwich),
            new Food("Grilled Sandwich", "Perfectly grilled sandwich", new BigDecimal("16.00"), sandwich),
            new Food("Bread Sandwich", "Traditional bread sandwich", new BigDecimal("24.00"), sandwich),
            
            // Cakes
            new Food("Cup Cake", "Delicious cupcake", new BigDecimal("14.00"), cake),
            new Food("Vegan Cake", "Plant-based vegan cake", new BigDecimal("12.00"), cake),
            new Food("Butterscotch Cake", "Rich butterscotch cake", new BigDecimal("20.00"), cake),
            new Food("Sliced Cake", "Fresh sliced cake", new BigDecimal("15.00"), cake),
            
            // Pure Veg
            new Food("Garlic Mushroom", "Garlic flavored mushrooms", new BigDecimal("14.00"), pureVeg),
            new Food("Fried Cauliflower", "Crispy fried cauliflower", new BigDecimal("22.00"), pureVeg),
            new Food("Mix Veg Pulao", "Mixed vegetable pulao", new BigDecimal("10.00"), pureVeg),
            new Food("Rice Zucchini", "Rice with zucchini", new BigDecimal("12.00"), pureVeg),
            
            // Pasta
            new Food("Cheese Pasta", "Creamy cheese pasta", new BigDecimal("12.00"), pasta),
            new Food("Tomato Pasta", "Fresh tomato pasta", new BigDecimal("18.00"), pasta),
            new Food("Creamy Pasta", "Rich creamy pasta", new BigDecimal("16.00"), pasta),
            new Food("Chicken Pasta", "Chicken pasta", new BigDecimal("24.00"), pasta),
            
            // Noodles
            new Food("Butter Noodles", "Buttery noodles", new BigDecimal("14.00"), noodles),
            new Food("Veg Noodles", "Vegetable noodles", new BigDecimal("12.00"), noodles),
            new Food("Somen Noodles", "Japanese somen noodles", new BigDecimal("20.00"), noodles),
            new Food("Cooked Noodles", "Perfectly cooked noodles", new BigDecimal("15.00"), noodles)
        );
        
        for (Food food : foods) {
            foodService.createFood(food);
        }
    }
}
