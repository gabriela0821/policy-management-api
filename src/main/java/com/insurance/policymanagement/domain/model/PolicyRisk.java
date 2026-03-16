package com.insurance.policymanagement.domain.model;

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
public class PolicyRisk extends AuditableModel{

    private Long id;

    private Policy policy;

    private Risk risk;

    private boolean active;

}