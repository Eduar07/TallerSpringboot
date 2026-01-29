package com.example.hexagonal.application.service;

import com.example.hexagonal.domain.model.Employee;
import com.example.hexagonal.domain.port.EmployeeRepositoryPort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * SERVICIO DE APLICACIÓN: EmployeeService
 * 
 * Coordina los casos de uso relacionados con empleados.
 * Es como el "gerente" que usa los puertos para hacer el trabajo.
 * 
 * Casos de uso:
 * - Crear un empleado
 * - Buscar empleados
 * - Actualizar empleado
 * - Eliminar empleado
 */
@Service
public class EmployeeService {
    
    // Inyección de dependencia del puerto (no de la implementación)
    private final EmployeeRepositoryPort employeeRepository;
    
    public EmployeeService(EmployeeRepositoryPort employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    /**
     * Caso de uso: Crear un nuevo empleado
     */
    public Employee createEmployee(Employee employee) {
        // Validación de negocio
        if (!employee.isValid()) {
            throw new IllegalArgumentException("Empleado inválido: debe tener un personId");
        }
        return employeeRepository.save(employee);
    }
    
    /**
     * Caso de uso: Obtener un empleado por ID
     */
    public Optional<Employee> getEmployeeById(Integer id) {
        return employeeRepository.findById(id);
    }
    
    /**
     * Caso de uso: Listar todos los empleados
     */
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    /**
     * Caso de uso: Actualizar un empleado
     */
    public Employee updateEmployee(Integer id, Employee employee) {
        // Verificar que el empleado existe
        Optional<Employee> existing = employeeRepository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Empleado no encontrado con ID: " + id);
        }
        
        employee.setId(id);
        return employeeRepository.save(employee);
    }
    
    /**
     * Caso de uso: Eliminar un empleado
     */
    public void deleteEmployee(Integer id) {
        employeeRepository.deleteById(id);
    }
    
    /**
     * Caso de uso: Buscar empleados de una persona
     */
    public List<Employee> getEmployeesByPersonId(String personId) {
        return employeeRepository.findByPersonId(personId);
    }
}