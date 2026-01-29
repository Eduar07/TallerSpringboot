package com.example.hexagonal.infrastructure.persistence.mapper;

import com.example.hexagonal.domain.model.Employee;
import com.example.hexagonal.infrastructure.persistence.entity.EmployeeEntity;
import org.springframework.stereotype.Component;

/**
 * MAPPER (Mapeador)
 * 
 * Convierte entre:
 * - Employee (dominio) ↔ EmployeeEntity (infraestructura/JPA)
 * 
 * ¿Por qué necesitamos esto?
 * Porque el dominio NO debe conocer JPA.
 * El dominio es puro, sin anotaciones técnicas.
 */
@Component
public class EmployeeMapper {
    
    /**
     * Convierte de dominio a entidad JPA
     * (para guardar en la base de datos)
     */
    public EmployeeEntity toEntity(Employee domain) {
        if (domain == null) return null;
        
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(domain.getId());
        entity.setPersonId(domain.getPersonId());
        entity.setDateBirth(domain.getDateBirth());
        entity.setEpsId(domain.getEpsId());
        entity.setArlId(domain.getArlId());
        entity.setPensionFundId(domain.getPensionFundId());
        entity.setTypeEmployeeId(domain.getTypeEmployeeId());
        return entity;
    }
    
    /**
     * Convierte de entidad JPA a dominio
     * (para usar en la lógica de negocio)
     */
    public Employee toDomain(EmployeeEntity entity) {
        if (entity == null) return null;
        
        return new Employee(
            entity.getId(),
            entity.getPersonId(),
            entity.getDateBirth(),
            entity.getEpsId(),
            entity.getArlId(),
            entity.getPensionFundId(),
            entity.getTypeEmployeeId()
        );
    }
}