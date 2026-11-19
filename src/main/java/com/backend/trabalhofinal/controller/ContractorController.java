package com.backend.trabalhofinal.controller;

import com.backend.trabalhofinal.dto.contractor.ContractorResponseDTO;
import com.backend.trabalhofinal.dto.service.ServiceSummaryDTO;
import com.backend.trabalhofinal.security.UserPrincipal;
import com.backend.trabalhofinal.service.ContractorService;
import com.backend.trabalhofinal.service.ServiceOrderService;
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
@RequestMapping("/api/v1/contractors")
@RequiredArgsConstructor
public class ContractorController {

    private final ContractorService contractorService;
    private final ServiceOrderService serviceOrderService;

    @GetMapping("/me")
    @PreAuthorize("hasRole('CONTRACTOR')")
    public ResponseEntity<ContractorResponseDTO> getMyProfile(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        ContractorResponseDTO response = contractorService.findById(userPrincipal.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractorResponseDTO> getContractorById(@PathVariable Long id) {
        ContractorResponseDTO response = contractorService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me/services")
    @PreAuthorize("hasRole('CONTRACTOR')")
    public ResponseEntity<Page<ServiceSummaryDTO>> getMyServices(
        @AuthenticationPrincipal UserPrincipal userPrincipal,
        @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        Page<ServiceSummaryDTO> services = serviceOrderService.findByContractor(userPrincipal.getId(), pageable);
        return ResponseEntity.ok(services);
    }
}
