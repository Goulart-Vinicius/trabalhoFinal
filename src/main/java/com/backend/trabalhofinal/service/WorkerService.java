package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.dto.worker.WorkerResponseDTO;
import com.backend.trabalhofinal.dto.worker.WorkerSummaryDTO;
import com.backend.trabalhofinal.exception.ResourceNotFoundException;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkerService {

    private final WorkerRepository workerRepository;
    private final ToolService toolService;

    @Transactional(readOnly = true)
    public WorkerResponseDTO findById(Long id) {
        Worker worker = findEntityWithToolsById(id);
        return toResponseDTO(worker);
    }

    @Transactional(readOnly = true)
    public Worker findEntityById(Long id) {
        return workerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Trabalhador com ID " + id + " não encontrado."));
    }

    @Transactional(readOnly = true)
    public Worker findEntityWithToolsById(Long id) {
        return workerRepository.findWithToolsById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Trabalhador com ID " + id + " não encontrado."));
    }

    @Transactional(readOnly = true)
    public Worker findEntityByEmail(String email) {
        return workerRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Trabalhador com e-mail " + email + " não encontrado."));
    }

    @Transactional(readOnly = true)
    public Worker findEntityWithToolsByEmail(String email) {
        return workerRepository.findWithToolsByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Trabalhador com e-mail " + email + " não encontrado."));
    }

    @Transactional(readOnly = true)
    public Worker getCurrentWorker() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new ResourceNotFoundException("Nenhum usuário autenticado encontrado no contexto de segurança.");
        }
        return findEntityWithToolsByEmail(auth.getName());
    }

    @Transactional(readOnly = true)
    public Page<WorkerSummaryDTO> findAvailable(Pageable pageable) {
        return workerRepository.findByAvailableTrue(pageable)
            .map(this::toSummaryDTO);
    }

    @Transactional
    public WorkerResponseDTO addToolsToWorker(Long workerId, Set<Long> toolIds) {
        Worker worker = findEntityWithToolsById(workerId);
        Set<Tool> tools = toolService.findEntitiesByIds(toolIds);
        worker.getTools().addAll(tools);
        Worker saved = workerRepository.save(worker);
        return toResponseDTO(saved);
    }

    public WorkerResponseDTO toResponseDTO(Worker worker) {
        Set<ToolDTO> toolDTOs = worker.getTools().stream()
            .map(toolService::toDTO)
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

    public WorkerSummaryDTO toSummaryDTO(Worker worker) {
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
