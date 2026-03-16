package com.insurance.policymanagement.application.mapper;

import org.springframework.stereotype.Component;

import com.insurance.policymanagement.application.dto.response.PolicyDtoResponse;
import com.insurance.policymanagement.domain.model.Policy;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PolicyDtoMapper {

    public PolicyDtoResponse toPolicyDtoResponse(Policy policy) {
        return PolicyDtoResponse.builder()
                .id(policy.getId())
                .type(policy.getType())
                .status(policy.getStatus())
                .startDate(policy.getStartDate())
                .endDate(policy.getEndDate())
                .monthlyRent(policy.getMonthlyRent())
                .termMonths(policy.getTermMonths())
                .build();
    }
}
