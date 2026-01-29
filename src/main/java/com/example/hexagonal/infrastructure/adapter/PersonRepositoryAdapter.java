package com.example.hexagonal.infrastructure.adapter;

import com.example.hexagonal.domain.model.Person;
import com.example.hexagonal.domain.port.PersonRepositoryPort;
import com.example.hexagonal.infrastructure.persistence.mapper.PersonMapper;
import com.example.hexagonal.infrastructure.persistence.repository.PersonJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * ADAPTADOR: PersonRepositoryAdapter
 * 
 * Implementa el puerto PersonRepositoryPort usando JPA.
 */
@Component
public class PersonRepositoryAdapter implements PersonRepositoryPort {
    
    private final PersonJpaRepository jpaRepository;
    private final PersonMapper mapper;
    
    public PersonRepositoryAdapter(PersonJpaRepository jpaRepository, PersonMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Person save(Person person) {
        return mapper.toDomain(
            jpaRepository.save(mapper.toEntity(person))
        );
    }
    
    @Override
    public Optional<Person> findById(String id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Person> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
    
    @Override
    public List<Person> findByCityId(String cityId) {
        return jpaRepository.findByCityId(cityId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}