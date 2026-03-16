package com.insurance.policymanagement.infrastructure.persistence;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;
import com.insurance.policymanagement.domain.enums.RiskStatus;
import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyEntity;
import com.insurance.policymanagement.infrastructure.persistence.entity.PolicyRiskEntity;
import com.insurance.policymanagement.infrastructure.persistence.entity.RiskEntity;
import com.insurance.policymanagement.infrastructure.persistence.repository.JpaPolicyRepository;
import com.insurance.policymanagement.infrastructure.persistence.repository.JpaPolicyRiskRepository;
import com.insurance.policymanagement.infrastructure.persistence.repository.JpaRiskRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final JpaPolicyRepository policyRepository;
    private final JpaRiskRepository riskRepository;
    private final JpaPolicyRiskRepository policyRiskRepository;

    @PostConstruct
    public void init() {

        PolicyEntity individual = new PolicyEntity();
        individual.setType(PolicyType.INDIVIDUAL);
        individual.setStatus(PolicyStatus.ACTIVA);
        individual.setStartDate(LocalDate.now());
        individual.setEndDate(LocalDate.now().plusMonths(12));
        individual.setMonthlyRent(new BigDecimal("1500000"));
        individual.setIpcRate(new BigDecimal("0.032"));
        individual.setTermMonths(12);
        PolicyEntity savedIndividual = policyRepository.save(individual);

        RiskEntity risk1 = new RiskEntity();
        risk1.setPropertyAddress("Calle 45 # 12-30, Bucaramanga");
        risk1.setTenantName("Carlos Pérez");
        risk1.setLandlordName("María López");
        risk1.setStatus(RiskStatus.ACTIVO);
        RiskEntity savedRisk1 = riskRepository.save(risk1);

        PolicyRiskEntity pr1 = new PolicyRiskEntity();
        pr1.setPolicy(savedIndividual);
        pr1.setRisk(savedRisk1);
        pr1.setActive(true);
        policyRiskRepository.save(pr1);

        PolicyEntity colectiva = new PolicyEntity();
        colectiva.setType(PolicyType.COLECTIVA);
        colectiva.setStatus(PolicyStatus.ACTIVA);
        colectiva.setStartDate(LocalDate.now());
        colectiva.setEndDate(LocalDate.now().plusMonths(12));
        colectiva.setMonthlyRent(new BigDecimal("3000000"));
        colectiva.setIpcRate(new BigDecimal("0.032"));
        colectiva.setTermMonths(12);
        PolicyEntity savedColectiva = policyRepository.save(colectiva);

        RiskEntity risk2 = new RiskEntity();
        risk2.setPropertyAddress("Carrera 27 # 45-10, Bucaramanga");
        risk2.setTenantName("Ana Gómez");
        risk2.setLandlordName("Pedro Ruiz");
        risk2.setStatus(RiskStatus.ACTIVO);
        RiskEntity savedRisk2 = riskRepository.save(risk2);

        RiskEntity risk3 = new RiskEntity();
        risk3.setPropertyAddress("Avenida González Valencia # 8-15, Bucaramanga");
        risk3.setTenantName("Luis Torres");
        risk3.setLandlordName("Sandra Díaz");
        risk3.setStatus(RiskStatus.ACTIVO);
        RiskEntity savedRisk3 = riskRepository.save(risk3);

        PolicyRiskEntity pr2 = new PolicyRiskEntity();
        pr2.setPolicy(savedColectiva);
        pr2.setRisk(savedRisk2);
        pr2.setActive(true);
        policyRiskRepository.save(pr2);

        PolicyRiskEntity pr3 = new PolicyRiskEntity();
        pr3.setPolicy(savedColectiva);
        pr3.setRisk(savedRisk3);
        pr3.setActive(true);
        policyRiskRepository.save(pr3);

        PolicyEntity cancelada = new PolicyEntity();
        cancelada.setType(PolicyType.INDIVIDUAL);
        cancelada.setStatus(PolicyStatus.CANCELADA);
        cancelada.setStartDate(LocalDate.now().minusMonths(6));
        cancelada.setEndDate(LocalDate.now().plusMonths(6));
        cancelada.setMonthlyRent(new BigDecimal("2000000"));
        cancelada.setIpcRate(new BigDecimal("0.032"));
        cancelada.setTermMonths(12);
        policyRepository.save(cancelada);
    }
}
