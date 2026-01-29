package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: Company (Empresa)
 * 
 * Representa una empresa en el sistema.
 * Las empresas tienen empleados y están ubicadas en ciudades.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    
    private String nui;              // NUI: Número Único de Identificación (PK)
    private String name;             // Nombre de la empresa
    private String cityId;           // ID de la ciudad donde está ubicada (FK)
    private String contactName;      // Nombre del contacto principal
    private String emailCorp;        // Email corporativo
    private String emailContact;     // Email del contacto
    
    /**
     * Validación: una empresa debe tener NUI, nombre y ciudad
     */
    public boolean isValid() {
        return nui != null && !nui.isEmpty()
            && name != null && !name.isEmpty()
            && cityId != null && !cityId.isEmpty();
    }
}