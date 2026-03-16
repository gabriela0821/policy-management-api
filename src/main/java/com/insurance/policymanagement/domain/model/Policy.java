package com.insurance.policymanagement.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Policy extends AuditableModel{

    private Long id;

    private PolicyType type;

    private PolicyStatus status;
    
    private LocalDate startDate;

    private LocalDate endDate;

    private BigDecimal monthlyRent;

    private BigDecimal ipcRate;

    private Integer termMonths;

    @Builder.Default
    private List<PolicyRisk> policyRisks = new ArrayList<>();

}