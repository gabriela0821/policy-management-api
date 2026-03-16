package com.insurance.policymanagement.application.usercase;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.insurance.policymanagement.application.dto.request.PolicyDtoRequest;
import com.insurance.policymanagement.application.dto.request.RiskDtoRequest;
import com.insurance.policymanagement.application.dto.response.PolicyDtoResponse;
import com.insurance.policymanagement.application.dto.response.RiskDtoResponse;
import com.insurance.policymanagement.application.exception.BusinessException;
import com.insurance.policymanagement.application.mapper.PolicyDtoMapper;
import com.insurance.policymanagement.application.mapper.RiskDtoMapper;
import com.insurance.policymanagement.application.service.PolicyService;
import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;
import com.insurance.policymanagement.domain.enums.RiskStatus;
import com.insurance.policymanagement.domain.model.Policy;
import com.insurance.policymanagement.domain.model.PolicyRisk;
import com.insurance.policymanagement.domain.model.Risk;
import com.insurance.policymanagement.domain.repository.PolicyRepository;
import com.insurance.policymanagement.domain.repository.PolicyRiskRepository;
import com.insurance.policymanagement.domain.repository.RiskRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PolicyServiceImpl implements PolicyService {
    
    private final PolicyRepository policyRepository;
    private final PolicyDtoMapper policyDtoMapper;
    private final RiskDtoMapper riskDtoMapper;
    private final RiskRepository riskRepository;
    private final PolicyRiskRepository policyRiskRepository;

    @Value("${business.ipc-rate}")
    private BigDecimal ipcRate;

    @Override
    @Transactional
    public PolicyDtoResponse create(PolicyDtoRequest dto) {
        Policy policy = new Policy();
        policy.setType(dto.type());
        policy.setStatus(PolicyStatus.ACTIVA);
        policy.setCreatedAt(LocalDateTime.now());
        policy.setStartDate(dto.startDate());
        policy.setMonthlyRent(dto.monthlyRent());
        policy.setTermMonths(dto.termMonths());
        policy.setIpcRate(ipcRate);
        policy.setEndDate(dto.startDate().plusMonths(dto.termMonths()));

        return policyDtoMapper.toPolicyDtoResponse(policyRepository.save(policy));
    }

    @Override
    @Transactional
    public List<PolicyDtoResponse> findByTypeAndStatus(PolicyType type, PolicyStatus status) {

        List<Policy> policies = policyRepository.findByTypeAndStatus(type, status);
    
        if (policies.isEmpty()) {
            throw new BusinessException("No se encontraron coincidencias para los filtros aplicados");
        }

        return policies.stream()
            .map(policyDtoMapper::toPolicyDtoResponse)
            .collect(Collectors.toList());

    }

    @Override
    @Transactional
    public List<RiskDtoResponse> findRisksByPolicyId(Long policyId) {
        policyRepository.findById(policyId)
            .orElseThrow(() -> new BusinessException("Poliza no encontrada"));

        List<RiskDtoResponse> risks = policyRiskRepository.findByPolicyId(policyId)
            .stream()
            .filter(PolicyRisk::isActive)
            .map(pr -> riskDtoMapper.toRiskDtoResponse(pr.getRisk()))
            .collect(Collectors.toList());

        if (risks.isEmpty()) {
            throw new BusinessException("La poliza con id " + policyId + " no tiene riesgos activos");
        }

        return risks;
    }

    @Override
    @Transactional
    public PolicyDtoResponse renew(Long policyId) {

        Policy policy = policyRepository.findById(policyId)
            .orElseThrow(() -> new BusinessException("Poliza no encontrada"));

        if (policy.getStatus() == PolicyStatus.CANCELADA) {
            throw new BusinessException("No se puede renovar una poliza cancelada");
        }

        policy.setStatus(PolicyStatus.RENOVADA);
        policy.setUpdatedAt(LocalDateTime.now());
        policy.setMonthlyRent(
            policy.getMonthlyRent().multiply(BigDecimal.ONE.add(policy.getIpcRate()))
        );
        policy.setEndDate(policy.getStartDate().plusMonths(policy.getTermMonths()));

        return policyDtoMapper.toPolicyDtoResponse(policyRepository.save(policy));
    }

    @Override
    @Transactional
    public PolicyDtoResponse cancel(Long policyId) {

        Policy policy = policyRepository.findById(policyId)
            .orElseThrow(() -> new BusinessException("Poliza no encontrada"));

        if (policy.getStatus() == PolicyStatus.CANCELADA) {
            throw new BusinessException("La poliza ya está cancelada");
        }

        policy.setStatus(PolicyStatus.CANCELADA);
        policy.setUpdatedAt(LocalDateTime.now());
        policyRiskRepository.deactivateAllByPolicyId(policyId);

        return policyDtoMapper.toPolicyDtoResponse(policyRepository.save(policy));
    }

    @Override
    @Transactional
    public RiskDtoResponse addRisk(RiskDtoRequest dto) {

        Policy policy = policyRepository.findById(dto.policyId())
            .orElseThrow(() -> new BusinessException("Poliza no encontrada"));

        if (policy.getStatus() == PolicyStatus.CANCELADA) {
            throw new BusinessException("No se puede agregar riesgo a una poliza cancelada");
        }

        if (policy.getType() == PolicyType.INDIVIDUAL && policy.getPolicyRisks().size() >= 1) {
            throw new BusinessException("Solo las polizas colectivas pueden tener multiples riesgos");
        }

        Risk risk = new Risk();
        risk.setPropertyAddress(dto.propertyAddress());
        risk.setTenantName(dto.tenantName());
        risk.setLandlordName(dto.landlordName());
        risk.setStatus(RiskStatus.ACTIVO);
        Risk savedRisk = riskRepository.save(risk);

        PolicyRisk policyRisk = new PolicyRisk();
        policyRisk.setPolicy(policy);
        policyRisk.setRisk(savedRisk);
        policyRisk.setActive(true);
        policyRisk.setCreatedAt(LocalDateTime.now());
        policyRiskRepository.save(policyRisk);

        return riskDtoMapper.toRiskDtoResponse(savedRisk);
    }

}
