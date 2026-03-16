package com.insurance.policymanagement.infrastructure.persistence.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.insurance.policymanagement.domain.model.Policy;
import com.insurance.policymanagement.domain.model.PolicyRisk;
import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyEntity;
import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyRiskEntity;

@Component
public class PolicyMapper {
    
    private final RiskMapper riskMapper;

    public PolicyMapper(RiskMapper riskMapper) {
        this.riskMapper = riskMapper;
    }
    
    public Policy toDomain(PolicyEntity entity) {
        if (entity == null) return null;

        Policy policy = Policy.builder()
                .id(entity.getId())
                .type(entity.getType())
                .status(entity.getStatus())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .monthlyRent(entity.getMonthlyRent())
                .ipcRate(entity.getIpcRate())
                .termMonths(entity.getTermMonths())
                .build();

        if (entity.getPolicyRisks() != null) {
            policy.setPolicyRisks(
                entity.getPolicyRisks().stream()
                    .map(this::policyRiskToDomain)
                    .collect(Collectors.toList())
            );
        }

        return policy;
    }

    public PolicyEntity toEntity(Policy policy) {
        if (policy == null) return null;

        PolicyEntity entity = new PolicyEntity();
        entity.setId(policy.getId());
        entity.setType(policy.getType());
        entity.setStatus(policy.getStatus());
        entity.setStartDate(policy.getStartDate());
        entity.setEndDate(policy.getEndDate());
        entity.setMonthlyRent(policy.getMonthlyRent());
        entity.setIpcRate(policy.getIpcRate());
        entity.setTermMonths(policy.getTermMonths());

        if (policy.getPolicyRisks() != null) {
                entity.setPolicyRisks(
                    policy.getPolicyRisks().stream()
                        .map(pr -> policyRiskToEntity(pr, entity))
                        .collect(Collectors.toList())
                );
        }

        return entity;
    }

    private PolicyRisk policyRiskToDomain(PolicyRiskEntity entity) {
        if (entity == null) return null;

        PolicyRisk pr = new PolicyRisk();
        pr.setId(entity.getId());
        pr.setActive(entity.isActive());
        pr.setRisk(riskMapper.toDomain(entity.getRisk()));
        return pr;
    }

    private PolicyRiskEntity policyRiskToEntity(PolicyRisk domain, PolicyEntity policyEntity) {
        if (domain == null) return null;

        PolicyRiskEntity entity = new PolicyRiskEntity();
        entity.setId(domain.getId());
        entity.setActive(domain.isActive());
        entity.setPolicy(policyEntity);
        entity.setRisk(riskMapper.toEntity(domain.getRisk()));
        return entity;
    }

}
