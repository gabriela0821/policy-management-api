package com.insurance.policymanagement.domain.repository;

import java.util.List;
import java.util.Optional;

import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;
import com.insurance.policymanagement.domain.model.Policy;

public interface PolicyRepository{
    List<Policy> findByTypeAndStatus(PolicyType type, PolicyStatus status);
    Optional<Policy> findById(Long id);
    Policy save(Policy policy);
}