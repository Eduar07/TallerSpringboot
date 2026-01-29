package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: Country (País)
 * 
 * Representa un país en el sistema.
 * Esta clase es parte del DOMINIO, por eso no tiene anotaciones de JPA.
 * El dominio debe ser independiente de la tecnología.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Country {
    
    private String id;           // Código del país (ej: "CO", "US")
    private String isoCode;      // Código ISO (ej: "COL", "USA")
    private String name;         // Nombre del país (ej: "Colombia")
    
    /**
     * Validación de negocio: un país debe tener datos básicos
     */
    public boolean isValid() {
        return id != null && !id.isEmpty() 
            && name != null && !name.isEmpty();
    }
}