package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.dto.auth.LoginRequestDTO;
import com.backend.trabalhofinal.dto.auth.TokenResponseDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorRegisterDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorResponseDTO;
import com.backend.trabalhofinal.dto.worker.WorkerRegisterDTO;
import com.backend.trabalhofinal.dto.worker.WorkerResponseDTO;
import com.backend.trabalhofinal.exception.DataConflictException;
import com.backend.trabalhofinal.mapper.ContractorMapper;
import com.backend.trabalhofinal.mapper.WorkerMapper;
import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.repository.ContractorRepository;
import com.backend.trabalhofinal.repository.UserRepository;
import com.backend.trabalhofinal.repository.WorkerRepository;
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
    private final UserRepository userRepository;
    private final ContractorRepository contractorRepository;
    private final WorkerRepository workerRepository;
    private final ContractorMapper contractorMapper;
    private final WorkerMapper workerMapper;
    private final ToolService toolService;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public TokenResponseDTO login(LoginRequestDTO request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
        assert principal != null;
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
        validateUniqueUser(dto.email(), dto.taxId(), "CPF/CNPJ");

        Contractor contractor = contractorMapper.toEntity(dto, passwordEncoder.encode(dto.password()));

        Contractor saved = contractorRepository.save(contractor);
        return contractorMapper.toResponseDto(saved);
    }

    @Transactional
    public WorkerResponseDTO registerWorker(WorkerRegisterDTO dto) {
        validateUniqueUser(dto.email(), dto.taxId(), "CPF");

        Set<Tool> tools = toolService.findEntitiesByIds(dto.toolIds());

        Worker worker = workerMapper.toEntity(dto, passwordEncoder.encode(dto.password()), tools);

        Worker saved = workerRepository.save(worker);
        return workerMapper.toResponseDto(saved);
    }

    private void validateUniqueUser(String email, String taxId, String taxIdLabel) {
        if (userRepository.existsByEmail(email)) {
            throw new DataConflictException("O e-mail '" + email + "' já está cadastrado na plataforma.");
        }
        if (userRepository.existsByTaxId(taxId)) {
            throw new DataConflictException("O " + taxIdLabel + " '" + taxId + "' já está cadastrado na plataforma.");
        }
    }
}
