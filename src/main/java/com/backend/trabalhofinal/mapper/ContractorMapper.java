package com.backend.trabalhofinal.mapper;

import com.backend.trabalhofinal.dto.contractor.ContractorRegisterDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorResponseDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorSummaryDTO;
import com.backend.trabalhofinal.model.Contractor;
import org.springframework.stereotype.Component;

@Component
public class ContractorMapper {

    public Contractor toEntity(ContractorRegisterDTO dto, String encodedPassword) {
        return Contractor.builder()
            .name(dto.name())
            .email(dto.email())
            .password(encodedPassword)
            .taxId(dto.taxId())
            .phone(dto.phone())
            .propertyName(dto.propertyName())
            .location(dto.location())
            .rating(5.0)
            .build();
    }

    public ContractorResponseDTO toResponseDto(Contractor contractor) {
        return new ContractorResponseDTO(
            contractor.getId(),
            contractor.getName(),
            contractor.getEmail(),
            contractor.getPhone(),
            contractor.getPropertyName(),
            contractor.getLocation(),
            contractor.getRating(),
            contractor.getCreatedAt()
        );
    }

    public ContractorSummaryDTO toSummaryDto(Contractor contractor) {
        return new ContractorSummaryDTO(
            contractor.getId(),
            contractor.getName(),
            contractor.getLocation(),
            contractor.getRating()
        );
    }
}
