package com.familyagenda.family.controller;

import com.familyagenda.family.model.Family;
import com.familyagenda.family.service.FamilyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/families")
@RequiredArgsConstructor
@Slf4j
public class FamilyController {

    private final FamilyService familyService;

    @GetMapping
    public Flux<Family> getAllFamilies() {
        log.info("GET /families - Obtener todas las familias");
        return familyService.getAllFamilies();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Family>> getFamilyById(@PathVariable Long id) {
        log.info("GET /families/{} - Obtener familia por ID", id);
        return familyService.getFamilyById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Family> createFamily(@Valid @RequestBody Family family) {
        log.info("POST /families - Crear nueva familia: {}", family.name());
        return familyService.createFamily(family);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Family>> updateFamily(
            @PathVariable Long id,
            @Valid @RequestBody Family family) {
        log.info("PUT /families/{} - Actualizar familia", id);
        return familyService.updateFamily(id, family)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteFamily(@PathVariable Long id) {
        log.info("DELETE /families/{} - Eliminar familia", id);
        return familyService.deleteFamily(id)
                .onErrorResume(e -> {
                    log.error("Error eliminando familia: {}", e.getMessage());
                    return Mono.empty();
                });
    }

    @GetMapping("/search")
    public Flux<Family> searchFamilies(@RequestParam String name) {
        log.info("GET /families/search?name={} - Buscar familias", name);
        return familyService.searchFamiliesByName(name);
    }

    @GetMapping("/count")
    public Mono<Long> countFamilies() {
        log.info("GET /families/count - Contar familias");
        return familyService.countFamilies();
    }
}