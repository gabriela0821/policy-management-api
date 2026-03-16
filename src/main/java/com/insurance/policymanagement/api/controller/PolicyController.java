package com.insurance.policymanagement.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.insurance.policymanagement.application.dto.request.PolicyDtoRequest;
import com.insurance.policymanagement.application.dto.request.RiskDtoRequest;
import com.insurance.policymanagement.application.dto.response.PolicyDtoResponse;
import com.insurance.policymanagement.application.dto.response.RiskDtoResponse;
import com.insurance.policymanagement.application.service.PolicyService;
import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/polizas")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyService policyService;
    
    @PostMapping("/crear")
    @Operation(summary = "Crear poliza", description = "Registra una nueva poliza en el sistema.")
    public ResponseEntity<PolicyDtoResponse> create(@RequestBody PolicyDtoRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(policyService.create(dto));
    }

    @GetMapping
    @Operation(summary = "Consultar polizas por tipo o estado", description = "Retorna una lista de polizas filtradas por su tipo (INDIVIDUAL o COLECTIVA) y su estado actual (ACTIVA, RENOVADA, CANCELADA)")
    public ResponseEntity<List<PolicyDtoResponse>> findByTypeAndStatus(
            @RequestParam PolicyType type,
            @RequestParam PolicyStatus status) {
        return ResponseEntity.ok(policyService.findByTypeAndStatus(type, status));
    }

    @GetMapping("/{id}/riesgos")
    @Operation(summary = "Listar riesgos de una poliza", description = "Obtiene todos los riesgos asociados a una poliza por su ID.")
    public ResponseEntity<List<RiskDtoResponse>> findRisks(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.findRisksByPolicyId(id));
    }

    @PostMapping("/{id}/renovar")
    @Operation(summary = "Renovar poliza", description = "Extiende la vigencia de una poliza existente y actualiza su fecha de vencimiento.")
    public ResponseEntity<PolicyDtoResponse> renew(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.renew(id));
    }

    @PostMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar poliza", description = "Cambia el estado de la poliza a CANCELADA.")
    public ResponseEntity<PolicyDtoResponse> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.cancel(id));
    }

    @PostMapping("/{id}/riesgos")
    @Operation(summary = "Agregar riesgo a poliza", description = "Crea y asocia un nuevo riesgo a una poliza activa.")
    public ResponseEntity<RiskDtoResponse> addRisk(@RequestBody @Valid RiskDtoRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(policyService.addRisk(dto));
    }
}


