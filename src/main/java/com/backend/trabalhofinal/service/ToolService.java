package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.dto.tool.ToolCreateDTO;
import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.exception.ResourceNotFoundException;
import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.enums.ToolCategory;
import com.backend.trabalhofinal.repository.ToolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ToolService {

    private final ToolRepository toolRepository;

    @Transactional(readOnly = true)
    public List<ToolDTO> findAll() {
        return toolRepository.findAll().stream()
            .map(this::toDTO)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<ToolDTO> findByCategory(ToolCategory category) {
        return toolRepository.findByCategory(category).stream()
            .map(this::toDTO)
            .toList();
    }

    @Transactional(readOnly = true)
    public Tool findEntityById(Long id) {
        return toolRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Ferramenta com ID " + id + " não encontrada."));
    }

    @Transactional(readOnly = true)
    public Set<Tool> findEntitiesByIds(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return new HashSet<>();
        }
        List<Tool> tools = toolRepository.findAllById(ids);
        if (tools.size() != ids.size()) {
            throw new ResourceNotFoundException("Uma ou mais ferramentas especificadas não foram encontradas.");
        }
        return new HashSet<>(tools);
    }

    @Transactional
    public ToolDTO createTool(ToolCreateDTO dto) {
        Tool tool = Tool.builder()
            .name(dto.name())
            .description(dto.description())
            .category(dto.category())
            .defaultOrigin(dto.defaultOrigin())
            .build();

        Tool saved = toolRepository.save(tool);
        return toDTO(saved);
    }

    public ToolDTO toDTO(Tool tool) {
        return new ToolDTO(
            tool.getId(),
            tool.getName(),
            tool.getDescription(),
            tool.getCategory(),
            tool.getDefaultOrigin()
        );
    }
}
