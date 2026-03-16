package com.insurance.policymanagement.infrastructure.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyRiskEntity;

public interface JpaPolicyRiskRepository extends JpaRepository<PolicyRiskEntity, Long> {

    List<PolicyRiskEntity> findByPolicyId(Long policyId);
    List<PolicyRiskEntity> findByRiskId(Long riskId);

}
