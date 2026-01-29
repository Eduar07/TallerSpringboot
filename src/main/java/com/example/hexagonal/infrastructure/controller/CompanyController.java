package com.example.hexagonal.infrastructure.controller;

import com.example.hexagonal.application.service.CompanyService;
import com.example.hexagonal.domain.model.Company;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR REST: CompanyController
 * 
 * Expone endpoints para gestionar empresas.
 */
@RestController
@RequestMapping("/api/companies")
public class CompanyController {
    
    private final CompanyService companyService;
    
    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }
    
    /**
     * Crear una nueva empresa
     * POST /api/companies
     */
    @PostMapping
    public ResponseEntity<Company> createCompany(@RequestBody Company company) {
        try {
            Company created = companyService.createCompany(company);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Obtener todas las empresas
     * GET /api/companies
     */
    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        List<Company> companies = companyService.getAllCompanies();
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Obtener una empresa por NUI
     * GET /api/companies/{nui}
     */
    @GetMapping("/{nui}")
    public ResponseEntity<Company> getCompanyByNui(@PathVariable String nui) {
        return companyService.getCompanyByNui(nui)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Actualizar una empresa
     * PUT /api/companies/{nui}
     */
    @PutMapping("/{nui}")
    public ResponseEntity<Company> updateCompany(
            @PathVariable String nui,
            @RequestBody Company company) {
        try {
            Company updated = companyService.updateCompany(nui, company);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Eliminar una empresa
     * DELETE /api/companies/{nui}
     */
    @DeleteMapping("/{nui}")
    public ResponseEntity<Void> deleteCompany(@PathVariable String nui) {
        companyService.deleteCompany(nui);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Buscar empresas por ciudad
     * GET /api/companies/city/{cityId}
     */
    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<Company>> getCompaniesByCityId(@PathVariable String cityId) {
        List<Company> companies = companyService.getCompaniesByCityId(cityId);
        return ResponseEntity.ok(companies);
    }
}