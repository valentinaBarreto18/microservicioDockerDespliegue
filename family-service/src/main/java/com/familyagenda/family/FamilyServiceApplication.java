package com.familyagenda.family;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class FamilyServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FamilyServiceApplication.class, args);
        log.info("🚀 Family Service iniciado en http://localhost:8081");
        log.info("📋 Endpoints disponibles:");
        log.info("   - GET    /families");
        log.info("   - POST   /families");
        log.info("   - GET    /families/{id}");
        log.info("   - PUT    /families/{id}");
        log.info("   - DELETE /families/{id}");
        log.info("   - GET    /members");
        log.info("   - POST   /members");
        log.info("   - GET    /members/family/{familyId}");
    }
}