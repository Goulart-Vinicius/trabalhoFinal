package com.backend.trabalhofinal.repository;

import com.backend.trabalhofinal.model.Contractor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContractorRepository extends JpaRepository<Contractor, Long> {

    Optional<Contractor> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByTaxId(String taxId);
}
