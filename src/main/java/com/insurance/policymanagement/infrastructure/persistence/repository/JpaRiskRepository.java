package com.insurance.policymanagement.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.policymanagement.infrastructure.persistence.entity.RiskEntity;

public interface JpaRiskRepository extends JpaRepository<RiskEntity, Long> {

}