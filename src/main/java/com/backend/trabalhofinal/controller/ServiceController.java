package com.backend.trabalhofinal.controller;

import com.backend.trabalhofinal.dto.service.ServiceCreateDTO;
import com.backend.trabalhofinal.dto.service.ServiceResponseDTO;
import com.backend.trabalhofinal.dto.service.ServiceSummaryDTO;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import com.backend.trabalhofinal.security.UserPrincipal;
import com.backend.trabalhofinal.service.ServiceOrderService;
import jakarta.validation.Valid;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.math.BigDecimal;
import java.net.URI;

/**
 * Controlador REST para Gerenciamento de Ordens de Serviço.
 * Aplica semântica HTTP, DTOs em Records, Bean Validation e autorização RBAC.
 */
@RestController
@RequestMapping("/api/v1/services")
@RequiredArgsConstructor
public class ServiceController {

    private final ServiceOrderService serviceOrderService;

    @PostMapping
    @PreAuthorize("hasRole('CONTRACTOR')")
    public ResponseEntity<ServiceResponseDTO> createService(
        @Valid @RequestBody ServiceCreateDTO dto,
        @AuthenticationPrincipal UserPrincipal userPrincipal
    ) {
        ServiceResponseDTO created = serviceOrderService.createService(dto, userPrincipal.getId());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(created.id())
            .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public ResponseEntity<Page<ServiceSummaryDTO>> listServices(
        @RequestParam(required = false) ServiceStatus status,
        @RequestParam(required = false) String cropType,
        @RequestParam(required = false) BigDecimal minAmount,
        @RequestParam(required = false) BigDecimal maxAmount,
        @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        Page<ServiceSummaryDTO> page = serviceOrderService.findWithFilters(status, cropType, minAmount, maxAmount, pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/available")
    public ResponseEntity<Page<ServiceSummaryDTO>> listAvailableServices(
        @RequestParam(required = false) String cropType,
        @RequestParam(required = false) BigDecimal minAmount,
        @RequestParam(required = false) BigDecimal maxAmount,
        @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        Page<ServiceSummaryDTO> page = serviceOrderService.findAvailable(cropType, minAmount, maxAmount, pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponseDTO> getServiceById(@PathVariable Long id) {
        ServiceResponseDTO response = serviceOrderService.findDetailById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/accept")
    @PreAuthorize("hasRole('WORKER')")
    public ResponseEntity<ServiceResponseDTO> acceptService(
        @PathVariable Long id,
        @AuthenticationPrincipal UserPrincipal userPrincipal
    ) {
        ServiceResponseDTO response = serviceOrderService.acceptService(id, userPrincipal.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/start")
    @PreAuthorize("hasRole('CONTRACTOR')")
    public ResponseEntity<ServiceResponseDTO> startService(
        @PathVariable Long id,
        @AuthenticationPrincipal UserPrincipal userPrincipal
    ) {
        ServiceResponseDTO response = serviceOrderService.startService(id, userPrincipal.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/complete")
    @PreAuthorize("hasRole('CONTRACTOR')")
    public ResponseEntity<ServiceResponseDTO> completeService(
        @PathVariable Long id,
        @AuthenticationPrincipal UserPrincipal userPrincipal
    ) {
        ServiceResponseDTO response = serviceOrderService.completeService(id, userPrincipal.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ServiceResponseDTO> cancelService(
        @PathVariable Long id,
        @AuthenticationPrincipal UserPrincipal userPrincipal
    ) {
        ServiceResponseDTO response = serviceOrderService.cancelService(id, userPrincipal.getId(), userPrincipal.getRole());
        return ResponseEntity.ok(response);
    }
}
