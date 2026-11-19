package com.backend.trabalhofinal.controller;

import com.backend.trabalhofinal.dto.auth.LoginRequestDTO;
import com.backend.trabalhofinal.dto.auth.TokenResponseDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorRegisterDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorResponseDTO;
import com.backend.trabalhofinal.dto.worker.WorkerRegisterDTO;
import com.backend.trabalhofinal.dto.worker.WorkerResponseDTO;
import com.backend.trabalhofinal.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

/**
 * Endpoints públicos de autenticação e registro.
 * Padrão REST e Versionamento de URI (Tópicos 09, 11, 13, 14, 15 e 17).
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        TokenResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register/contractor")
    public ResponseEntity<ContractorResponseDTO> registerContractor(@Valid @RequestBody ContractorRegisterDTO dto) {
        ContractorResponseDTO created = authService.registerContractor(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
            .path("/api/v1/contractors/{id}")
            .buildAndExpand(created.id())
            .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PostMapping("/register/worker")
    public ResponseEntity<WorkerResponseDTO> registerWorker(@Valid @RequestBody WorkerRegisterDTO dto) {
        WorkerResponseDTO created = authService.registerWorker(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
            .path("/api/v1/workers/{id}")
            .buildAndExpand(created.id())
            .toUri();
        return ResponseEntity.created(location).body(created);
    }
}
