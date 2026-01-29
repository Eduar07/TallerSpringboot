package com.example.hexagonal.infrastructure.persistence.repository;

import com.example.hexagonal.infrastructure.persistence.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * REPOSITORIO JPA (Spring Data)
 * 
 * Esta interfaz la proporciona Spring Data JPA.
 * NO necesitamos escribir la implementación, Spring lo hace por nosotros.
 * 
 * Extiende JpaRepository que ya tiene métodos como:
 * - save()
 * - findById()
 * - findAll()
 * - deleteById()
 */
@Repository
public interface EmployeeJpaRepository extends JpaRepository<EmployeeEntity, Integer> {
    
    /**
     * Spring Data genera automáticamente la consulta SQL:
     * SELECT * FROM employees WHERE personid = ?
     */
    List<EmployeeEntity> findByPersonId(String personId);
}