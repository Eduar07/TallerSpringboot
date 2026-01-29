package com.example.hexagonal.infrastructure.persistence.repository;

import com.example.hexagonal.infrastructure.persistence.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * REPOSITORIO JPA: CompanyJpaRepository
 * 
 * Spring Data JPA genera automáticamente la implementación.
 */
@Repository
public interface CompanyJpaRepository extends JpaRepository<CompanyEntity, String> {
    
    /**
     * Busca empresas por ciudad
     * SQL generado: SELECT * FROM companies WHERE cityid = ?
     */
    List<CompanyEntity> findByCityId(String cityId);
}