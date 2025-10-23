package com.familyagenda.family.service;

import com.familyagenda.family.model.Family;
import com.familyagenda.family.repository.FamilyRepository;
import com.familyagenda.family.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class FamilyService {

    private final FamilyRepository familyRepository;
    private final MemberRepository memberRepository;

    public Flux<Family> getAllFamilies() {
        log.info("Obteniendo todas las familias");
        return familyRepository.findAll()
                .doOnNext(family -> log.debug("Familia encontrada: {}", family.name()))
                .doOnComplete(() -> log.info("Todas las familias obtenidas"));
    }

    public Mono<Family> getFamilyById(Long id) {
        log.info("Buscando familia con ID: {}", id);
        return familyRepository.findById(id)
                .doOnSuccess(family -> {
                    if (family != null) {
                        log.info("Familia encontrada: {}", family.name());
                    } else {
                        log.warn("Familia no encontrada con ID: {}", id);
                    }
                });
    }

    public Mono<Family> createFamily(Family family) {
        log.info("Creando nueva familia: {}", family.name());
        return familyRepository.save(family)
                .doOnSuccess(saved -> log.info("Familia creada con ID: {}", saved.id()));
    }

    public Mono<Family> updateFamily(Long id, Family family) {
        log.info("Actualizando familia con ID: {}", id);
        return familyRepository.findById(id)
                .flatMap(existing -> {
                    Family updated = existing.withUpdates(family.name(), family.description());
                    return familyRepository.save(updated);
                })
                .doOnSuccess(updated -> log.info("Familia actualizada: {}", updated.name()))
                .switchIfEmpty(Mono.error(new RuntimeException("Familia no encontrada con ID: " + id)));
    }

    @Transactional
    public Mono<Void> deleteFamily(Long id) {
        log.info("Eliminando familia con ID: {}", id);
        return familyRepository.findById(id)
                .flatMap(family ->
                        memberRepository.deleteAll(memberRepository.findByFamilyId(id))
                                .then(familyRepository.delete(family))
                )
                .doOnSuccess(v -> log.info("Familia eliminada con ID: {}", id))
                .switchIfEmpty(Mono.error(new RuntimeException("Familia no encontrada con ID: " + id)));
    }

    public Flux<Family> searchFamiliesByName(String name) {
        log.info("Buscando familias con nombre: {}", name);
        return familyRepository.findByNameContainingIgnoreCase(name)
                .doOnNext(family -> log.debug("Familia encontrada: {}", family.name()));
    }

    public Mono<Long> countFamilies() {
        return familyRepository.countAll();
    }
}