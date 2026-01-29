package com.example.hexagonal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CLASE PRINCIPAL DE SPRING BOOT
 * 
 * Esta clase arranca toda la aplicación.
 * La anotación @SpringBootApplication hace que Spring:
 * 1. Escanee todas las clases del paquete
 * 2. Configure automáticamente JPA, Web, etc.
 * 3. Inicie el servidor en el puerto 8080
 * 
 * Para ejecutar:
 * - Opción 1: mvn spring-boot:run
 * - Opción 2: Desde el IDE, ejecutar esta clase
 */
@SpringBootApplication
public class HexagonalEmployeesApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(HexagonalEmployeesApplication.class, args);
        System.out.println("=====================================");
        System.out.println("✅ Aplicación iniciada correctamente");
        System.out.println("📌 API REST: http://localhost:8080/api");
        System.out.println("💾 H2 Console: http://localhost:8080/h2-console");
        System.out.println("=====================================");
    }
}