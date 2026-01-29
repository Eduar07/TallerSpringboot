package com.example.hexagonal.domain.port;

import com.example.hexagonal.domain.model.Person;
import java.util.List;
import java.util.Optional;

/**
 * PUERTO DE SALIDA: PersonRepositoryPort
 * 
 * Define las operaciones que necesitamos para gestionar personas.
 */
public interface PersonRepositoryPort {
    
    /**
     * Guarda una persona (crear o actualizar)
     */
    Person save(Person person);
    
    /**
     * Busca una persona por su ID (documento)
     */
    Optional<Person> findById(String id);
    
    /**
     * Lista todas las personas
     */
    List<Person> findAll();
    
    /**
     * Elimina una persona por su ID
     */
    void deleteById(String id);
    
    /**
     * Busca personas por ciudad
     */
    List<Person> findByCityId(String cityId);
}
