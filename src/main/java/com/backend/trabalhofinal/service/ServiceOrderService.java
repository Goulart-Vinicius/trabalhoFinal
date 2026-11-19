package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.dto.contractor.ContractorSummaryDTO;
import com.backend.trabalhofinal.dto.service.ServiceCreateDTO;
import com.backend.trabalhofinal.dto.service.ServiceResponseDTO;
import com.backend.trabalhofinal.dto.service.ServiceSummaryDTO;
import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.dto.worker.WorkerSummaryDTO;
import com.backend.trabalhofinal.exception.BusinessException;
import com.backend.trabalhofinal.exception.DataConflictException;
import com.backend.trabalhofinal.exception.ResourceNotFoundException;
import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Service;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import com.backend.trabalhofinal.model.enums.ToolOrigin;
import com.backend.trabalhofinal.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Camada de serviço de Ordens de Serviço na Lavoura.
 * Implementa regras de negócio, controle de concorrência atômico (Carta-Desafio)
 * e eliminação de N+1 consultas (Tópicos 10, 15, 16 e 16-Perf).
 */
@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class ServiceOrderService {

    private final ServiceRepository serviceRepository;
    private final ContractorService contractorService;
    private final WorkerService workerService;
    private final ToolService toolService;

    @Transactional
    public ServiceResponseDTO createService(ServiceCreateDTO dto, Long contractorId) {
        if (dto.endDate().isBefore(dto.startDate())) {
            throw new BusinessException("A data de término não pode ser anterior à data de início.");
        }

        Contractor contractor = contractorService.findEntityById(contractorId);
        Set<Tool> tools = toolService.findEntitiesByIds(dto.toolIds());

        Service service = Service.builder()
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

        Service saved = serviceRepository.save(service);
        return toResponseDTO(saved);
    }

    @Transactional(readOnly = true)
    public Page<ServiceSummaryDTO> findWithFilters(
        ServiceStatus status,
        String cropType,
        BigDecimal minAmount,
        BigDecimal maxAmount,
        Pageable pageable
    ) {
        return serviceRepository.findWithFilters(status, cropType, minAmount, maxAmount, pageable)
            .map(this::toSummaryDTO);
    }

    @Transactional(readOnly = true)
    public Page<ServiceSummaryDTO> findAvailable(
        String cropType,
        BigDecimal minAmount,
        BigDecimal maxAmount,
        Pageable pageable
    ) {
        return serviceRepository.findWithFilters(ServiceStatus.PENDING, cropType, minAmount, maxAmount, pageable)
            .map(this::toSummaryDTO);
    }

    @Transactional(readOnly = true)
    public Page<ServiceSummaryDTO> findByContractor(Long contractorId, Pageable pageable) {
        Contractor contractor = contractorService.findEntityById(contractorId);
        return serviceRepository.findByContractor(contractor, pageable)
            .map(this::toSummaryDTO);
    }

    @Transactional(readOnly = true)
    public Page<ServiceSummaryDTO> findByWorker(Long workerId, Pageable pageable) {
        Worker worker = workerService.findEntityById(workerId);
        return serviceRepository.findByWorker(worker, pageable)
            .map(this::toSummaryDTO);
    }

    @Transactional(readOnly = true)
    public ServiceResponseDTO findDetailById(Long id) {
        Service service = serviceRepository.findDetailById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Serviço com ID " + id + " não encontrado."));
        return toResponseDTO(service);
    }

    /**
     * Aceite de serviço concorrente por trabalhador rural (Carta-Desafio).
     * Aplica matching de ferramentas mandatórias e atualização atômica no banco.
     */
    @Transactional
    public ServiceResponseDTO acceptService(Long serviceId, Long workerId) {
        Worker worker = workerService.findEntityWithToolsById(workerId);

        if (Boolean.FALSE.equals(worker.getAvailable())) {
            throw new BusinessException("Trabalhador rural não está disponível para novos serviços.");
        }

        Service service = serviceRepository.findDetailById(serviceId)
            .orElseThrow(() -> new ResourceNotFoundException("Serviço com ID " + serviceId + " não encontrado."));

        if (service.getStatus() != ServiceStatus.PENDING) {
            throw new BusinessException("This service cannot be accepted because it has already been taken by another worker.");
        }

        // Validação de ferramentas mandatórias exigidas do prestador
        Set<Tool> requiredToolsFromWorker = service.getTools().stream()
            .filter(t -> t.getDefaultOrigin() == ToolOrigin.REQUIRED_FROM_WORKER)
            .collect(Collectors.toSet());

        Set<Long> workerToolIds = worker.getTools().stream()
            .map(Tool::getId)
            .collect(Collectors.toSet());

        for (Tool requiredTool : requiredToolsFromWorker) {
            if (!workerToolIds.contains(requiredTool.getId())) {
                throw new BusinessException("Worker does not meet the required tools for this service.");
            }
        }

        // Atualização atômica para prevenir race condition em requisições simultâneas
        int rowsUpdated = serviceRepository.updateStatusAtomically(
            serviceId,
            ServiceStatus.PENDING,
            ServiceStatus.ACCEPTED,
            worker
        );

        if (rowsUpdated == 0) {
            throw new DataConflictException("This service has just been accepted by another worker.");
        }

        service.setStatus(ServiceStatus.ACCEPTED);
        service.setWorker(worker);

        return toResponseDTO(service);
    }

    @Transactional
    public ServiceResponseDTO startService(Long serviceId, Long contractorId) {
        Service service = serviceRepository.findDetailById(serviceId)
            .orElseThrow(() -> new ResourceNotFoundException("Serviço com ID " + serviceId + " não encontrado."));

        if (!service.getContractor().getId().equals(contractorId)) {
            throw new AccessDeniedException("Apenas o produtor responsável pode iniciar a lida deste serviço.");
        }

        if (service.getStatus() != ServiceStatus.ACCEPTED) {
            throw new BusinessException("Apenas serviços no status ACCEPTED podem ser iniciados.");
        }

        service.setStatus(ServiceStatus.IN_PROGRESS);
        Service saved = serviceRepository.save(service);
        return toResponseDTO(saved);
    }

    @Transactional
    public ServiceResponseDTO completeService(Long serviceId, Long contractorId) {
        Service service = serviceRepository.findDetailById(serviceId)
            .orElseThrow(() -> new ResourceNotFoundException("Serviço com ID " + serviceId + " não encontrado."));

        if (!service.getContractor().getId().equals(contractorId)) {
            throw new AccessDeniedException("Apenas o produtor responsável pode concluir este serviço.");
        }

        if (service.getStatus() != ServiceStatus.IN_PROGRESS) {
            throw new BusinessException("Apenas serviços em andamento (IN_PROGRESS) podem ser concluídos.");
        }

        service.setStatus(ServiceStatus.COMPLETED);
        Service saved = serviceRepository.save(service);
        return toResponseDTO(saved);
    }

    @Transactional
    public ServiceResponseDTO cancelService(Long serviceId, Long userId, String userRole) {
        Service service = serviceRepository.findDetailById(serviceId)
            .orElseThrow(() -> new ResourceNotFoundException("Serviço com ID " + serviceId + " não encontrado."));

        boolean isContractorOwner = service.getContractor().getId().equals(userId);
        boolean isWorkerAssigned = service.getWorker() != null && service.getWorker().getId().equals(userId);

        if (!isContractorOwner && !isWorkerAssigned) {
            throw new AccessDeniedException("Você não tem autorização para cancelar este serviço.");
        }

        if (service.getStatus() == ServiceStatus.COMPLETED || service.getStatus() == ServiceStatus.CANCELLED) {
            throw new BusinessException("Serviços já finalizados ou cancelados não podem ser alterados.");
        }

        service.setStatus(ServiceStatus.CANCELLED);
        Service saved = serviceRepository.save(service);
        return toResponseDTO(saved);
    }

    public ServiceResponseDTO toResponseDTO(Service service) {
        ContractorSummaryDTO contractorDTO = contractorService.toSummaryDTO(service.getContractor());
        WorkerSummaryDTO workerDTO = service.getWorker() != null ? workerService.toSummaryDTO(service.getWorker()) : null;

        Set<ToolDTO> toolDTOs = service.getTools().stream()
            .map(toolService::toDTO)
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

    public ServiceSummaryDTO toSummaryDTO(Service service) {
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
