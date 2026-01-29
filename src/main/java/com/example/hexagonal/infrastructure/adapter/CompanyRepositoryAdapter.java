package com.example.hexagonal.infrastructure.adapter;

import com.example.hexagonal.domain.model.Company;
import com.example.hexagonal.domain.port.CompanyRepositoryPort;
import com.example.hexagonal.infrastructure.persistence.mapper.CompanyMapper;
import com.example.hexagonal.infrastructure.persistence.repository.CompanyJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * ADAPTADOR: CompanyRepositoryAdapter
 * 
 * Implementa el puerto CompanyRepositoryPort usando JPA.
 */
@Component
public class CompanyRepositoryAdapter implements CompanyRepositoryPort {
    
    private final CompanyJpaRepository jpaRepository;
    private final CompanyMapper mapper;
    
    public CompanyRepositoryAdapter(CompanyJpaRepository jpaRepository, CompanyMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Company save(Company company) {
        return mapper.toDomain(
            jpaRepository.save(mapper.toEntity(company))
        );
    }
    
    @Override
    public Optional<Company> findByNui(String nui) {
        return jpaRepository.findById(nui)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Company> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteByNui(String nui) {
        jpaRepository.deleteById(nui);
    }
    
    @Override
    public List<Company> findByCityId(String cityId) {
        return jpaRepository.findByCityId(cityId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}