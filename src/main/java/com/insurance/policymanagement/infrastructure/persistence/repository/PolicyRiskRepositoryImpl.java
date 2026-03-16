package com.insurance.policymanagement.infrastructure.persistence.repository;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.insurance.policymanagement.domain.model.Policy;
import com.insurance.policymanagement.domain.model.PolicyRisk;
import com.insurance.policymanagement.domain.model.Risk;
import com.insurance.policymanagement.domain.repository.PolicyRiskRepository;
import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyEntity;
import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyRiskEntity;
import com.insurance.policymanagement.infrastructure.persistence.entity.RiskEntity;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class PolicyRiskRepositoryImpl implements PolicyRiskRepository {

    private final JpaPolicyRiskRepository jpaRepository;
    private final JpaPolicyRepository jpaPolicyRepository;
    private final JpaRiskRepository jpaRiskRepository;

    @Override
    public List<PolicyRisk> findByPolicyId(Long policyId) {
        return jpaRepository.findByPolicyId(policyId)
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<PolicyRisk> findByRiskId(Long riskId) {
        return jpaRepository.findByRiskId(riskId)
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public PolicyRisk save(PolicyRisk domain) {
        PolicyRiskEntity entity = new PolicyRiskEntity();
        entity.setId(domain.getId());
        entity.setActive(domain.isActive());

        PolicyEntity policyEntity = jpaPolicyRepository.findById(domain.getPolicy().getId())
            .orElseThrow(() -> new EntityNotFoundException("Poliza no encontrada"));
        RiskEntity riskEntity = jpaRiskRepository.findById(domain.getRisk().getId())
            .orElseThrow(() -> new EntityNotFoundException("Riesgo no encontrado"));

        entity.setPolicy(policyEntity);
        entity.setRisk(riskEntity);

        return toDomain(jpaRepository.save(entity));
    }

    @Override
    @Transactional
    public void deactivateAllByPolicyId(Long policyId) {
        List<PolicyRiskEntity> entities = jpaRepository.findByPolicyId(policyId);
        entities.forEach(e -> e.setActive(false));
        jpaRepository.saveAll(entities);
    }

    private PolicyRisk toDomain(PolicyRiskEntity entity) {
        PolicyRisk pr = new PolicyRisk();
        pr.setId(entity.getId());
        pr.setActive(entity.isActive());
        
        if (entity.getPolicy() != null) {
            Policy policy = new Policy();
            policy.setId(entity.getPolicy().getId());
            pr.setPolicy(policy);
        }
        
        if (entity.getRisk() != null) {
            Risk risk = new Risk();
            risk.setId(entity.getRisk().getId());
            risk.setPropertyAddress(entity.getRisk().getPropertyAddress());
            risk.setTenantName(entity.getRisk().getTenantName());
            risk.setLandlordName(entity.getRisk().getLandlordName());
            risk.setStatus(entity.getRisk().getStatus());
            pr.setRisk(risk);
        }
        
        return pr;
    }
}
