package com.familyagenda.event.repository;

import com.familyagenda.event.model.Event;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Repository
public interface EventRepository extends ReactiveCrudRepository<Event, Long> {

    Flux<Event> findByFamilyId(Long familyId);

    Flux<Event> findByFamilyIdAndIsCompleted(Long familyId, Boolean isCompleted);

    Flux<Event> findByEventType(String eventType);

    @Query("SELECT * FROM events WHERE event_date BETWEEN :startDate AND :endDate ORDER BY event_date")
    Flux<Event> findByEventDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT * FROM events WHERE family_id = :familyId AND event_date BETWEEN :startDate AND :endDate ORDER BY event_date")
    Flux<Event> findByFamilyIdAndEventDateBetween(Long familyId, LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT * FROM events WHERE is_reminder = true AND is_completed = false AND event_date > :now ORDER BY event_date")
    Flux<Event> findUpcomingReminders(LocalDateTime now);

    @Query("SELECT * FROM events WHERE family_id = :familyId AND is_reminder = true AND is_completed = false ORDER BY event_date")
    Flux<Event> findRemindersByFamilyId(Long familyId);

    @Query("SELECT COUNT(*) FROM events WHERE family_id = :familyId")
    Mono<Long> countByFamilyId(Long familyId);
}