package com.insurance.policymanagement.application.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record RiskDtoRequest (
    @NotNull(message = "El Id de poliza es requerido")
    Long policyId,

    @NotBlank(message = "La dirección de la propiedad es obligatoria")
    String propertyAddress,

    @NotBlank(message = "El nombre del inquilino es obligatorio")
    String tenantName,

    @NotBlank(message = "El nombre del propietario es obligatorio")
    String landlordName
) {}
