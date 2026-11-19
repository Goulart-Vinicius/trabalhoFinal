package com.backend.trabalhofinal.repository;

import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Service;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Repositório de Serviços agrícolas.
 * Utiliza @EntityGraph para eliminação do problema N+1 consultas (Tópico 16 - Escalabilidade & Performance).
 */
@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    @EntityGraph(attributePaths = {"contractor", "worker", "tools"})
    @Query("SELECT s FROM Service s WHERE s.id = :id")
    Optional<Service> findDetailById(@Param("id") Long id);

    @EntityGraph(attributePaths = {"contractor", "tools"})
    Page<Service> findByStatus(ServiceStatus status, Pageable pageable);

    @EntityGraph(attributePaths = {"contractor", "tools"})
    Page<Service> findByContractor(Contractor contractor, Pageable pageable);

    @EntityGraph(attributePaths = {"contractor", "tools"})
    Page<Service> findByWorker(Worker worker, Pageable pageable);

    @EntityGraph(attributePaths = {"contractor", "tools"})
    @Query("SELECT s FROM Service s WHERE " +
           "(:status IS NULL OR s.status = :status) AND " +
           "(:cropType IS NULL OR LOWER(s.cropType) LIKE LOWER(CONCAT('%', :cropType, '%'))) AND " +
           "(:minAmount IS NULL OR s.amount >= :minAmount) AND " +
           "(:maxAmount IS NULL OR s.amount <= :maxAmount)")
    Page<Service> findWithFilters(
        @Param("status") ServiceStatus status,
        @Param("cropType") String cropType,
        @Param("minAmount") BigDecimal minAmount,
        @Param("maxAmount") BigDecimal maxAmount,
        Pageable pageable
    );

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Service s SET s.status = :newStatus, s.worker = :worker " +
           "WHERE s.id = :serviceId AND s.status = :currentStatus")
    int updateStatusAtomically(
        @Param("serviceId") Long serviceId,
        @Param("currentStatus") ServiceStatus currentStatus,
        @Param("newStatus") ServiceStatus newStatus,
        @Param("worker") Worker worker
    );
}
