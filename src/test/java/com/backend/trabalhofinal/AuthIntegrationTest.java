package com.backend.trabalhofinal;

import com.backend.trabalhofinal.dto.auth.LoginRequestDTO;
import com.backend.trabalhofinal.dto.contractor.ContractorRegisterDTO;
import com.backend.trabalhofinal.dto.worker.WorkerRegisterDTO;
import com.backend.trabalhofinal.service.AuthService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class AuthIntegrationTest {

    @Autowired
    private AuthService authService;

    @Test
    @DisplayName("Should successfully login seeded contractor and return JWT token")
    void testLoginSuccess() {
        var response = authService.login(new LoginRequestDTO("farmer@boaesperanca.com", "StrongPassword@2026"));
        assertNotNull(response);
        assertNotNull(response.token());
        assertEquals("ROLE_CONTRACTOR", response.role());
    }

    @Test
    @DisplayName("Should successfully register a new contractor")
    void testRegisterContractorSuccess() {
        var dto = new ContractorRegisterDTO(
            "Fazenda Nova Aurora",
            "nova.aurora@agro.com",
            "SecretPass123",
            "11.222.333/0001-44",
            "(34) 99999-1111",
            "Fazenda Nova Aurora",
            "Uberlândia - MG"
        );
        var created = authService.registerContractor(dto);
        assertNotNull(created.id());
        assertEquals("Fazenda Nova Aurora", created.name());
    }

    @Test
    @DisplayName("Should register a new worker and allow login")
    void testRegisterWorkerAndLogin() {
        var dto = new WorkerRegisterDTO(
            "Carlos Pereira",
            "carlos.pereira@gmail.com",
            "CarlosPass123",
            "555.666.777-88",
            "(35) 99888-7766",
            "Colheita de milho e soja",
            new BigDecimal("200.00"),
            Collections.emptySet()
        );
        var created = authService.registerWorker(dto);
        assertNotNull(created.id());

        var tokenResponse = authService.login(new LoginRequestDTO("carlos.pereira@gmail.com", "CarlosPass123"));
        assertNotNull(tokenResponse.token());
        assertEquals("ROLE_WORKER", tokenResponse.role());
    }
}
