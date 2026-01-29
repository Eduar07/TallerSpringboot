package com.example.hexagonal.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ENTIDAD JPA: CompanyEntity
 * 
 * Representa la tabla "companies" en la base de datos.
 */
@Entity
@Table(name = "companies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyEntity {
    
    @Id
    @Column(name = "nui", length = 20)
    private String nui;
    
    @Column(name = "name", nullable = false, length = 80)
    private String name;
    
    @Column(name = "cityid", length = 6)
    private String cityId;
    
    @Column(name = "contact_name", length = 80)
    private String contactName;
    
    @Column(name = "emailcorp", length = 100)
    private String emailCorp;
    
    @Column(name = "email_contact", length = 100)
    private String emailContact;
}
