package com.insurance.policymanagement.domain.repository;

import java.util.Optional;

import com.insurance.policymanagement.domain.model.Risk;

public interface RiskRepository{
    Optional<Risk> findById(Long id);
    Risk save(Risk risk);
}