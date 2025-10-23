package com.familyagenda.event.controller;

import com.familyagenda.event.model.Event;
import com.familyagenda.event.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
@Slf4j
public class EventController {

    private final EventService eventService;

    @GetMapping
    public Flux<Event> getAllEvents() {
        log.info("GET /events - Obtener todos los eventos");
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Event>> getEventById(@PathVariable Long id) {
        log.info("GET /events/{} - Obtener evento por ID", id);
        return eventService.getEventById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/family/{familyId}")
    public Flux<Event> getEventsByFamilyId(@PathVariable Long familyId) {
        log.info("GET /events/family/{} - Obtener eventos por familia", familyId);
        return eventService.getEventsByFamilyId(familyId);
    }

    @GetMapping("/family/{familyId}/completed/{completed}")
    public Flux<Event> getEventsByFamilyIdAndCompleted(
            @PathVariable Long familyId,
            @PathVariable Boolean completed) {
        log.info("GET /events/family/{}/completed/{} - Filtrar por completado", familyId, completed);
        return eventService.getEventsByFamilyIdAndCompleted(familyId, completed);
    }

    @GetMapping("/type/{eventType}")
    public Flux<Event> getEventsByType(@PathVariable String eventType) {
        log.info("GET /events/type/{} - Obtener eventos por tipo", eventType);
        return eventService.getEventsByType(eventType);
    }

    @GetMapping("/date-range")
    public Flux<Event> getEventsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        log.info("GET /events/date-range - Eventos entre {} y {}", startDate, endDate);
        return eventService.getEventsByDateRange(startDate, endDate);
    }

    @GetMapping("/family/{familyId}/date-range")
    public Flux<Event> getEventsByFamilyAndDateRange(
            @PathVariable Long familyId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        log.info("GET /events/family/{}/date-range - Eventos de familia entre fechas", familyId);
        return eventService.getEventsByFamilyAndDateRange(familyId, startDate, endDate);
    }

    @GetMapping("/reminders")
    public Flux<Event> getUpcomingReminders() {
        log.info("GET /events/reminders - Obtener recordatorios próximos");
        return eventService.getUpcomingReminders();
    }

    @GetMapping("/reminders/family/{familyId}")
    public Flux<Event> getRemindersByFamilyId(@PathVariable Long familyId) {
        log.info("GET /events/reminders/family/{} - Recordatorios de familia", familyId);
        return eventService.getRemindersByFamilyId(familyId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Event> createEvent(@Valid @RequestBody Event event) {
        log.info("POST /events - Crear nuevo evento: {}", event.title());
        return eventService.createEvent(event);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Event>> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody Event event) {
        log.info("PUT /events/{} - Actualizar evento", id);
        return eventService.updateEvent(id, event)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @PatchMapping("/{id}/complete")
    public Mono<ResponseEntity<Event>> markEventAsCompleted(@PathVariable Long id) {
        log.info("PATCH /events/{}/complete - Marcar como completado", id);
        return eventService.markEventAsCompleted(id)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteEvent(@PathVariable Long id) {
        log.info("DELETE /events/{} - Eliminar evento", id);
        return eventService.deleteEvent(id)
                .onErrorResume(e -> {
                    log.error("Error eliminando evento: {}", e.getMessage());
                    return Mono.empty();
                });
    }

    @GetMapping("/family/{familyId}/count")
    public Mono<Long> countEventsByFamily(@PathVariable Long familyId) {
        log.info("GET /events/family/{}/count - Contar eventos", familyId);
        return eventService.countEventsByFamily(familyId);
    }
}