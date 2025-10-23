package com.familyagenda.family.controller;

import com.familyagenda.family.model.Member;
import com.familyagenda.family.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
@Slf4j
public class MemberController {

    private final MemberService memberService;

    @GetMapping
    public Flux<Member> getAllMembers() {
        log.info("GET /members - Obtener todos los miembros");
        return memberService.getAllMembers();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Member>> getMemberById(@PathVariable Long id) {
        log.info("GET /members/{} - Obtener miembro por ID", id);
        return memberService.getMemberById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/family/{familyId}")
    public Flux<Member> getMembersByFamilyId(@PathVariable Long familyId) {
        log.info("GET /members/family/{} - Obtener miembros por familia", familyId);
        return memberService.getMembersByFamilyId(familyId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Member> createMember(@Valid @RequestBody Member member) {
        log.info("POST /members - Crear nuevo miembro: {}", member.name());
        return memberService.createMember(member)
                .onErrorResume(e -> {
                    log.error("Error creando miembro: {}", e.getMessage());
                    return Mono.error(e);
                });
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Member>> updateMember(
            @PathVariable Long id,
            @Valid @RequestBody Member member) {
        log.info("PUT /members/{} - Actualizar miembro", id);
        return memberService.updateMember(id, member)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteMember(@PathVariable Long id) {
        log.info("DELETE /members/{} - Eliminar miembro", id);
        return memberService.deleteMember(id)
                .onErrorResume(e -> {
                    log.error("Error eliminando miembro: {}", e.getMessage());
                    return Mono.empty();
                });
    }

    @GetMapping("/search")
    public Flux<Member> searchMembers(@RequestParam String name) {
        log.info("GET /members/search?name={} - Buscar miembros", name);
        return memberService.searchMembersByName(name);
    }

    @GetMapping("/family/{familyId}/relationship/{relationship}")
    public Flux<Member> getMembersByRelationship(
            @PathVariable Long familyId,
            @PathVariable String relationship) {
        log.info("GET /members/family/{}/relationship/{} - Buscar por relación", familyId, relationship);
        return memberService.getMembersByRelationship(familyId, relationship);
    }

    @GetMapping("/family/{familyId}/count")
    public Mono<Long> countMembersByFamily(@PathVariable Long familyId) {
        log.info("GET /members/family/{}/count - Contar miembros", familyId);
        return memberService.countMembersByFamily(familyId);
    }
}