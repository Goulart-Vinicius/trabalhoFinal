package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.config.AvailableServicesCacheConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
 * So limpa o cache apos uma criacao, aceite ou cancelamento confirmado no banco.
 * Assim um rollback nao invalida entradas que continuam validas.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class AvailableServicesCacheInvalidator {

    private final CacheManager cacheManager;

    public void invalidateAfterCommit() {
        if (TransactionSynchronizationManager.isActualTransactionActive()
                && TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    clearAvailableServices();
                }
            });
        } else {
            // Para chamadas fora de uma transacao Spring.
            clearAvailableServices();
        }
    }

    private void clearAvailableServices() {
        Cache cache = cacheManager.getCache(AvailableServicesCacheConfig.CACHE_NAME);
        if (cache != null) {
            // Todas as combinacoes de filtros podem ser afetadas pelo servico alterado.
            cache.clear();
            log.info("CACHE INVALIDATE availableServices: entradas removidas apos commit");
        }
    }
}
