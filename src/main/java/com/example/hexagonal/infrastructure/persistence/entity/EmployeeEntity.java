package com.example.hexagonal.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * ENTIDAD JPA (Infraestructura)
 * 
 * Esta clase SÍ tiene anotaciones de JPA porque pertenece a la infraestructura.
 * Es la representación de cómo se guarda un empleado en la base de datos.
 * 
 * Corresponde a la tabla "employees" del diagrama ER.
 */
@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "personid", nullable = false, length = 20)
    private String personId;
    
    @Column(name = "date_birth")
    private LocalDate dateBirth;
    
    @Column(name = "epsid")
    private Integer epsId;
    
    @Column(name = "arlid")
    private Integer arlId;
    
    @Column(name = "pensionfundid")
    private Integer pensionFundId;
    
    @Column(name = "typeemployeeid")
    private Integer typeEmployeeId;
}