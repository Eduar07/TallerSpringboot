package com.example.hexagonal.application.service;

import com.example.hexagonal.domain.model.Person;
import com.example.hexagonal.domain.port.PersonRepositoryPort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * SERVICIO DE APLICACIÓN: PersonService
 * 
 * Coordina los casos de uso relacionados con personas.
 */
@Service
public class PersonService {
    
    private final PersonRepositoryPort personRepository;
    
    public PersonService(PersonRepositoryPort personRepository) {
        this.personRepository = personRepository;
    }
    
    /**
     * Caso de uso: Crear una nueva persona
     */
    public Person createPerson(Person person) {
        // Validación de negocio
        if (!person.isValid()) {
            throw new IllegalArgumentException("Persona inválida: debe tener ID, nombre y apellido");
        }
        return personRepository.save(person);
    }
    
    /**
     * Caso de uso: Obtener una persona por ID
     */
    public Optional<Person> getPersonById(String id) {
        return personRepository.findById(id);
    }
    
    /**
     * Caso de uso: Listar todas las personas
     */
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }
    
    /**
     * Caso de uso: Actualizar una persona
     */
    public Person updatePerson(String id, Person person) {
        Optional<Person> existing = personRepository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Persona no encontrada con ID: " + id);
        }
        
        person.setId(id);
        return personRepository.save(person);
    }
    
    /**
     * Caso de uso: Eliminar una persona
     */
    public void deletePerson(String id) {
        personRepository.deleteById(id);
    }
    
    /**
     * Caso de uso: Buscar personas por ciudad
     */
    public List<Person> getPersonsByCityId(String cityId) {
        return personRepository.findByCityId(cityId);
    }
}