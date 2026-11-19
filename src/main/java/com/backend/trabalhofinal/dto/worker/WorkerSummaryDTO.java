package com.backend.trabalhofinal.dto.worker;

import java.math.BigDecimal;

public record WorkerSummaryDTO(
    Long id,
    String name,
    String phone,
    String specialties,
    BigDecimal dailyRate,
    Double rating
) {}
