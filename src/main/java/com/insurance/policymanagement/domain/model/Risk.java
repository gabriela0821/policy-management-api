package com.insurance.policymanagement.domain.model;

import com.insurance.policymanagement.domain.enums.RiskStatus;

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
public class Risk extends AuditableModel{

    private Long id;

    private String propertyAddress;

    private String tenantName;

    private String landlordName;

    private RiskStatus status;
}