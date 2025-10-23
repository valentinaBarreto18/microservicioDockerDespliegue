package com.familyagenda.family.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Table("members")
public record Member(
        @Id
        Long id,

        @NotNull(message = "El ID de la familia es obligatorio")
        Long familyId,

        @NotBlank(message = "El nombre del miembro es obligatorio")
        String name,

        String relationship,

        LocalDate birthDate,

        @Email(message = "El email debe ser válido")
        String email,

        String phone,

        LocalDateTime createdAt
) {
    // Constructor para crear nuevo miembro (sin ID)
    public Member(Long familyId, String name, String relationship,
                  LocalDate birthDate, String email, String phone) {
        this(null, familyId, name, relationship, birthDate, email, phone, LocalDateTime.now());
    }

    // Constructor para actualizar miembro
    public Member withId(Long id) {
        return new Member(id, familyId, name, relationship, birthDate, email, phone, createdAt);
    }

    // Constructor para actualizar datos
    public Member withUpdates(String name, String relationship, LocalDate birthDate,
                              String email, String phone) {
        return new Member(id, familyId, name, relationship, birthDate, email, phone, createdAt);
    }
}