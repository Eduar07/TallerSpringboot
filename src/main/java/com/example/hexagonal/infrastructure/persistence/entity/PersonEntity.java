package com.example.hexagonal.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD JPA: PersonEntity
 * 
 * Representa la tabla "persons" en la base de datos.
 */
@Entity
@Table(name = "persons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonEntity {
    
    @Id
    @Column(name = "id", length = 20)
    private String id;
    
    @Column(name = "first_name", nullable = false, length = 60)
    private String firstName;
    
    @Column(name = "last_name", nullable = false, length = 60)
    private String lastName;
    
    @Column(name = "cityid", length = 6)
    private String cityId;
}