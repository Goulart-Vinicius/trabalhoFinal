package com.backend.trabalhofinal.repository;

import com.backend.trabalhofinal.model.Worker;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WorkerRepository extends JpaRepository<Worker, Long> {

    Optional<Worker> findByEmail(String email);

    @EntityGraph(attributePaths = {"tools"})
    Optional<Worker> findWithToolsById(Long id);

    @EntityGraph(attributePaths = {"tools"})
    Optional<Worker> findWithToolsByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByTaxId(String taxId);

    Page<Worker> findByAvailableTrue(Pageable pageable);
}
