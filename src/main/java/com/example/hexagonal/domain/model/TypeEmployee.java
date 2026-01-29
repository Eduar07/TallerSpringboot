package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: TypeEmployee (Tipo de Empleado)
 * 
 * Representa el tipo de contrato o categoría de un empleado.
 * Ejemplo: Planta, Contratista, Temporal, Prestación de Servicios.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypeEmployee {
    
    private Integer id;          // ID único del tipo (PK)
    private String name;         // Nombre del tipo de empleado
    
    /**
     * Validación: un tipo de empleado debe tener nombre
     */
    public boolean isValid() {
        return name != null && !name.isEmpty();
    }
}