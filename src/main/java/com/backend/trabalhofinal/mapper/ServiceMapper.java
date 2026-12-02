package com.backend.trabalhofinal.mapper;

import com.backend.trabalhofinal.dto.contractor.ContractorSummaryDTO;
import com.backend.trabalhofinal.dto.service.ServiceCreateDTO;
import com.backend.trabalhofinal.dto.service.ServiceResponseDTO;
import com.backend.trabalhofinal.dto.service.ServiceSummaryDTO;
import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.dto.worker.WorkerSummaryDTO;
import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Service;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ServiceMapper {

    private final ContractorMapper contractorMapper;
    private final WorkerMapper workerMapper;
    private final ToolMapper toolMapper;

    public Service toEntity(ServiceCreateDTO dto, Contractor contractor, Set<Tool> tools) {
        return Service.builder()
            .title(dto.title())
            .description(dto.description())
            .cropType(dto.cropType())
            .serviceType(dto.serviceType())
            .amount(dto.amount())
            .startDate(dto.startDate())
            .endDate(dto.endDate())
            .status(ServiceStatus.PENDING)
            .contractor(contractor)
            .tools(tools)
            .build();
    }

    public ServiceResponseDTO toResponseDto(Service service) {
        ContractorSummaryDTO contractorDTO = contractorMapper.toSummaryDto(service.getContractor());
        WorkerSummaryDTO workerDTO = service.getWorker() != null
            ? workerMapper.toSummaryDto(service.getWorker())
            : null;

        Set<ToolDTO> toolDTOs = service.getTools().stream()
            .map(toolMapper::toDto)
            .collect(Collectors.toSet());

        return new ServiceResponseDTO(
            service.getId(),
            service.getTitle(),
            service.getDescription(),
            service.getCropType(),
            service.getServiceType(),
            service.getAmount(),
            service.getStartDate(),
            service.getEndDate(),
            service.getStatus(),
            service.getVersion(),
            contractorDTO,
            workerDTO,
            toolDTOs,
            service.getCreatedAt(),
            service.getUpdatedAt()
        );
    }

    public ServiceSummaryDTO toSummaryDto(Service service) {
        return new ServiceSummaryDTO(
            service.getId(),
            service.getTitle(),
            service.getCropType(),
            service.getServiceType(),
            service.getAmount(),
            service.getStartDate(),
            service.getEndDate(),
            service.getStatus(),
            service.getContractor().getName(),
            service.getTools().size()
        );
    }
}
