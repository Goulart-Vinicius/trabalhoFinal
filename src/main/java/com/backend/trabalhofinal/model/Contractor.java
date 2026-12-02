package com.backend.trabalhofinal.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "contractors")
@DiscriminatorValue("CONTRACTOR")
@PrimaryKeyJoinColumn(name = "id")
public class Contractor extends User {

    @Column(name = "property_name", length = 150)
    private String propertyName;

    @Column(length = 150)
    private String location;

    @Override
    public String getRole() {
        return "ROLE_CONTRACTOR";
    }
}
