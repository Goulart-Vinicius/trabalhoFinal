package com.backend.trabalhofinal.dto.contractor;

import java.time.LocalDateTime;

public record ContractorResponseDTO(
    Long id,
    String name,
    String email,
    String phone,
    String propertyName,
    String location,
    Double rating,
    LocalDateTime createdAt
) {}
