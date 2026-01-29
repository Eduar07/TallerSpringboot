package com.example.hexagonal.infrastructure.persistence.mapper;

import com.example.hexagonal.domain.model.Person;
import com.example.hexagonal.infrastructure.persistence.entity.PersonEntity;
import org.springframework.stereotype.Component;

/**
 * MAPPER: PersonMapper
 * 
 * Convierte entre Person (dominio) y PersonEntity (JPA).
 */
@Component
public class PersonMapper {
    
    /**
     * Dominio → Entidad JPA
     */
    public PersonEntity toEntity(Person domain) {
        if (domain == null) return null;
        
        PersonEntity entity = new PersonEntity();
        entity.setId(domain.getId());
        entity.setFirstName(domain.getFirstName());
        entity.setLastName(domain.getLastName());
        entity.setCityId(domain.getCityId());
        return entity;
    }
    
    /**
     * Entidad JPA → Dominio
     */
    public Person toDomain(PersonEntity entity) {
        if (entity == null) return null;
        
        return new Person(
            entity.getId(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getCityId()
        );
    }
}