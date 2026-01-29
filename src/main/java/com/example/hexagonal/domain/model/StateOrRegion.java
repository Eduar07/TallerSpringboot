package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: StateOrRegion (Estado o Región)
 * 
 * Representa un estado o región dentro de un país.
 * Por ejemplo: "Cundinamarca" en Colombia, "California" en USA.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StateOrRegion {
    
    private String code;         // Código único del estado (PK)
    private String name;         // Nombre del estado
    private String countryId;    // ID del país al que pertenece (FK)
    
    /**
     * Validación: un estado debe tener código, nombre y estar asociado a un país
     */
    public boolean isValid() {
        return code != null && !code.isEmpty()
            && name != null && !name.isEmpty()
            && countryId != null && !countryId.isEmpty();
    }
}