package com.example.hexagonal.infrastructure.persistence.mapper;

import com.example.hexagonal.domain.model.Company;
import com.example.hexagonal.infrastructure.persistence.entity.CompanyEntity;
import org.springframework.stereotype.Component;

/**
 * MAPPER: CompanyMapper
 * 
 * Convierte entre Company (dominio) y CompanyEntity (JPA).
 */
@Component
public class CompanyMapper {
    
    /**
     * Dominio → Entidad JPA
     */
    public CompanyEntity toEntity(Company domain) {
        if (domain == null) return null;
        
        CompanyEntity entity = new CompanyEntity();
        entity.setNui(domain.getNui());
        entity.setName(domain.getName());
        entity.setCityId(domain.getCityId());
        entity.setContactName(domain.getContactName());
        entity.setEmailCorp(domain.getEmailCorp());
        entity.setEmailContact(domain.getEmailContact());
        return entity;
    }
    
    /**
     * Entidad JPA → Dominio
     */
    public Company toDomain(CompanyEntity entity) {
        if (entity == null) return null;
        
        return new Company(
            entity.getNui(),
            entity.getName(),
            entity.getCityId(),
            entity.getContactName(),
            entity.getEmailCorp(),
            entity.getEmailContact()
        );
    }
}