package com.familyagenda.family.repository;

import com.familyagenda.family.model.Family;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface FamilyRepository extends ReactiveCrudRepository<Family, Long> {

    Flux<Family> findByNameContainingIgnoreCase(String name);

    @Query("SELECT * FROM families WHERE LOWER(name) = LOWER(:name)")
    Mono<Family> findByNameIgnoreCase(String name);

    @Query("SELECT COUNT(*) FROM families")
    Mono<Long> countAll();
}