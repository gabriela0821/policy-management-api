package com.insurance.policymanagement.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PolicyDtoResponse {
    private Long id;
    private PolicyType type;
    private PolicyStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal monthlyRent;
    private Integer termMonths;
}
