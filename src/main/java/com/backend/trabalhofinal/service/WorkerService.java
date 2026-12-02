package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.dto.worker.WorkerResponseDTO;
import com.backend.trabalhofinal.dto.worker.WorkerSummaryDTO;
import com.backend.trabalhofinal.exception.ResourceNotFoundException;
import com.backend.trabalhofinal.mapper.WorkerMapper;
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

@Service
@RequiredArgsConstructor
public class WorkerService {

    private final WorkerRepository workerRepository;
    private final ToolService toolService;
    private final WorkerMapper workerMapper;

    @Transactional(readOnly = true)
    public WorkerResponseDTO findById(Long id) {
        Worker worker = findEntityWithToolsById(id);
        return workerMapper.toResponseDto(worker);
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
            .map(workerMapper::toSummaryDto);
    }

    @Transactional
    public WorkerResponseDTO addToolsToWorker(Long workerId, Set<Long> toolIds) {
        Worker worker = findEntityWithToolsById(workerId);
        Set<Tool> tools = toolService.findEntitiesByIds(toolIds);
        worker.getTools().addAll(tools);
        Worker saved = workerRepository.save(worker);
        return workerMapper.toResponseDto(saved);
    }
}
