package com.example.hexagonal.domain.port;

import com.example.hexagonal.domain.model.Company;
import java.util.List;
import java.util.Optional;

/**
 * PUERTO DE SALIDA: CompanyRepositoryPort
 * 
 * Define las operaciones que necesitamos para gestionar empresas.
 */
public interface CompanyRepositoryPort {
    
    /**
     * Guarda una empresa (crear o actualizar)
     */
    Company save(Company company);
    
    /**
     * Busca una empresa por su NUI
     */
    Optional<Company> findByNui(String nui);
    
    /**
     * Lista todas las empresas
     */
    List<Company> findAll();
    
    /**
     * Elimina una empresa por su NUI
     */
    void deleteByNui(String nui);
    
    /**
     * Busca empresas por ciudad
     */
    List<Company> findByCityId(String cityId);
}
