package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: EPS (Entidad Promotora de Salud)
 * 
 * Representa una EPS a la que los empleados están afiliados.
 * Ejemplo: Sanitas, Compensar, Sura.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Eps {
    
    private Integer id;          // ID único de la EPS (PK)
    private String name;         // Nombre de la EPS
    
    /**
     * Validación: una EPS debe tener nombre
     */
    public boolean isValid() {
        return name != null && !name.isEmpty();
    }
}