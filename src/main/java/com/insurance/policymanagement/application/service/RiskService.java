package com.insurance.policymanagement.application.service;

import com.insurance.policymanagement.application.dto.response.RiskDtoResponse;

public interface RiskService {

    public RiskDtoResponse cancelRisk(Long riskId);
}
