package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.dto.auth.LoginRequestDTO;
import com.backend.trabalhofinal.dto.auth.TokenResponseDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorRegisterDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorResponseDTO;
import com.backend.trabalhofinal.dto.worker.WorkerRegisterDTO;
import com.backend.trabalhofinal.dto.worker.WorkerResponseDTO;
import com.backend.trabalhofinal.exception.DataConflictException;
import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.repository.ContractorRepository;
import com.backend.trabalhofinal.repository.WorkerRepository;
import com.backend.trabalhofinal.security.JwtTokenService;
import com.backend.trabalhofinal.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtTokenService;
    private final ContractorRepository contractorRepository;
    private final WorkerRepository workerRepository;
    private final ContractorService contractorService;
    private final WorkerService workerService;
    private final ToolService toolService;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public TokenResponseDTO login(LoginRequestDTO request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
        String token = jwtTokenService.generateToken(principal.getId(), principal.getEmail(), principal.getRole());

        return new TokenResponseDTO(
            token,
            jwtTokenService.getExpirationMs(),
            principal.getEmail(),
            principal.getRole()
        );
    }

    @Transactional
    public ContractorResponseDTO registerContractor(ContractorRegisterDTO dto) {
        if (contractorRepository.existsByEmail(dto.email()) || workerRepository.existsByEmail(dto.email())) {
            throw new DataConflictException("O e-mail '" + dto.email() + "' já está cadastrado na plataforma.");
        }
        if (contractorRepository.existsByTaxId(dto.taxId()) || workerRepository.existsByTaxId(dto.taxId())) {
            throw new DataConflictException("O CPF/CNPJ '" + dto.taxId() + "' já está cadastrado na plataforma.");
        }

        Contractor contractor = Contractor.builder()
            .name(dto.name())
            .email(dto.email())
            .password(passwordEncoder.encode(dto.password()))
            .taxId(dto.taxId())
            .phone(dto.phone())
            .propertyName(dto.propertyName())
            .location(dto.location())
            .rating(5.0)
            .build();

        Contractor saved = contractorRepository.save(contractor);
        return contractorService.toResponseDTO(saved);
    }

    @Transactional
    public WorkerResponseDTO registerWorker(WorkerRegisterDTO dto) {
        if (workerRepository.existsByEmail(dto.email()) || contractorRepository.existsByEmail(dto.email())) {
            throw new DataConflictException("O e-mail '" + dto.email() + "' já está cadastrado na plataforma.");
        }
        if (workerRepository.existsByTaxId(dto.taxId()) || contractorRepository.existsByTaxId(dto.taxId())) {
            throw new DataConflictException("O CPF '" + dto.taxId() + "' já está cadastrado na plataforma.");
        }

        Set<Tool> tools = toolService.findEntitiesByIds(dto.toolIds());

        Worker worker = Worker.builder()
            .name(dto.name())
            .email(dto.email())
            .password(passwordEncoder.encode(dto.password()))
            .taxId(dto.taxId())
            .phone(dto.phone())
            .specialties(dto.specialties())
            .dailyRate(dto.dailyRate())
            .available(true)
            .rating(5.0)
            .tools(tools)
            .build();

        Worker saved = workerRepository.save(worker);
        return workerService.toResponseDTO(saved);
    }
}
