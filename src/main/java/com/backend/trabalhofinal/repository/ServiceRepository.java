package com.backend.trabalhofinal.repository;

import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Service;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    Page<Service> findByStatus(ServiceStatus status, Pageable pageable);

    Page<Service> findByContractor(Contractor contractor, Pageable pageable);

    Page<Service> findByWorker(Worker worker, Pageable pageable);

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

    @Modifying
    @Query("UPDATE Service s SET s.status = :newStatus, s.worker = :worker " +
           "WHERE s.id = :serviceId AND s.status = :currentStatus")
    int updateStatusAtomically(
        @Param("serviceId") Long serviceId,
        @Param("currentStatus") ServiceStatus currentStatus,
        @Param("newStatus") ServiceStatus newStatus,
        @Param("worker") Worker worker
    );
}
