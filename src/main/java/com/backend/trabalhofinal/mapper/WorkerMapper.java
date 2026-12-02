package com.backend.trabalhofinal.mapper;

import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.dto.worker.WorkerRegisterDTO;
import com.backend.trabalhofinal.dto.worker.WorkerResponseDTO;
import com.backend.trabalhofinal.dto.worker.WorkerSummaryDTO;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class WorkerMapper {

    private final ToolMapper toolMapper;

    public Worker toEntity(WorkerRegisterDTO dto, String encodedPassword, Set<Tool> tools) {
        return Worker.builder()
            .name(dto.name())
            .email(dto.email())
            .password(encodedPassword)
            .taxId(dto.taxId())
            .phone(dto.phone())
            .specialties(dto.specialties())
            .dailyRate(dto.dailyRate())
            .available(true)
            .rating(5.0)
            .tools(tools)
            .build();
    }

    public WorkerResponseDTO toResponseDto(Worker worker) {
        Set<ToolDTO> toolDTOs = worker.getTools().stream()
            .map(toolMapper::toDto)
            .collect(Collectors.toSet());

        return new WorkerResponseDTO(
            worker.getId(),
            worker.getName(),
            worker.getEmail(),
            worker.getPhone(),
            worker.getSpecialties(),
            worker.getDailyRate(),
            worker.getAvailable(),
            worker.getRating(),
            toolDTOs,
            worker.getCreatedAt()
        );
    }

    public WorkerSummaryDTO toSummaryDto(Worker worker) {
        return new WorkerSummaryDTO(
            worker.getId(),
            worker.getName(),
            worker.getPhone(),
            worker.getSpecialties(),
            worker.getDailyRate(),
            worker.getRating()
        );
    }
}
