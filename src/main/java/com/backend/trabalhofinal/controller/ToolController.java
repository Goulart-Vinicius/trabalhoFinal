package com.backend.trabalhofinal.controller;

import com.backend.trabalhofinal.dto.tool.ToolCreateDTO;
import com.backend.trabalhofinal.dto.tool.ToolDTO;
import com.backend.trabalhofinal.model.enums.ToolCategory;
import com.backend.trabalhofinal.service.ToolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tools")
@RequiredArgsConstructor
public class ToolController {

    private final ToolService toolService;

    @GetMapping
    public ResponseEntity<List<ToolDTO>> listTools(@RequestParam(required = false) ToolCategory category) {
        List<ToolDTO> tools = (category != null)
            ? toolService.findByCategory(category)
            : toolService.findAll();
        return ResponseEntity.ok(tools);
    }

    @PostMapping
    public ResponseEntity<ToolDTO> createTool(@Valid @RequestBody ToolCreateDTO dto) {
        ToolDTO created = toolService.createTool(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(created.id())
            .toUri();
        return ResponseEntity.created(location).body(created);
    }
}
