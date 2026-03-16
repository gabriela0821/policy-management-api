package com.insurance.policymanagement.infrastructure.persistence.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "policies")
public class PolicyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PolicyType type;

    @Enumerated(EnumType.STRING)
    private PolicyStatus status;
    
    private LocalDate startDate;
    private LocalDate endDate;

    @Column(precision = 15, scale = 2) 
    private BigDecimal monthlyRent;

    @Column(precision = 5, scale = 2)
    private BigDecimal ipcRate;

    private Integer termMonths;
    
    @OneToMany(mappedBy = "policy", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PolicyRiskEntity> policyRisks = new ArrayList<>();

}