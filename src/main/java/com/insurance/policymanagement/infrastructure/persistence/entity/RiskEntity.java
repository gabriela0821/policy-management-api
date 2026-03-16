package com.insurance.policymanagement.infrastructure.persistence.entity;
import com.insurance.policymanagement.domain.enums.RiskStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "risks")
public class RiskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "property_address", nullable = false)
    private String propertyAddress;

    @Column(name = "tenant_name")
    private String tenantName;

    @Column(name = "landlord_name")
    private String landlordName;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private RiskStatus status;
}
