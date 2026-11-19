package com.backend.trabalhofinal.config;

import com.backend.trabalhofinal.model.Contractor;
import com.backend.trabalhofinal.model.Service;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.Worker;
import com.backend.trabalhofinal.model.enums.ServiceStatus;
import com.backend.trabalhofinal.model.enums.ServiceType;
import com.backend.trabalhofinal.model.enums.ToolCategory;
import com.backend.trabalhofinal.model.enums.ToolOrigin;
import com.backend.trabalhofinal.repository.ContractorRepository;
import com.backend.trabalhofinal.repository.ServiceRepository;
import com.backend.trabalhofinal.repository.ToolRepository;
import com.backend.trabalhofinal.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

/**
 * Carga inicial de dados para demonstração e desenvolvimento da plataforma Pião Plus.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DatabaseSeeder implements CommandLineRunner {

    private final ToolRepository toolRepository;
    private final ContractorRepository contractorRepository;
    private final WorkerRepository workerRepository;
    private final ServiceRepository serviceRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        if (toolRepository.count() > 0) {
            log.info("Banco de dados já contém registros. Pulando carga inicial.");
            return;
        }

        log.info("Iniciando carga inicial de dados (DatabaseSeeder)...");

        // 1. Cadastrar Ferramentas
        Tool tarp = toolRepository.save(Tool.builder()
            .name("Harvesting Tarp")
            .description("Lona plástica reforçada 4x6m para recolhimento de café")
            .category(ToolCategory.MANUAL)
            .defaultOrigin(ToolOrigin.PROVIDED_BY_CONTRACTOR)
            .build());

        Tool coffeeHarvester = toolRepository.save(Tool.builder()
            .name("Motorized Coffee Harvester")
            .description("Derriçadeira costal motorizada a gasolina")
            .category(ToolCategory.MOTORIZED)
            .defaultOrigin(ToolOrigin.REQUIRED_FROM_WORKER)
            .build());

        Tool sprayer = toolRepository.save(Tool.builder()
            .name("Backpack Sprayer")
            .description("Pulverizador costal manual 20L")
            .category(ToolCategory.MOTORIZED)
            .defaultOrigin(ToolOrigin.REQUIRED_FROM_WORKER)
            .build());

        Tool shears = toolRepository.save(Tool.builder()
            .name("Pruning Shears")
            .description("Tesoura de poda profissional para café e citros")
            .category(ToolCategory.MANUAL)
            .defaultOrigin(ToolOrigin.REQUIRED_FROM_WORKER)
            .build());

        Tool ppe = toolRepository.save(Tool.builder()
            .name("Safety Boots and Gloves PPE")
            .description("Botina de segurança e luvas de vaqueta")
            .category(ToolCategory.PPE)
            .defaultOrigin(ToolOrigin.REQUIRED_FROM_WORKER)
            .build());

        Tool hoe = toolRepository.save(Tool.builder()
            .name("Heavy Duty Hoe")
            .description("Enxada larga 2.5 com cabo de madeira")
            .category(ToolCategory.MANUAL)
            .defaultOrigin(ToolOrigin.PROVIDED_BY_CONTRACTOR)
            .build());

        // 2. Cadastrar Produtores (Contractors)
        Contractor contractor1 = contractorRepository.save(Contractor.builder()
            .name("Fazenda Boa Esperança")
            .email("farmer@boaesperanca.com")
            .password(passwordEncoder.encode("StrongPassword@2026"))
            .taxId("12.345.678/0001-99")
            .phone("(34) 99123-4567")
            .propertyName("Fazenda Boa Esperança - Talhão 3")
            .location("Patrocínio - MG")
            .rating(4.9)
            .build());

        Contractor contractor2 = contractorRepository.save(Contractor.builder()
            .name("Sítio Primavera")
            .email("contato@sitioprimavera.com")
            .password(passwordEncoder.encode("StrongPassword@2026"))
            .taxId("98.765.432/0001-11")
            .phone("(35) 98877-6655")
            .propertyName("Sítio Primavera")
            .location("Alfenas - MG")
            .rating(4.8)
            .build());

        // 3. Cadastrar Trabalhadores Rurais (Workers)
        Worker worker1 = workerRepository.save(Worker.builder()
            .name("Sebastião dos Santos")
            .email("sebastiao.rural@gmail.com")
            .password(passwordEncoder.encode("StrongPassword@2026"))
            .taxId("123.456.789-00")
            .phone("(34) 99876-5432")
            .specialties("Coffee harvest, spraying, pruning")
            .dailyRate(new BigDecimal("250.00"))
            .available(true)
            .rating(4.85)
            .tools(Set.of(coffeeHarvester, shears, ppe))
            .build());

        Worker worker2 = workerRepository.save(Worker.builder()
            .name("José da Silva")
            .email("jose.silva@gmail.com")
            .password(passwordEncoder.encode("StrongPassword@2026"))
            .taxId("987.654.321-11")
            .phone("(35) 99111-2233")
            .specialties("Manual harvest, weeding, planting")
            .dailyRate(new BigDecimal("180.00"))
            .available(true)
            .rating(4.7)
            .tools(Set.of(hoe, ppe))
            .build());

        // 4. Cadastrar Demandas de Serviço (Services)
        serviceRepository.save(Service.builder()
            .title("Arabica Coffee Harvest - Plot 3")
            .description("Manual and mechanized harvest of 2 hectares of ripe coffee berries. Lunch provided at farm headquarters.")
            .cropType("Coffee")
            .serviceType(ServiceType.HARVEST)
            .amount(new BigDecimal("1200.00"))
            .startDate(LocalDate.now().plusDays(2))
            .endDate(LocalDate.now().plusDays(6))
            .status(ServiceStatus.PENDING)
            .contractor(contractor1)
            .tools(Set.of(tarp, coffeeHarvester, ppe))
            .build());

        serviceRepository.save(Service.builder()
            .title("Manual Coffee Harvest - Plot 2")
            .description("Manual harvest of plot 2, cherries selection.")
            .cropType("Coffee")
            .serviceType(ServiceType.HARVEST)
            .amount(new BigDecimal("800.00"))
            .startDate(LocalDate.now().plusDays(3))
            .endDate(LocalDate.now().plusDays(5))
            .status(ServiceStatus.PENDING)
            .contractor(contractor2)
            .tools(Set.of(tarp, hoe, ppe))
            .build());

        serviceRepository.save(Service.builder()
            .title("Weeding and Ground Preparation - Soy Area")
            .description("Weeding of edges and maintenance of access corridors.")
            .cropType("Soy")
            .serviceType(ServiceType.WEEDING)
            .amount(new BigDecimal("950.00"))
            .startDate(LocalDate.now().plusDays(1))
            .endDate(LocalDate.now().plusDays(4))
            .status(ServiceStatus.PENDING)
            .contractor(contractor1)
            .tools(Set.of(hoe, ppe))
            .build());

        log.info("Carga inicial de dados finalizada com sucesso!");
    }
}
