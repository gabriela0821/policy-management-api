package com.insurance.policymanagement.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/core-mock")
public class CoreMockController {
    
    public record CoreEventDto (
        String evento,
        Long polizaId
    ){}

    @PostMapping("/evento")
    public ResponseEntity<Void> evento(@RequestBody CoreEventDto dto) {
        log.info("Evento enviado al CORE: evento={}, polizaId={}", dto.evento(), dto.polizaId());
        return ResponseEntity.ok().build();
    }
}