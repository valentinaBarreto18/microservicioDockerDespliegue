package com.familyagenda.family.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Table("families")
public record Family(
        @Id
        Long id,

        @NotBlank(message = "El nombre de la familia es obligatorio")
        String name,

        String description,

        LocalDateTime createdAt,

        LocalDateTime updatedAt
) {
    // Constructor para crear nueva familia (sin ID)
    public Family(String name, String description) {
        this(null, name, description, LocalDateTime.now(), LocalDateTime.now());
    }

    // Constructor para actualizar familia
    public Family withId(Long id) {
        return new Family(id, name, description, createdAt, LocalDateTime.now());
    }

    // Constructor para actualizar datos
    public Family withUpdates(String name, String description) {
        return new Family(id, name, description, createdAt, LocalDateTime.now());
    }
}