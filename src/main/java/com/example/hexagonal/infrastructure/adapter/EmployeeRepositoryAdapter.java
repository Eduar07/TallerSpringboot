package com.example.hexagonal.infrastructure.adapter;

import com.example.hexagonal.domain.model.Employee;
import com.example.hexagonal.domain.port.EmployeeRepositoryPort;
import com.example.hexagonal.infrastructure.persistence.entity.EmployeeEntity;
import com.example.hexagonal.infrastructure.persistence.mapper.EmployeeMapper;
import com.example.hexagonal.infrastructure.persistence.repository.EmployeeJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * ADAPTADOR (Adapter)
 * 
 * Esta clase IMPLEMENTA el puerto (EmployeeRepositoryPort).
 * Es la "llave" que abre la "puerta" del dominio.
 * 
 * Responsabilidad: Conectar el dominio con JPA.
 * - Recibe objetos del dominio (Employee)
 * - Los convierte a entidades JPA (EmployeeEntity)
 * - Los guarda usando Spring Data JPA
 * - Convierte de vuelta a dominio
 * 
 * El dominio NO sabe que estamos usando JPA, podría ser MongoDB, archivos, etc.
 */
@Component
public class EmployeeRepositoryAdapter implements EmployeeRepositoryPort {
    
    private final EmployeeJpaRepository jpaRepository;
    private final EmployeeMapper mapper;
    
    public EmployeeRepositoryAdapter(EmployeeJpaRepository jpaRepository, EmployeeMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Employee save(Employee employee) {
        // 1. Convertir dominio → JPA
        EmployeeEntity entity = mapper.toEntity(employee);
        
        // 2. Guardar en BD con JPA
        EmployeeEntity saved = jpaRepository.save(entity);
        
        // 3. Convertir JPA → dominio
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Employee> findById(Integer id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Employee> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(Integer id) {
        jpaRepository.deleteById(id);
    }
    
    @Override
    public List<Employee> findByPersonId(String personId) {
        return jpaRepository.findByPersonId(personId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
