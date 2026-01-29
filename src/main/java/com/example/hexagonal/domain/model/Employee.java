package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * ENTIDAD DE DOMINIO: Employee (Empleado)
 * 
 * Representa un empleado en el sistema.
 * Un empleado es una persona que trabaja en una empresa.
 * Tiene afiliaciones a EPS, ARL, Fondo de Pensión.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    
    private Integer id;                  // ID único del empleado (PK)
    private String personId;             // ID de la persona (FK)
    private LocalDate dateBirth;         // Fecha de nacimiento
    private Integer epsId;               // ID de la EPS (FK)
    private Integer arlId;               // ID de la ARL (FK)
    private Integer pensionFundId;       // ID del fondo de pensión (FK)
    private Integer typeEmployeeId;      // ID del tipo de empleado (FK)
    
    /**
     * Validación: un empleado debe estar asociado a una persona
     */
    public boolean isValid() {
        return personId != null && !personId.isEmpty();
    }
    
    /**
     * Calcula la edad del empleado
     */
    public int getAge() {
        if (dateBirth == null) return 0;
        return LocalDate.now().getYear() - dateBirth.getYear();
    }
}