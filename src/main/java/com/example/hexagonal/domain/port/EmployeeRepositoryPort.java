package com.example.hexagonal.domain.port;

import com.example.hexagonal.domain.model.Employee;
import java.util.List;
import java.util.Optional;

/**
 * PUERTO DE SALIDA (Output Port / Secondary Port)
 * 
 * Define QUÉ operaciones necesitamos hacer con empleados.
 * NO dice CÓMO se hace (eso lo hace el adaptador).
 * 
 * Es como un contrato: "necesito poder guardar, buscar y listar empleados"
 * Luego el adaptador dirá: "yo lo hago con JPA"
 */
public interface EmployeeRepositoryPort {
    
    /**
     * Guarda un empleado (crear o actualizar)
     */
    Employee save(Employee employee);
    
    /**
     * Busca un empleado por su ID
     */
    Optional<Employee> findById(Integer id);
    
    /**
     * Lista todos los empleados
     */
    List<Employee> findAll();
    
    /**
     * Elimina un empleado por su ID
     */
    void deleteById(Integer id);
    
    /**
     * Busca empleados por el ID de la persona
     */
    List<Employee> findByPersonId(String personId);
}