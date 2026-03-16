package com.insurance.policymanagement.application.dto.response;

import com.insurance.policymanagement.domain.enums.RiskStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RiskDtoResponse {
    private Long id;
    private String propertyAddress;
    private String tenantName;
    private String landlordName;
    private RiskStatus status;
}
