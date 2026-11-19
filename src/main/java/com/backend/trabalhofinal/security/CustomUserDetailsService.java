package com.backend.trabalhofinal.security;

import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.repository.ContractorRepository;
import com.backend.trabalhofinal.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final ContractorRepository contractorRepository;
    private final WorkerRepository workerRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Tenta encontrar em Contractor
        Optional<Contractor> contractorOpt = contractorRepository.findByEmail(email);
        if (contractorOpt.isPresent()) {
            Contractor c = contractorOpt.get();
            return UserPrincipal.create(c.getId(), c.getEmail(), c.getPassword(), c.getName(), "ROLE_CONTRACTOR");
        }

        // Tenta encontrar em Worker
        Optional<Worker> workerOpt = workerRepository.findByEmail(email);
        if (workerOpt.isPresent()) {
            Worker w = workerOpt.get();
            return UserPrincipal.create(w.getId(), w.getEmail(), w.getPassword(), w.getName(), "ROLE_WORKER");
        }

        throw new UsernameNotFoundException("Usuário não encontrado com o e-mail: " + email);
    }
}
