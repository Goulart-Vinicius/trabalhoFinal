package com.backend.trabalhofinal.dto.service;

import com.backend.trabalhofinal.dto.contractor.ContractorSummaryDTO;
import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.dto.worker.WorkerSummaryDTO;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import com.backend.trabalhofinal.model.enums.ServiceType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

public record ServiceResponseDTO(
    Long id,
    String title,
    String description,
    String cropType,
    ServiceType serviceType,
    BigDecimal amount,
    LocalDate startDate,
    LocalDate endDate,
    ServiceStatus status,
    Integer version,
    ContractorSummaryDTO contractor,
    WorkerSummaryDTO worker,
    Set<ToolDTO> tools,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
