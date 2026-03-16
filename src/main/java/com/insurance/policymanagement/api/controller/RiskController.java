package com.insurance.policymanagement.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insurance.policymanagement.application.dto.response.RiskDtoResponse;
import com.insurance.policymanagement.application.service.RiskService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/riesgos")
public class RiskController {

    private final RiskService riskService;

    public RiskController(RiskService riskService) {
        this.riskService = riskService;
    }

    @PostMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar riesgo", description = "Cambia el estado de un riesgo especifico a CANCELADO mediante su ID.")
    public ResponseEntity<RiskDtoResponse> cancelRisk(@PathVariable Long id) {
        return ResponseEntity.ok(riskService.cancelRisk(id));
    }
}
