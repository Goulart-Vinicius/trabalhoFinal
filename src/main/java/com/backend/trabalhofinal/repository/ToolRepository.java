package com.backend.trabalhofinal.repository;

import com.backend.trabalhofinal.model.Tool;
import com.backend.trabalhofinal.model.enums.ToolCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ToolRepository extends JpaRepository<Tool, Long> {

    List<Tool> findByCategory(ToolCategory category);
}
