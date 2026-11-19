package com.backend.trabalhofinal.dto.tool;

import com.backend.trabalhofinal.model.enums.ToolCategory;
import com.backend.trabalhofinal.model.enums.ToolOrigin;

public record ToolDTO(
    Long id,
    String name,
    String description,
    ToolCategory category,
    ToolOrigin defaultOrigin
) {}
