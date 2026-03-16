package com.insurance.policymanagement.application.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.insurance.policymanagement.domain.enums.PolicyType;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PolicyDtoRequest(
    @NotNull(message = "El tipo de poliza es requerido")
    PolicyType type,

    @NotNull(message = "La fecha de inicio es requerida")
    @FutureOrPresent
    LocalDate startDate,

    @NotNull(message = "La renta mensual es requerida")
    @Positive
    BigDecimal monthlyRent,

    @Min(1) @Max(60)
    Integer termMonths
) {}
