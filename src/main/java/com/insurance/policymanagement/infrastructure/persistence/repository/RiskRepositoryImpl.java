package com.insurance.policymanagement.infrastructure.persistence.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.insurance.policymanagement.domain.model.Risk;
import com.insurance.policymanagement.domain.repository.RiskRepository;
import com.insurance.policymanagement.infrastructure.persistence.mapper.RiskMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class RiskRepositoryImpl implements RiskRepository {

    private final JpaRiskRepository jpaRepository;
    private final RiskMapper riskMapper;

    @Override
    public Optional<Risk> findById(Long id) {
        return jpaRepository.findById(id).map(riskMapper::toDomain);
    }

    @Override
    public Risk save(Risk risk) {
        return riskMapper.toDomain(jpaRepository.save(riskMapper.toEntity(risk)));
    }
}
