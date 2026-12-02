package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.dto.contractor.ContractorResponseDTO;
import com.backend.trabalhofinal.exception.ResourceNotFoundException;
import com.backend.trabalhofinal.mapper.ContractorMapper;
import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.repository.ContractorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContractorService {

    private final ContractorRepository contractorRepository;
    private final ContractorMapper contractorMapper;

    @Transactional(readOnly = true)
    public ContractorResponseDTO findById(Long id) {
        Contractor contractor = findEntityById(id);
        return contractorMapper.toResponseDto(contractor);
    }

    @Transactional(readOnly = true)
    public Contractor findEntityById(Long id) {
        return contractorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Contratante com ID " + id + " não encontrado."));
    }

    @Transactional(readOnly = true)
    public Contractor findEntityByEmail(String email) {
        return contractorRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Contratante com e-mail " + email + " não encontrado."));
    }

    @Transactional(readOnly = true)
    public Contractor getCurrentContractor() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new ResourceNotFoundException("Nenhum usuário autenticado encontrado no contexto de segurança.");
        }
        return findEntityByEmail(auth.getName());
    }
}
