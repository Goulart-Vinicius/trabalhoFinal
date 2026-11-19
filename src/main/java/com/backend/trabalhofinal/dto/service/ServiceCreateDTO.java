package com.backend.trabalhofinal.dto.service;

import com.backend.trabalhofinal.model.enums.ServiceType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public record ServiceCreateDTO(
    @NotBlank(message = "O título do serviço é obrigatório.")
    @Size(min = 5, max = 100, message = "O título deve ter entre 5 e 100 caracteres.")
    String title,

    @NotBlank(message = "A descrição do serviço é obrigatória.")
    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres.")
    String description,

    @NotBlank(message = "A cultura agrícola é obrigatória.")
    String cropType,

    @NotNull(message = "O tipo de serviço é obrigatório.")
    ServiceType serviceType,

    @NotNull(message = "O valor do serviço é obrigatório.")
    @Positive(message = "O valor proposto deve ser maior que zero.")
    BigDecimal amount,

    @NotNull(message = "A data de início é obrigatória.")
    @FutureOrPresent(message = "A data de início deve ser hoje ou uma data futura.")
    LocalDate startDate,

    @NotNull(message = "A data de término é obrigatória.")
    LocalDate endDate,

    @NotEmpty(message = "Ao menos uma ferramenta necessária deve ser informada.")
    Set<Long> toolIds
) {}
