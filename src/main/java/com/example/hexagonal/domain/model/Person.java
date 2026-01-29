package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD DE DOMINIO: Person (Persona)
 * 
 * Representa una persona en el sistema.
 * Las personas pueden ser empleados o contactos de empresas.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    
    private String id;              // Cédula o documento de identidad (PK)
    private String firstName;       // Primer nombre
    private String lastName;        // Apellidos
    private String cityId;          // ID de la ciudad donde reside (FK)
    
    /**
     * Validación: una persona debe tener ID, nombre y apellido
     */
    public boolean isValid() {
        return id != null && !id.isEmpty()
            && firstName != null && !firstName.isEmpty()
            && lastName != null && !lastName.isEmpty();
    }
    
    /**
     * Método útil para obtener el nombre completo
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}