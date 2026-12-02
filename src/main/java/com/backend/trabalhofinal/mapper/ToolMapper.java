package com.backend.trabalhofinal.mapper;

import com.backend.trabalhofinal.dto.tool.ToolCreateDTO;
import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.model.Tool;
import org.springframework.stereotype.Component;

@Component
public class ToolMapper {

    public Tool toEntity(ToolCreateDTO dto) {
        return Tool.builder()
            .name(dto.name())
            .description(dto.description())
            .category(dto.category())
            .defaultOrigin(dto.defaultOrigin())
            .build();
    }

    public ToolDTO toDto(Tool tool) {
        return new ToolDTO(
            tool.getId(),
            tool.getName(),
            tool.getDescription(),
            tool.getCategory(),
            tool.getDefaultOrigin()
        );
    }
}
