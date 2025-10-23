package com.familyagenda.family.service;

import com.familyagenda.family.model.Member;
import com.familyagenda.family.repository.MemberRepository;
import com.familyagenda.family.repository.FamilyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberService {

    private final MemberRepository memberRepository;
    private final FamilyRepository familyRepository;

    public Flux<Member> getAllMembers() {
        log.info("Obteniendo todos los miembros");
        return memberRepository.findAll()
                .doOnNext(member -> log.debug("Miembro encontrado: {}", member.name()));
    }

    public Mono<Member> getMemberById(Long id) {
        log.info("Buscando miembro con ID: {}", id);
        return memberRepository.findById(id)
                .doOnSuccess(member -> {
                    if (member != null) {
                        log.info("Miembro encontrado: {}", member.name());
                    } else {
                        log.warn("Miembro no encontrado con ID: {}", id);
                    }
                });
    }

    public Flux<Member> getMembersByFamilyId(Long familyId) {
        log.info("Obteniendo miembros de la familia con ID: {}", familyId);
        return memberRepository.findByFamilyId(familyId)
                .doOnNext(member -> log.debug("Miembro encontrado: {}", member.name()));
    }

    public Mono<Member> createMember(Member member) {
        log.info("Creando nuevo miembro: {}", member.name());
        return familyRepository.findById(member.familyId())
                .switchIfEmpty(Mono.error(new RuntimeException("Familia no encontrada con ID: " + member.familyId())))
                .then(memberRepository.save(member))
                .doOnSuccess(saved -> log.info("Miembro creado con ID: {}", saved.id()));
    }

    public Mono<Member> updateMember(Long id, Member member) {
        log.info("Actualizando miembro con ID: {}", id);
        return memberRepository.findById(id)
                .flatMap(existing -> {
                    Member updated = existing.withUpdates(
                            member.name(),
                            member.relationship(),
                            member.birthDate(),
                            member.email(),
                            member.phone()
                    );
                    return memberRepository.save(updated);
                })
                .doOnSuccess(updated -> log.info("Miembro actualizado: {}", updated.name()))
                .switchIfEmpty(Mono.error(new RuntimeException("Miembro no encontrado con ID: " + id)));
    }

    public Mono<Void> deleteMember(Long id) {
        log.info("Eliminando miembro con ID: {}", id);
        return memberRepository.findById(id)
                .flatMap(memberRepository::delete)
                .doOnSuccess(v -> log.info("Miembro eliminado con ID: {}", id))
                .switchIfEmpty(Mono.error(new RuntimeException("Miembro no encontrado con ID: " + id)));
    }

    public Flux<Member> searchMembersByName(String name) {
        log.info("Buscando miembros con nombre: {}", name);
        return memberRepository.findByNameContainingIgnoreCase(name)
                .doOnNext(member -> log.debug("Miembro encontrado: {}", member.name()));
    }

    public Flux<Member> getMembersByRelationship(Long familyId, String relationship) {
        log.info("Buscando miembros de familia {} con relación: {}", familyId, relationship);
        return memberRepository.findByFamilyIdAndRelationship(familyId, relationship);
    }

    public Mono<Long> countMembersByFamily(Long familyId) {
        return memberRepository.countByFamilyId(familyId);
    }
}