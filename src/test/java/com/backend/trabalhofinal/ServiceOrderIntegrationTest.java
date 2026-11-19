package com.backend.trabalhofinal;

import com.backend.trabalhofinal.dto.service.ServiceCreateDTO;
import com.backend.trabalhofinal.dto.service.ServiceResponseDTO;
import com.backend.trabalhofinal.dto.service.ServiceSummaryDTO;
import com.backend.trabalhofinal.dto.worker.WorkerRegisterDTO;
import com.backend.trabalhofinal.exception.BusinessException;
import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import com.backend.trabalhofinal.model.enums.ServiceType;
import com.backend.trabalhofinal.repository.ContractorRepository;
import com.backend.trabalhofinal.repository.ToolRepository;
import com.backend.trabalhofinal.repository.WorkerRepository;
import com.backend.trabalhofinal.service.AuthService;
import com.backend.trabalhofinal.service.ServiceOrderService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ServiceOrderIntegrationTest {

    @Autowired
    private ServiceOrderService serviceOrderService;

    @Autowired
    private ContractorRepository contractorRepository;

    @Autowired
    private WorkerRepository workerRepository;

    @Autowired
    private ToolRepository toolRepository;

    @Autowired
    private AuthService authService;

    @Test
    @DisplayName("Should list available services with pagination and filters")
    void testFindAvailableServices() {
        Page<ServiceSummaryDTO> page = serviceOrderService.findAvailable(
            null,
            null,
            null,
            PageRequest.of(0, 10)
        );

        assertNotNull(page);
        assertEquals(true, page.getTotalElements() > 0);
    }

    @Test
    @DisplayName("Should create service with tools and pending status")
    void testCreateService() {
        Contractor contractor = contractorRepository.findAll().get(0);
        Set<Long> toolIds = toolRepository.findAll().stream()
            .map(Tool::getId)
            .limit(2)
            .collect(Collectors.toSet());

        ServiceCreateDTO createDTO = new ServiceCreateDTO(
            "Colheita de Milho Safrinha",
            "Colheita mecanizada em área plana de 10 hectares.",
            "Corn",
            ServiceType.HARVEST,
            new BigDecimal("1500.00"),
            LocalDate.now().plusDays(5),
            LocalDate.now().plusDays(10),
            toolIds
        );

        ServiceResponseDTO response = serviceOrderService.createService(createDTO, contractor.getId());
        assertNotNull(response.id());
        assertEquals(ServiceStatus.PENDING, response.status());
        assertEquals("Colheita de Milho Safrinha", response.title());
    }

    @Test
    @DisplayName("Worker with required tools accepts pending service")
    void testAcceptServiceSuccess() {
        Worker sebastiao = workerRepository.findByEmail("sebastiao.rural@gmail.com").orElseThrow();
        Page<ServiceSummaryDTO> available = serviceOrderService.findAvailable(null, null, null, PageRequest.of(0, 10));

        Long targetServiceId = available.getContent().get(0).id();
        ServiceResponseDTO accepted = serviceOrderService.acceptService(targetServiceId, sebastiao.getId());

        assertEquals(ServiceStatus.ACCEPTED, accepted.status());
        assertNotNull(accepted.worker());
        assertEquals(sebastiao.getId(), accepted.worker().id());
    }

    @Test
    @DisplayName("Worker missing required tools is rejected with BusinessException")
    void testAcceptServiceMissingTools() {
        var workerDTO = authService.registerWorker(new WorkerRegisterDTO(
            "Trabalhador Sem Ferramentas",
            "sem.ferramentas@gmail.com",
            "Pass123456",
            "111.222.333-99",
            "(34) 99000-0000",
            "Geral",
            new BigDecimal("150.00"),
            Collections.emptySet()
        ));

        Page<ServiceSummaryDTO> available = serviceOrderService.findAvailable("Coffee", null, null, PageRequest.of(0, 10));
        Long serviceId = available.getContent().get(0).id();

        assertThrows(BusinessException.class, () -> {
            serviceOrderService.acceptService(serviceId, workerDTO.id());
        });
    }

    @Test
    @DisplayName("Attempting to accept already accepted service throws BusinessException")
    void testAcceptAlreadyAcceptedService() {
        Worker sebastiao = workerRepository.findByEmail("sebastiao.rural@gmail.com").orElseThrow();
        Page<ServiceSummaryDTO> available = serviceOrderService.findAvailable(null, null, null, PageRequest.of(0, 10));
        Long serviceId = available.getContent().get(0).id();

        // First accept
        serviceOrderService.acceptService(serviceId, sebastiao.getId());

        // Second accept attempt
        assertThrows(BusinessException.class, () -> {
            serviceOrderService.acceptService(serviceId, sebastiao.getId());
        });
    }
}
