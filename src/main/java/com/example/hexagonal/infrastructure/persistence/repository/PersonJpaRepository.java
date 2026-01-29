package com.example.hexagonal.infrastructure.persistence.repository;

import com.example.hexagonal.infrastructure.persistence.entity.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * REPOSITORIO JPA: PersonJpaRepository
 * 
 * Spring Data JPA genera automáticamente la implementación.
 */
@Repository
public interface PersonJpaRepository extends JpaRepository<PersonEntity, String> {
    
    /**
     * Busca personas por ciudad
     * SQL generado: SELECT * FROM persons WHERE cityid = ?
     */
    List<PersonEntity> findByCityId(String cityId);
}