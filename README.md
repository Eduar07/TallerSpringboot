# 🏢 Sistema de Gestión de Empleados - Arquitectura Hexagonal

Sistema de gestión de empleados, empresas y personas desarrollado con **Spring Boot**, aplicando **Arquitectura Hexagonal (Puertos y Adaptadores)** y principios de **Domain-Driven Design (DDD)**.

---

## 📋 Índice

1. [Descripción del Proyecto](#descripción-del-proyecto)
2. [Tecnologías Utilizadas](#tecnologías-utilizadas)
3. [Arquitectura del Proyecto](#arquitectura-del-proyecto)
4. [Modelo de Datos](#modelo-de-datos)
5. [Instalación y Ejecución](#instalación-y-ejecución)
6. [Endpoints Disponibles](#endpoints-disponibles)
7. [Estructura de Carpetas](#estructura-de-carpetas)
8. [Explicación de Conceptos](#explicación-de-conceptos)

---

## 📖 Descripción del Proyecto

Este proyecto es un sistema que permite gestionar:

- **Empleados**: Personas que trabajan en empresas
- **Personas**: Información básica de individuos
- **Empresas**: Organizaciones que emplean personas
- **Ciudades, Estados y Países**: Datos geográficos
- **EPS, ARL y Fondos de Pensión**: Afiliaciones laborales
- **Tipos de Empleado**: Clasificación de contratos

El sistema está diseñado para ser **independiente de la tecnología**, lo que significa que podemos cambiar la base de datos o la forma de exponer la API sin modificar la lógica de negocio central.

---

## 🛠️ Tecnologías Utilizadas

| Tecnología           | Versión | Propósito                        |
|---------------------|---------|----------------------------------|
| **Java**            | 17      | Lenguaje de programación         |
| **Spring Boot**     | 3.2.0   | Framework principal              |
| **Spring Data JPA** | -       | Persistencia de datos            |
| **H2 Database**     | -       | Base de datos en memoria         |
| **Lombok**          | -       | Reducción de código boilerplate  |
| **Maven**           | -       | Gestión de dependencias          |

---

## 🏗️ Arquitectura del Proyecto

### ¿Qué es Arquitectura Hexagonal?

Imagina que tu aplicación es como una **casa con varias habitaciones**:

1. **El centro (Dominio)**: Aquí viven las reglas de negocio puras. No sabe nada de bases de datos ni de internet.
2. **Los puertos**: Son como las puertas. Definen **cómo** se puede entrar o salir.
3. **Los adaptadores**: Son las llaves que abren esas puertas. Pueden ser JPA, API REST, archivos, etc.

**Ventaja principal**: Si cambias de MySQL a PostgreSQL, solo cambias el adaptador, no toda la aplicación.

### Capas del Proyecto

```
📦 Hexagonal Employees
├── 🔵 DOMINIO (domain/)
│   ├── model/      → Entidades de negocio (Employee, Person, Company)
│   └── port/       → Contratos/Interfaces (RepositoryPort)
│
├── 🟢 APLICACIÓN (application/)
│   └── service/    → Casos de uso (crear, buscar, actualizar)
│
└── 🟡 INFRAESTRUCTURA (infrastructure/)
    ├── controller/     → API REST (endpoints)
    ├── persistence/
    │   ├── entity/     → Entidades JPA
    │   ├── repository/ → Spring Data JPA
    │   └── mapper/     → Conversores dominio ↔ JPA
    └── adapter/        → Implementación de puertos
```

---

## 📊 Modelo de Datos

El proyecto se basa en el siguiente modelo entidad-relación:

### Entidades Principales

1. **Employee (Empleado)**
   - ID, Persona, Fecha Nacimiento
   - EPS, ARL, Fondo Pensión
   - Tipo de Empleado

2. **Person (Persona)**
   - ID (Documento), Nombre, Apellido
   - Ciudad

3. **Company (Empresa)**
   - NUI, Nombre, Ciudad
   - Contacto, Emails

4. **Ubicaciones**
   - Country (País)
   - StateOrRegion (Estado/Región)
   - CityOrMunicipality (Ciudad/Municipio)

---

## 🚀 Instalación y Ejecución

### Prerrequisitos

- **Java 17** o superior instalado
- **Maven** instalado
- **Visual Studio Code** (con extensión Java)

### Pasos para Ejecutar

1. **Clonar el proyecto**
   ```bash
   git clone <url-del-repositorio>
   cd hexagonal-employees
   ```

2. **Compilar el proyecto**
   ```bash
   mvn clean install
   ```

3. **Ejecutar la aplicación**
   ```bash
   mvn spring-boot:run
   ```

4. **Verificar que está corriendo**
   - Deberías ver en consola: `✅ Aplicación iniciada correctamente`
   - La API estará disponible en: `http://localhost:8080/api`

### Acceder a la Base de Datos H2

1. Abrir en el navegador: `http://localhost:8080/h2-console`
2. Configuración:
   - **JDBC URL**: `jdbc:h2:mem:testdb`
   - **User**: `sa`
   - **Password**: (dejar vacío)
3. Click en "Connect"

---

## 🌐 Endpoints Disponibles

### 📌 Empleados (Employees)

| Método | Endpoint                         | Descripción                   |
|--------|----------------------------------|-------------------------------|
| POST   | `/api/employees`                 | Crear un nuevo empleado       |
| GET    | `/api/employees`                 | Listar todos los empleados    |
| GET    | `/api/employees/{id}`            | Buscar empleado por ID        |
| PUT    | `/api/employees/{id}`            | Actualizar empleado           |
| DELETE | `/api/employees/{id}`            | Eliminar empleado             |
| GET    | `/api/employees/person/{personId}` | Empleados por persona      |

### 📌 Personas (Persons)

| Método | Endpoint                     | Descripción                 |
|--------|------------------------------|-----------------------------|
| POST   | `/api/persons`               | Crear una nueva persona     |
| GET    | `/api/persons`               | Listar todas las personas   |
| GET    | `/api/persons/{id}`          | Buscar persona por ID       |
| PUT    | `/api/persons/{id}`          | Actualizar persona          |
| DELETE | `/api/persons/{id}`          | Eliminar persona            |
| GET    | `/api/persons/city/{cityId}` | Personas por ciudad         |

### 📌 Empresas (Companies)

| Método | Endpoint                       | Descripción                 |
|--------|--------------------------------|-----------------------------|
| POST   | `/api/companies`               | Crear una nueva empresa     |
| GET    | `/api/companies`               | Listar todas las empresas   |
| GET    | `/api/companies/{nui}`         | Buscar empresa por NUI      |
| PUT    | `/api/companies/{nui}`         | Actualizar empresa          |
| DELETE | `/api/companies/{nui}`         | Eliminar empresa            |
| GET    | `/api/companies/city/{cityId}` | Empresas por ciudad         |

Para ejemplos detallados de JSON, ver el archivo [ENDPOINTS.md](ENDPOINTS.md)

---

## 📂 Estructura de Carpetas

```
hexagonal-employees/
│
├── src/main/java/com/example/hexagonal/
│   │
│   ├── domain/                          # 🔵 DOMINIO
│   │   ├── model/                       # Entidades de negocio
│   │   │   ├── Employee.java
│   │   │   ├── Person.java
│   │   │   ├── Company.java
│   │   │   ├── Country.java
│   │   │   ├── StateOrRegion.java
│   │   │   ├── CityOrMunicipality.java
│   │   │   ├── PensionFund.java
│   │   │   ├── Eps.java
│   │   │   ├── Arl.java
│   │   │   └── TypeEmployee.java
│   │   │
│   │   └── port/                        # Interfaces (contratos)
│   │       ├── EmployeeRepositoryPort.java
│   │       ├── PersonRepositoryPort.java
│   │       └── CompanyRepositoryPort.java
│   │
│   ├── application/                     # 🟢 APLICACIÓN
│   │   └── service/                     # Casos de uso
│   │       ├── EmployeeService.java
│   │       ├── PersonService.java
│   │       └── CompanyService.java
│   │
│   ├── infrastructure/                  # 🟡 INFRAESTRUCTURA
│   │   ├── controller/                  # API REST
│   │   │   ├── EmployeeController.java
│   │   │   ├── PersonController.java
│   │   │   └── CompanyController.java
│   │   │
│   │   ├── persistence/
│   │   │   ├── entity/                  # Entidades JPA
│   │   │   │   ├── EmployeeEntity.java
│   │   │   │   ├── PersonEntity.java
│   │   │   │   └── CompanyEntity.java
│   │   │   │
│   │   │   ├── repository/              # Spring Data JPA
│   │   │   │   ├── EmployeeJpaRepository.java
│   │   │   │   ├── PersonJpaRepository.java
│   │   │   │   └── CompanyJpaRepository.java
│   │   │   │
│   │   │   └── mapper/                  # Conversores
│   │   │       ├── EmployeeMapper.java
│   │   │       ├── PersonMapper.java
│   │   │       └── CompanyMapper.java
│   │   │
│   │   └── adapter/                     # Implementación de puertos
│   │       ├── EmployeeRepositoryAdapter.java
│   │       ├── PersonRepositoryAdapter.java
│   │       └── CompanyRepositoryAdapter.java
│   │
│   └── HexagonalEmployeesApplication.java  # Clase principal
│
├── src/main/resources/
│   └── application.properties           # Configuración
│
└── pom.xml                              # Dependencias Maven
```

---

## 💡 Explicación de Conceptos

### ¿Qué es un PUERTO?

Es una **interfaz** que define qué operaciones necesitamos. Por ejemplo:

```java
public interface EmployeeRepositoryPort {
    Employee save(Employee employee);
    Optional<Employee> findById(Integer id);
}
```

**NO dice CÓMO se hace, solo QUÉ se necesita.**

### ¿Qué es un ADAPTADOR?

Es la **implementación** del puerto. Por ejemplo:

```java
@Component
public class EmployeeRepositoryAdapter implements EmployeeRepositoryPort {
    // Aquí SÍ decimos CÓMO: usando JPA
}
```

Si mañana queremos cambiar a MongoDB, solo cambiamos el adaptador.

### ¿Por qué separar Dominio de Infraestructura?

- **Employee** (dominio): No tiene anotaciones de JPA
- **EmployeeEntity** (infraestructura): Tiene `@Entity`, `@Table`, etc.

**Ventaja**: El dominio es puro, sin dependencias técnicas. Más fácil de probar y mantener.

### ¿Qué es DDD (Domain-Driven Design)?

Es programar usando el **lenguaje del negocio**:
- En vez de "tabla employee", decimos "Empleado"
- Las reglas de negocio están en el dominio: `employee.isValid()`
- El código se entiende sin ser programador

---

## 🧪 Pruebas con Postman/cURL

### Crear una Persona

```bash
curl -X POST http://localhost:8080/api/persons \
  -H "Content-Type: application/json" \
  -d '{
    "id": "1234567890",
    "firstName": "Juan",
    "lastName": "Pérez",
    "cityId": "BOG"
  }'
```

### Crear un Empleado

```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "personId": "1234567890",
    "dateBirth": "1990-05-15",
    "epsId": 1,
    "arlId": 1,
    "pensionFundId": 1,
    "typeEmployeeId": 1
  }'
```

---

## 📝 Notas Adicionales

### Ventajas de esta Arquitectura

✅ **Independencia de frameworks**: El dominio no depende de Spring  
✅ **Facilidad para testing**: Se pueden probar las reglas sin base de datos  
✅ **Mantenibilidad**: Cada capa tiene una responsabilidad clara  
✅ **Escalabilidad**: Fácil agregar nuevos adaptadores (GraphQL, gRPC, etc.)

### Desventajas

❌ Más archivos y carpetas (puede parecer complejo al inicio)  
❌ Requiere disciplina para mantener la separación de capas  
❌ No es necesario para proyectos muy pequeños

---

## 👨‍💻 Autor

**Proyecto Académico - Arquitectura Hexagonal con Spring Boot**

Desarrollado para demostrar conocimientos en:
- Arquitectura de Software
- Domain-Driven Design (DDD)
- Buenas prácticas con Spring Boot
- Separación de responsabilidades

---

## 📚 Referencias

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Hexagonal Architecture (Alistair Cockburn)](https://alistair.cockburn.us/hexagonal-architecture/)
- [Domain-Driven Design](https://martinfowler.com/bliki/DomainDrivenDesign.html)

---

**¡Listo para ejecutar y probar! 🚀**