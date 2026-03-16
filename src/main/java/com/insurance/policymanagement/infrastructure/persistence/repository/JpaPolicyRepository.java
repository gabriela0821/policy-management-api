package com.insurance.policymanagement.infrastructure.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;
import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyEntity;

public interface JpaPolicyRepository extends JpaRepository<PolicyEntity, Long> {
    
    List<PolicyEntity> findByTypeAndStatus(PolicyType type, PolicyStatus status);
}