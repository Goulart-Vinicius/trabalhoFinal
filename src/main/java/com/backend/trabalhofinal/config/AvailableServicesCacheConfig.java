package com.backend.trabalhofinal.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * Cache local para GET /api/v1/services/available.
 * O SimpleKey padrao do Spring considera filtros e Pageable.
 */
@Configuration
@EnableCaching
public class AvailableServicesCacheConfig {

    public static final String CACHE_NAME = "availableServices";

    @Bean
    public CacheManager cacheManager(
        @Value("${app.cache.available-services.ttl:PT60S}") Duration ttl
    ) {
        if (ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("O TTL do cache deve ser maior que zero.");
        }
        CaffeineCacheManager manager = new CaffeineCacheManager(CACHE_NAME);
        manager.setCaffeine(Caffeine.newBuilder()
            .maximumSize(1000)
            .expireAfterWrite(ttl)
            .recordStats());
        return manager;
    }
}
