package com.familyagenda.event.service;

import com.familyagenda.event.model.Event;
import com.familyagenda.event.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventService {

    private final EventRepository eventRepository;

    public Flux<Event> getAllEvents() {
        log.info("Obteniendo todos los eventos");
        return eventRepository.findAll()
                .doOnNext(event -> log.debug("Evento encontrado: {}", event.title()));
    }

    public Mono<Event> getEventById(Long id) {
        log.info("Buscando evento con ID: {}", id);
        return eventRepository.findById(id)
                .doOnSuccess(event -> {
                    if (event != null) {
                        log.info("Evento encontrado: {}", event.title());
                    } else {
                        log.warn("Evento no encontrado con ID: {}", id);
                    }
                });
    }

    public Flux<Event> getEventsByFamilyId(Long familyId) {
        log.info("Obteniendo eventos de la familia con ID: {}", familyId);
        return eventRepository.findByFamilyId(familyId)
                .doOnNext(event -> log.debug("Evento encontrado: {}", event.title()));
    }

    public Flux<Event> getEventsByFamilyIdAndCompleted(Long familyId, Boolean completed) {
        log.info("Obteniendo eventos de familia {} con estado completado: {}", familyId, completed);
        return eventRepository.findByFamilyIdAndIsCompleted(familyId, completed);
    }

    public Flux<Event> getEventsByType(String eventType) {
        log.info("Obteniendo eventos de tipo: {}", eventType);
        return eventRepository.findByEventType(eventType);
    }

    public Flux<Event> getEventsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Obteniendo eventos entre {} y {}", startDate, endDate);
        return eventRepository.findByEventDateBetween(startDate, endDate)
                .doOnNext(event -> log.debug("Evento encontrado: {}", event.title()));
    }

    public Flux<Event> getEventsByFamilyAndDateRange(Long familyId, LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Obteniendo eventos de familia {} entre {} y {}", familyId, startDate, endDate);
        return eventRepository.findByFamilyIdAndEventDateBetween(familyId, startDate, endDate);
    }

    public Flux<Event> getUpcomingReminders() {
        log.info("Obteniendo recordatorios próximos");
        return eventRepository.findUpcomingReminders(LocalDateTime.now())
                .doOnNext(event -> log.debug("Recordatorio: {}", event.title()));
    }

    public Flux<Event> getRemindersByFamilyId(Long familyId) {
        log.info("Obteniendo recordatorios de la familia: {}", familyId);
        return eventRepository.findRemindersByFamilyId(familyId);
    }

    public Mono<Event> createEvent(Event event) {
        log.info("Creando nuevo evento: {}", event.title());
        return eventRepository.save(event)
                .doOnSuccess(saved -> log.info("Evento creado con ID: {}", saved.id()));
    }

    public Mono<Event> updateEvent(Long id, Event event) {
        log.info("Actualizando evento con ID: {}", id);
        return eventRepository.findById(id)
                .flatMap(existing -> {
                    Event updated = existing.withUpdates(
                            event.title(),
                            event.description(),
                            event.eventDate(),
                            event.location(),
                            event.eventType(),
                            event.isReminder(),
                            event.reminderMinutesBefore(),
                            event.isCompleted()
                    );
                    return eventRepository.save(updated);
                })
                .doOnSuccess(updated -> log.info("Evento actualizado: {}", updated.title()))
                .switchIfEmpty(Mono.error(new RuntimeException("Evento no encontrado con ID: " + id)));
    }

    public Mono<Event> markEventAsCompleted(Long id) {
        log.info("Marcando evento como completado: {}", id);
        return eventRepository.findById(id)
                .flatMap(existing -> eventRepository.save(existing.markAsCompleted()))
                .doOnSuccess(updated -> log.info("Evento marcado como completado: {}", updated.title()))
                .switchIfEmpty(Mono.error(new RuntimeException("Evento no encontrado con ID: " + id)));
    }

    public Mono<Void> deleteEvent(Long id) {
        log.info("Eliminando evento con ID: {}", id);
        return eventRepository.findById(id)
                .flatMap(eventRepository::delete)
                .doOnSuccess(v -> log.info("Evento eliminado con ID: {}", id))
                .switchIfEmpty(Mono.error(new RuntimeException("Evento no encontrado con ID: " + id)));
    }

    public Mono<Long> countEventsByFamily(Long familyId) {
        return eventRepository.countByFamilyId(familyId);
    }
}