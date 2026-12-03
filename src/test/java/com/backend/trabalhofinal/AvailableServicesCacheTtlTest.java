package com.backend.trabalhofinal;

import com.backend.trabalhofinal.config.AvailableServicesCacheConfig;
import com.backend.trabalhofinal.service.ServiceOrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = "app.cache.available-services.ttl=PT0.2S")
@ActiveProfiles("test")
class AvailableServicesCacheTtlTest {

    @Autowired private ServiceOrderService serviceOrderService;
    @Autowired private CacheManager cacheManager;

    @Test
    void expiresAfterConfiguredTtl() throws InterruptedException {
        CaffeineCache cache = (CaffeineCache) cacheManager.getCache(AvailableServicesCacheConfig.CACHE_NAME);
        cache.clear();
        long misses = cache.getNativeCache().stats().missCount();
        var page = PageRequest.of(0, 10);

        serviceOrderService.findAvailable("Coffee", null, null, page); // miss
        serviceOrderService.findAvailable("Coffee", null, null, page); // hit
        assertEquals(misses + 1, cache.getNativeCache().stats().missCount());

        Thread.sleep(350); // TTL de 200 ms configurado acima
        serviceOrderService.findAvailable("Coffee", null, null, page); // miss apos expiracao
        assertEquals(misses + 2, cache.getNativeCache().stats().missCount());
    }
}
