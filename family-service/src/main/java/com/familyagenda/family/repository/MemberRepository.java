package com.familyagenda.family.repository;

import com.familyagenda.family.model.Member;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface MemberRepository extends ReactiveCrudRepository<Member, Long> {

    Flux<Member> findByFamilyId(Long familyId);

    Flux<Member> findByNameContainingIgnoreCase(String name);

    Flux<Member> findByFamilyIdAndRelationship(Long familyId, String relationship);

    @Query("SELECT * FROM members WHERE email = :email")
    Mono<Member> findByEmail(String email);

    @Query("SELECT COUNT(*) FROM members WHERE family_id = :familyId")
    Mono<Long> countByFamilyId(Long familyId);
}