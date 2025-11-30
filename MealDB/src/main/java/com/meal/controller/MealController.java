package com.meal.controller;

import com.meal.service.MealService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/meals")
@CrossOrigin(origins = "http://localhost:5417")
public class MealController {

    private final MealService mealService;

    public MealController(MealService mealService) {
        this.mealService = mealService;
    }

    // GET /api/meals/categories
    @GetMapping("/categories")
    public ResponseEntity<Map<String, Object>> getCategories() {
        return ResponseEntity.ok(mealService.getCategories());
    }

    // GET /api/meals/category/{name}
    @GetMapping("/category/{name}")
    public ResponseEntity<Map<String, Object>> getMealsByCategory(@PathVariable String name) {
        return ResponseEntity.ok(mealService.getMealsByCategory(name));
    }

    // GET /api/meals/search?name=chicken
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> search(@RequestParam String name) {
        return ResponseEntity.ok(mealService.searchMealsByName(name));
    }

    // GET /api/meals/random
    @GetMapping("/random")
    public ResponseEntity<Map<String, Object>> random() {
        return ResponseEntity.ok(mealService.getRandomMeal());
    }

    // GET /api/meals/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable String id) {
        return ResponseEntity.ok(mealService.getMealById(id));
    }
}