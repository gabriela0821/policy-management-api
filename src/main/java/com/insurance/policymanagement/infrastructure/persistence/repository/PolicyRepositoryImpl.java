package com.insurance.policymanagement.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.insurance.policymanagement.domain.enums.PolicyStatus;
import com.insurance.policymanagement.domain.enums.PolicyType;
import com.insurance.policymanagement.domain.model.Policy;
import com.insurance.policymanagement.domain.repository.PolicyRepository;
import com.insurance.policymanagement.infrastructure.persistence.mapper.PolicyMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class PolicyRepositoryImpl implements PolicyRepository  {

    private final JpaPolicyRepository jpaRepository;
    private final PolicyMapper policyMapper;

    @Override
    public List<Policy> findByTypeAndStatus(PolicyType type, PolicyStatus status) {
        return jpaRepository.findByTypeAndStatus(type, status) 
            .stream()
            .map(policyMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Policy> findById(Long id) {
        return jpaRepository.findById(id)
            .map(policyMapper::toDomain);
    }

    @Override
    public Policy save(Policy policy) {
        return policyMapper.toDomain(jpaRepository.save(policyMapper.toEntity(policy)));
    }
}
