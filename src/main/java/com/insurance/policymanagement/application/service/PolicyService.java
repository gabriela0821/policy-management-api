package com.insurance.policymanagement.application.service;

import java.util.List;

import com.insurance.policymanagement.application.dto.request.PolicyDtoRequest;
import com.insurance.policymanagement.application.dto.request.RiskDtoRequest;
import com.insurance.policymanagement.application.dto.response.PolicyDtoResponse;
import com.insurance.policymanagement.application.dto.response.RiskDtoResponse;
import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;

public interface PolicyService {
    PolicyDtoResponse create(PolicyDtoRequest dto);
    List<PolicyDtoResponse> findByTypeAndStatus(PolicyType type, PolicyStatus status);
    List<RiskDtoResponse> findRisksByPolicyId(Long policyId);
    PolicyDtoResponse renew(Long policyId);
    PolicyDtoResponse cancel(Long policyId);
    RiskDtoResponse addRisk(RiskDtoRequest dto);
}
