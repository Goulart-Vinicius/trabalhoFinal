package com.backend.trabalhofinal.dto.tool;

import com.backend.trabalhofinal.model.enums.ToolCategory;
import com.backend.trabalhofinal.model.enums.ToolOrigin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ToolCreateDTO(
    @NotBlank(message = "O nome da ferramenta é obrigatório.")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
    String name,

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    String description,

    @NotNull(message = "A categoria da ferramenta é obrigatória.")
    ToolCategory category,

    @NotNull(message = "A origem padrão da ferramenta é obrigatória.")
    ToolOrigin defaultOrigin
) {}
