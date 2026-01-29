package com.example.hexagonal.infrastructure.controller;

import com.example.hexagonal.application.service.PersonService;
import com.example.hexagonal.domain.model.Person;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR REST: PersonController
 * 
 * Expone endpoints para gestionar personas.
 */
@RestController
@RequestMapping("/api/persons")
public class PersonController {
    
    private final PersonService personService;
    
    public PersonController(PersonService personService) {
        this.personService = personService;
    }
    
    /**
     * Crear una nueva persona
     * POST /api/persons
     */
    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        try {
            Person created = personService.createPerson(person);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Obtener todas las personas
     * GET /api/persons
     */
    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons() {
        List<Person> persons = personService.getAllPersons();
        return ResponseEntity.ok(persons);
    }
    
    /**
     * Obtener una persona por ID
     * GET /api/persons/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable String id) {
        return personService.getPersonById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Actualizar una persona
     * PUT /api/persons/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(
            @PathVariable String id,
            @RequestBody Person person) {
        try {
            Person updated = personService.updatePerson(id, person);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Eliminar una persona
     * DELETE /api/persons/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable String id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Buscar personas por ciudad
     * GET /api/persons/city/{cityId}
     */
    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<Person>> getPersonsByCityId(@PathVariable String cityId) {
        List<Person> persons = personService.getPersonsByCityId(cityId);
        return ResponseEntity.ok(persons);
    }
}