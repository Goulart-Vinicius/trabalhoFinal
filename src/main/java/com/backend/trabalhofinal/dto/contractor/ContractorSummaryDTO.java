package com.backend.trabalhofinal.dto.contractor;

public record ContractorSummaryDTO(
    Long id,
    String name,
    String location,
    Double rating
) {}
