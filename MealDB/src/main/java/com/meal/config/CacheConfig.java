package com.meal.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;

import java.util.concurrent.TimeUnit;

public class CacheConfig {

    @Bean
    public Caffeine<Object, Object> CaffeineConfig(){
        return Caffeine.newBuilder()
                .expireAfterWrite(5, TimeUnit.MINUTES)
                .maximumSize(200);
    }

    @Bean
    public CacheManager cacheManager(Caffeine<Object, Object> caffeine){
        CaffeineCacheManager cacheManager = new CaffeineCacheManager("meals","categories","random","mealById","mealsByCategory","search");
        cacheManager.setCaffeine(caffeine);
        return cacheManager;
    }

}
