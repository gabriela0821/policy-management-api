package com.insurance.policymanagement.domain.model;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class AuditableModel{
    
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}