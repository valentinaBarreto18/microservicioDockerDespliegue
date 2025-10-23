package com.familyagenda.event.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Table("events")
public record Event(
        @Id
        Long id,

        @NotNull(message = "El ID de la familia es obligatorio")
        Long familyId,

        @NotBlank(message = "El título del evento es obligatorio")
        String title,

        String description,

        @NotNull(message = "La fecha del evento es obligatoria")
        LocalDateTime eventDate,

        String location,

        String eventType,

        Boolean isReminder,

        Integer reminderMinutesBefore,

        Boolean isCompleted,

        LocalDateTime createdAt,

        LocalDateTime updatedAt
) {
    // Constructor para crear nuevo evento (sin ID)
    public Event(Long familyId, String title, String description, LocalDateTime eventDate,
                 String location, String eventType, Boolean isReminder, Integer reminderMinutesBefore) {
        this(null, familyId, title, description, eventDate, location, eventType,
                isReminder != null ? isReminder : false,
                reminderMinutesBefore != null ? reminderMinutesBefore : 30,
                false, LocalDateTime.now(), LocalDateTime.now());
    }

    // Constructor para actualizar evento
    public Event withId(Long id) {
        return new Event(id, familyId, title, description, eventDate, location,
                eventType, isReminder, reminderMinutesBefore, isCompleted,
                createdAt, LocalDateTime.now());
    }

    // Constructor para actualizar datos
    public Event withUpdates(String title, String description, LocalDateTime eventDate,
                             String location, String eventType, Boolean isReminder,
                             Integer reminderMinutesBefore, Boolean isCompleted) {
        return new Event(id, familyId, title, description, eventDate, location,
                eventType, isReminder, reminderMinutesBefore, isCompleted,
                createdAt, LocalDateTime.now());
    }

    // Constructor para marcar como completado
    public Event markAsCompleted() {
        return new Event(id, familyId, title, description, eventDate, location,
                eventType, isReminder, reminderMinutesBefore, true,
                createdAt, LocalDateTime.now());
    }
}