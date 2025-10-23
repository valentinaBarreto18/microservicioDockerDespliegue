package com.familyagenda.event;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class EventServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventServiceApplication.class, args);
        log.info("🚀 Event Service iniciado en http://localhost:8082");
        log.info("📅 Endpoints disponibles:");
        log.info("   - GET    /events");
        log.info("   - POST   /events");
        log.info("   - GET    /events/{id}");
        log.info("   - PUT    /events/{id}");
        log.info("   - DELETE /events/{id}");
        log.info("   - GET    /events/family/{familyId}");
        log.info("   - GET    /events/reminders");
    }
}