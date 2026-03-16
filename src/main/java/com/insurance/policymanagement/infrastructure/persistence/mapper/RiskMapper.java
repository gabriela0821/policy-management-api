package com.insurance.policymanagement.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.insurance.policymanagement.domain.model.Risk;
import com.insurance.policymanagement.infrastructure.persistence.entity.RiskEntity;

@Component
public class RiskMapper {
    public Risk toDomain(RiskEntity entity) {
        if (entity == null) return null;

        return Risk.builder()
                .id(entity.getId())
                .propertyAddress(entity.getPropertyAddress())
                .tenantName(entity.getTenantName())
                .landlordName(entity.getLandlordName())
                .status(entity.getStatus())
                .build();
    }

    public RiskEntity toEntity(Risk domain) {
        if (domain == null) return null;

        RiskEntity entity = new RiskEntity();
        entity.setId(domain.getId());
        entity.setPropertyAddress(domain.getPropertyAddress());
        entity.setTenantName(domain.getTenantName());
        entity.setLandlordName(domain.getLandlordName());
        entity.setStatus(domain.getStatus());
        
        return entity;
    }
}
