package com.insurance.policymanagement.application.mapper;

import org.springframework.stereotype.Component;

import com.insurance.policymanagement.application.dto.response.RiskDtoResponse;
import com.insurance.policymanagement.domain.model.Risk;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RiskDtoMapper {
    public RiskDtoResponse toRiskDtoResponse(Risk risk) {
        return RiskDtoResponse.builder()
                .id(risk.getId())
                .propertyAddress(risk.getPropertyAddress())
                .tenantName(risk.getTenantName())
                .landlordName(risk.getLandlordName())
                .status(risk.getStatus())
                .build();
    }
}
