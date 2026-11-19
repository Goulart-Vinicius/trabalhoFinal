package com.backend.trabalhofinal.controller;

import com.backend.trabalhofinal.dto.service.ServiceSummaryDTO;
import com.backend.trabalhofinal.dto.worker.WorkerResponseDTO;
import com.backend.trabalhofinal.dto.worker.WorkerSummaryDTO;
import com.backend.trabalhofinal.security.UserPrincipal;
import com.backend.trabalhofinal.service.ServiceOrderService;
import com.backend.trabalhofinal.service.WorkerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/workers")
@RequiredArgsConstructor
public class WorkerController {

    private final WorkerService workerService;
    private final ServiceOrderService serviceOrderService;

    @GetMapping
    public ResponseEntity<Page<WorkerSummaryDTO>> listAvailableWorkers(
        @PageableDefault(size = 10, sort = "rating", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        Page<WorkerSummaryDTO> workers = workerService.findAvailable(pageable);
        return ResponseEntity.ok(workers);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('WORKER')")
    public ResponseEntity<WorkerResponseDTO> getMyProfile(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        WorkerResponseDTO response = workerService.findById(userPrincipal.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkerResponseDTO> getWorkerById(@PathVariable Long id) {
        WorkerResponseDTO response = workerService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me/services")
    @PreAuthorize("hasRole('WORKER')")
    public ResponseEntity<Page<ServiceSummaryDTO>> getMyServices(
        @AuthenticationPrincipal UserPrincipal userPrincipal,
        @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        Page<ServiceSummaryDTO> services = serviceOrderService.findByWorker(userPrincipal.getId(), pageable);
        return ResponseEntity.ok(services);
    }
}
