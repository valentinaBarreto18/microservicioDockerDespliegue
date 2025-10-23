package com.familyagenda.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
        log.info("🚀 API Gateway iniciado en http://localhost:8080");
        log.info("📡 Rutas disponibles:");
        log.info("   - Family Service: http://localhost:8080/api/families");
        log.info("   - Event Service: http://localhost:8080/api/events");
    }
}