package com.backend.trabalhofinal;

import com.backend.trabalhofinal.config.AvailableServicesCacheConfig;
import com.backend.trabalhofinal.dto.service.ServiceCreateDTO;
import com.backend.trabalhofinal.dto.service.ServiceResponseDTO;
import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.model.enums.ServiceType;
import com.backend.trabalhofinal.model.enums.ToolOrigin;
import com.backend.trabalhofinal.repository.ContractorRepository;
import com.backend.trabalhofinal.repository.ToolRepository;
import com.backend.trabalhofinal.repository.WorkerRepository;
import com.backend.trabalhofinal.service.ServiceOrderService;
import com.github.benmanes.caffeine.cache.stats.CacheStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class AvailableServicesCacheIntegrationTest {

    @Autowired private ServiceOrderService serviceOrderService;
    @Autowired private CacheManager cacheManager;
    @Autowired private ContractorRepository contractorRepository;
    @Autowired private WorkerRepository workerRepository;
    @Autowired private ToolRepository toolRepository;

    private final PageRequest page = PageRequest.of(0, 10, Sort.by("id").descending());

    @BeforeEach
    void clearCache() {
        cacheManager.getCache(AvailableServicesCacheConfig.CACHE_NAME).clear();
    }

    private CaffeineCache caffeineCache() {
        return (CaffeineCache) cacheManager.getCache(AvailableServicesCacheConfig.CACHE_NAME);
    }

    private ServiceResponseDTO createService(String crop) {
        Contractor contractor = contractorRepository.findAll().get(0);
        Tool providedTool = toolRepository.findAll().stream()
            .filter(tool -> tool.getDefaultOrigin() == ToolOrigin.PROVIDED_BY_CONTRACTOR)
            .findFirst().orElseThrow();

        return serviceOrderService.createService(new ServiceCreateDTO(
            "Teste de cache agricola",
            "Servico de teste para validar cache e invalidacao.",
            crop,
            ServiceType.HARVEST,
            new BigDecimal("250.00"),
            LocalDate.now().plusDays(2),
            LocalDate.now().plusDays(4),
            Set.of(providedTool.getId())
        ), contractor.getId());
    }

    @Test
    void secondIdenticalQueryIsCacheHitAndFiltersUseDifferentKeys() {
        CacheStats initial = caffeineCache().getNativeCache().stats();

        serviceOrderService.findAvailable("Coffee", null, null, page);
        CacheStats afterFirst = caffeineCache().getNativeCache().stats();
        assertEquals(initial.missCount() + 1, afterFirst.missCount());

        serviceOrderService.findAvailable("Coffee", null, null, page);
        CacheStats afterSecond = caffeineCache().getNativeCache().stats();
        assertEquals(afterFirst.hitCount() + 1, afterSecond.hitCount());
        assertEquals(afterFirst.missCount(), afterSecond.missCount());

        serviceOrderService.findAvailable("Soy", null, null, page);
        serviceOrderService.findAvailable("Coffee", new BigDecimal("900"), null, page);
        serviceOrderService.findAvailable("Coffee", null, null, PageRequest.of(1, 10, Sort.by("id").descending()));
        serviceOrderService.findAvailable("Coffee", null, null, PageRequest.of(0, 10, Sort.by("amount").ascending()));

        CacheStats afterOtherKeys = caffeineCache().getNativeCache().stats();
        assertEquals(afterSecond.missCount() + 4, afterOtherKeys.missCount());
    }

    @Test
    void creatingServiceInvalidatesCachedResults() {
        String crop = "Cache-" + UUID.randomUUID();
        serviceOrderService.findAvailable(crop, null, null, page);
        assertEquals(1, caffeineCache().getNativeCache().estimatedSize());

        ServiceResponseDTO created = createService(crop);

        assertEquals(0, caffeineCache().getNativeCache().estimatedSize());
        assertTrue(serviceOrderService.findAvailable(crop, null, null, page)
            .stream().anyMatch(s -> s.id().equals(created.id())));
    }

    @Test
    void acceptingServiceInvalidatesCachedResults() {
        String crop = "Cache-" + UUID.randomUUID();
        ServiceResponseDTO created = createService(crop);
        serviceOrderService.findAvailable(crop, null, null, page);

        Worker worker = workerRepository.findAll().get(0);
        serviceOrderService.acceptService(created.id(), worker.getId());

        assertEquals(0, caffeineCache().getNativeCache().estimatedSize());
        assertFalse(serviceOrderService.findAvailable(crop, null, null, page)
            .stream().anyMatch(s -> s.id().equals(created.id())));
    }

    @Test
    void cancellingServiceInvalidatesCachedResults() {
        String crop = "Cache-" + UUID.randomUUID();
        ServiceResponseDTO created = createService(crop);
        serviceOrderService.findAvailable(crop, null, null, page);

        Contractor contractor = contractorRepository.findAll().get(0);
        serviceOrderService.cancelService(created.id(), contractor.getId(), "ROLE_CONTRACTOR");

        assertEquals(0, caffeineCache().getNativeCache().estimatedSize());
        assertFalse(serviceOrderService.findAvailable(crop, null, null, page)
            .stream().anyMatch(s -> s.id().equals(created.id())));
    }
}
