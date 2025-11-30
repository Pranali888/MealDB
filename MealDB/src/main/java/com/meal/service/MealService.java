package com.meal.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class MealService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE =  "https://www.themealdb.com/api/json/v1/1";

    @Cacheable(value = "categories")
    public Map<String, Object> getCategories(){
        String url = BASE + "/categories.php";
        ResponseEntity<Map> resp = restTemplate.getForEntity(url, Map.class);
        return resp.getBody();
    }

    @Cacheable(value = "mealsByCategory", key = "#category")
    public Map<String, Object> getMealsByCategory(String category){
        String url = BASE + "/filter.php?c=" + encode(category);
        ResponseEntity<Map> resp = restTemplate.getForEntity(url, Map.class);
        return resp.getBody();
    }

    @Cacheable(value = "search", key = "#name")
    public Map<String, Object> searchMealsByName(String name) {
        String url = BASE + "/search.php?s=" + encode(name);
        ResponseEntity<Map> resp = restTemplate.getForEntity(url, Map.class);
        return resp.getBody();
    }

    @Cacheable(value = "random")
    public Map<String, Object> getRandomMeal() {
        String url = BASE + "/random.php";
        ResponseEntity<Map> resp = restTemplate.getForEntity(url, Map.class);
        return resp.getBody();
    }

    @Cacheable(value = "mealById", key = "#id")
    public Map<String, Object> getMealById(String id) {
        String url = BASE + "/lookup.php?i=" + encode(id);
        ResponseEntity<Map> resp = restTemplate.getForEntity(url, Map.class);
        return resp.getBody();
    }

    private String encode(String s){
        return s == null ? "" : s.replace(" ", "%20");
    }
}
