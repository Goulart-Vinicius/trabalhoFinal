package com.backend.trabalhofinal.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "workers")
@DiscriminatorValue("WORKER")
@PrimaryKeyJoinColumn(name = "id")
public class Worker extends User {

    @Column(length = 255)
    private String specialties;

    @Column(name = "daily_rate", precision = 10, scale = 2)
    private BigDecimal dailyRate;

    @Column(nullable = false)
    @Builder.Default
    private Boolean available = true;

    @ManyToMany
    @JoinTable(
        name = "worker_tools",
        joinColumns = @JoinColumn(name = "worker_id"),
        inverseJoinColumns = @JoinColumn(name = "tool_id")
    )
    @Builder.Default
    private Set<Tool> tools = new HashSet<>();

    @Override
    public String getRole() {
        return "ROLE_WORKER";
    }
}
