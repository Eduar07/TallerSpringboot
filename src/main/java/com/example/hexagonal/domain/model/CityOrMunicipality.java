package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: CityOrMunicipality (Ciudad o Municipio)
 * 
 * Representa una ciudad o municipio dentro de un estado/región.
 * Por ejemplo: "Bogotá" en Cundinamarca, "Medellín" en Antioquia.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CityOrMunicipality {
    
    private String id;           // ID único de la ciudad (PK)
    private String name;         // Nombre de la ciudad
    private String stateRegId;   // ID del estado al que pertenece (FK)
    private String code;         // Código opcional de la ciudad
    
    /**
     * Validación: una ciudad debe tener ID, nombre y pertenecer a un estado
     */
    public boolean isValid() {
        return id != null && !id.isEmpty()
            && name != null && !name.isEmpty()
            && stateRegId != null && !stateRegId.isEmpty();
    }
}