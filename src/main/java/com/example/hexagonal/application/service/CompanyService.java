package com.example.hexagonal.application.service;

import com.example.hexagonal.domain.model.Company;
import com.example.hexagonal.domain.port.CompanyRepositoryPort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * SERVICIO DE APLICACIÓN: CompanyService
 * 
 * Coordina los casos de uso relacionados con empresas.
 */
@Service
public class CompanyService {
    
    private final CompanyRepositoryPort companyRepository;
    
    public CompanyService(CompanyRepositoryPort companyRepository) {
        this.companyRepository = companyRepository;
    }
    
    /**
     * Caso de uso: Crear una nueva empresa
     */
    public Company createCompany(Company company) {
        // Validación de negocio
        if (!company.isValid()) {
            throw new IllegalArgumentException("Empresa inválida: debe tener NUI, nombre y ciudad");
        }
        return companyRepository.save(company);
    }
    
    /**
     * Caso de uso: Obtener una empresa por NUI
     */
    public Optional<Company> getCompanyByNui(String nui) {
        return companyRepository.findByNui(nui);
    }
    
    /**
     * Caso de uso: Listar todas las empresas
     */
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
    
    /**
     * Caso de uso: Actualizar una empresa
     */
    public Company updateCompany(String nui, Company company) {
        Optional<Company> existing = companyRepository.findByNui(nui);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Empresa no encontrada con NUI: " + nui);
        }
        
        company.setNui(nui);
        return companyRepository.save(company);
    }
    
    /**
     * Caso de uso: Eliminar una empresa
     */
    public void deleteCompany(String nui) {
        companyRepository.deleteByNui(nui);
    }
    
    /**
     * Caso de uso: Buscar empresas por ciudad
     */
    public List<Company> getCompaniesByCityId(String cityId) {
        return companyRepository.findByCityId(cityId);
    }
}
