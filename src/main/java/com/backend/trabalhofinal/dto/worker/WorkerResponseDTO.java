package com.backend.trabalhofinal.dto.worker;

import com.backend.trabalhofinal.dto.tool.ToolDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

public record WorkerResponseDTO(
    Long id,
    String name,
    String email,
    String phone,
    String specialties,
    BigDecimal dailyRate,
    Boolean available,
    Double rating,
    Set<ToolDTO> tools,
    LocalDateTime createdAt
) {}
