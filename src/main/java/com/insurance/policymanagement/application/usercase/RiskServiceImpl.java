package com.insurance.policymanagement.application.usercase;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.insurance.policymanagement.application.dto.response.RiskDtoResponse;
import com.insurance.policymanagement.application.exception.BusinessException;
import com.insurance.policymanagement.application.mapper.RiskDtoMapper;
import com.insurance.policymanagement.application.service.RiskService;
import com.insurance.policymanagement.domain.enums.RiskStatus;
import com.insurance.policymanagement.domain.model.Risk;
import com.insurance.policymanagement.domain.repository.PolicyRiskRepository;
import com.insurance.policymanagement.domain.repository.RiskRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RiskServiceImpl implements RiskService{

    private final RiskRepository riskRepository;
    private final PolicyRiskRepository policyRiskRepository;
    private final RiskDtoMapper riskDtoMapper;

    @Override
    @Transactional
    public RiskDtoResponse cancelRisk(Long riskId) {
        Risk risk = riskRepository.findById(riskId)
                .orElseThrow(() -> new EntityNotFoundException("Riesgo no encontrado"));

        if (risk.getStatus() == RiskStatus.CANCELADO) {
            throw new BusinessException("El riesgo ya esta cancelado");
        }

        risk.setStatus(RiskStatus.CANCELADO);

        policyRiskRepository.findByRiskId(riskId)
                .forEach(pr -> {
                    pr.setActive(false);
                    pr.setUpdatedAt(LocalDateTime.now());
                    policyRiskRepository.save(pr);
                });

        return riskDtoMapper.toRiskDtoResponse(riskRepository.save(risk));
    }
}
