package com.backend.trabalhofinal.dto.service;

import com.backend.trabalhofinal.model.enums.ServiceStatus;
import com.backend.trabalhofinal.model.enums.ServiceType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ServiceSummaryDTO(
    Long id,
    String title,
    String cropType,
    ServiceType serviceType,
    BigDecimal amount,
    LocalDate startDate,
    LocalDate endDate,
    ServiceStatus status,
    String contractorName,
    int requiredToolsCount
) {}
