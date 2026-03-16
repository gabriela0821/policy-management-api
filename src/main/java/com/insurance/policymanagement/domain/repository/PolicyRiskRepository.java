package com.insurance.policymanagement.domain.repository;

import java.util.List;

import com.insurance.policymanagement.domain.model.PolicyRisk;

public interface PolicyRiskRepository{

    List<PolicyRisk> findByPolicyId(Long policyId);
    List<PolicyRisk> findByRiskId(Long riskId);
    PolicyRisk save(PolicyRisk policyRisk);
    void deactivateAllByPolicyId(Long policyId);

}