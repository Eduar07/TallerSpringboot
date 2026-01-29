package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: ARL (Administradora de Riesgos Laborales)
 * 
 * Representa una ARL a la que los empleados están afiliados.
 * Ejemplo: Positiva, Sura, Colmena.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Arl {
    
    private Integer id;          // ID único de la ARL (PK)
    private String name;         // Nombre de la ARL
    
    /**
     * Validación: una ARL debe tener nombre
     */
    public boolean isValid() {
        return name != null && !name.isEmpty();
    }
}