package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: PensionFund (Fondo de Pensión)
 * 
 * Representa un fondo de pensión al que los empleados pueden estar afiliados.
 * Ejemplo: Porvenir, Protección, Colfondos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PensionFund {
    
    private Integer id;          // ID único del fondo (PK)
    private String name;         // Nombre del fondo de pensión
    
    /**
     * Validación: un fondo debe tener nombre
     */
    public boolean isValid() {
        return name != null && !name.isEmpty();
    }
}