# 🌐 Documentación de Endpoints - API REST

Esta guía contiene todos los endpoints disponibles con ejemplos de JSON de entrada y salida.

---

## 📋 Índice

1. [Empleados (Employees)](#empleados-employees)
2. [Personas (Persons)](#personas-persons)
3. [Empresas (Companies)](#empresas-companies)

---

## 👨‍💼 EMPLEADOS (Employees)

### 1. Crear un Empleado

**Endpoint**: `POST /api/employees`

**Descripción**: Crea un nuevo empleado en el sistema.

**JSON de Entrada**:
```json
{
  "personId": "1234567890",
  "dateBirth": "1990-05-15",
  "epsId": 1,
  "arlId": 2,
  "pensionFundId": 3,
  "typeEmployeeId": 1
}
```

**JSON de Salida** (201 Created):
```json
{
  "id": 1,
  "personId": "1234567890",
  "dateBirth": "1990-05-15",
  "epsId": 1,
  "arlId": 2,
  "pensionFundId": 3,
  "typeEmployeeId": 1
}
```

**Ejemplo con cURL**:
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "personId": "1234567890",
    "dateBirth": "1990-05-15",
    "epsId": 1,
    "arlId": 2,
    "pensionFundId": 3,
    "typeEmployeeId": 1
  }'
```

**Códigos de Respuesta**:
- `201 Created`: Empleado creado exitosamente
- `400 Bad Request`: Datos inválidos (ej: personId vacío)

---

### 2. Obtener Todos los Empleados

**Endpoint**: `GET /api/employees`

**Descripción**: Devuelve una lista con todos los empleados registrados.

**JSON de Salida** (200 OK):
```json
[
  {
    "id": 1,
    "personId": "1234567890",
    "dateBirth": "1990-05-15",
    "epsId": 1,
    "arlId": 2,
    "pensionFundId": 3,
    "typeEmployeeId": 1
  },
  {
    "id": 2,
    "personId": "9876543210",
    "dateBirth": "1985-08-20",
    "epsId": 2,
    "arlId": 1,
    "pensionFundId": 2,
    "typeEmployeeId": 2
  }
]
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/employees
```

---

### 3. Obtener un Empleado por ID

**Endpoint**: `GET /api/employees/{id}`

**Descripción**: Busca un empleado específico por su ID.

**Parámetros**:
- `id` (Integer): ID del empleado

**JSON de Salida** (200 OK):
```json
{
  "id": 1,
  "personId": "1234567890",
  "dateBirth": "1990-05-15",
  "epsId": 1,
  "arlId": 2,
  "pensionFundId": 3,
  "typeEmployeeId": 1
}
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/employees/1
```

**Códigos de Respuesta**:
- `200 OK`: Empleado encontrado
- `404 Not Found`: Empleado no existe

---

### 4. Actualizar un Empleado

**Endpoint**: `PUT /api/employees/{id}`

**Descripción**: Actualiza la información de un empleado existente.

**Parámetros**:
- `id` (Integer): ID del empleado a actualizar

**JSON de Entrada**:
```json
{
  "personId": "1234567890",
  "dateBirth": "1990-05-15",
  "epsId": 2,
  "arlId": 3,
  "pensionFundId": 1,
  "typeEmployeeId": 2
}
```

**JSON de Salida** (200 OK):
```json
{
  "id": 1,
  "personId": "1234567890",
  "dateBirth": "1990-05-15",
  "epsId": 2,
  "arlId": 3,
  "pensionFundId": 1,
  "typeEmployeeId": 2
}
```

**Ejemplo con cURL**:
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "personId": "1234567890",
    "dateBirth": "1990-05-15",
    "epsId": 2,
    "arlId": 3,
    "pensionFundId": 1,
    "typeEmployeeId": 2
  }'
```

**Códigos de Respuesta**:
- `200 OK`: Actualizado correctamente
- `404 Not Found`: Empleado no existe

---

### 5. Eliminar un Empleado

**Endpoint**: `DELETE /api/employees/{id}`

**Descripción**: Elimina un empleado del sistema.

**Parámetros**:
- `id` (Integer): ID del empleado a eliminar

**Ejemplo con cURL**:
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

**Códigos de Respuesta**:
- `204 No Content`: Eliminado exitosamente

---

### 6. Buscar Empleados por Persona

**Endpoint**: `GET /api/employees/person/{personId}`

**Descripción**: Obtiene todos los empleados asociados a una persona.

**Parámetros**:
- `personId` (String): ID de la persona

**JSON de Salida** (200 OK):
```json
[
  {
    "id": 1,
    "personId": "1234567890",
    "dateBirth": "1990-05-15",
    "epsId": 1,
    "arlId": 2,
    "pensionFundId": 3,
    "typeEmployeeId": 1
  },
  {
    "id": 5,
    "personId": "1234567890",
    "dateBirth": "1990-05-15",
    "epsId": 2,
    "arlId": 1,
    "pensionFundId": 2,
    "typeEmployeeId": 2
  }
]
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/employees/person/1234567890
```

---

## 👤 PERSONAS (Persons)

### 1. Crear una Persona

**Endpoint**: `POST /api/persons`

**Descripción**: Registra una nueva persona en el sistema.

**JSON de Entrada**:
```json
{
  "id": "1234567890",
  "firstName": "Juan",
  "lastName": "Pérez García",
  "cityId": "BOG"
}
```

**JSON de Salida** (201 Created):
```json
{
  "id": "1234567890",
  "firstName": "Juan",
  "lastName": "Pérez García",
  "cityId": "BOG"
}
```

**Ejemplo con cURL**:
```bash
curl -X POST http://localhost:8080/api/persons \
  -H "Content-Type: application/json" \
  -d '{
    "id": "1234567890",
    "firstName": "Juan",
    "lastName": "Pérez García",
    "cityId": "BOG"
  }'
```

**Códigos de Respuesta**:
- `201 Created`: Persona creada exitosamente
- `400 Bad Request`: Datos inválidos

---

### 2. Obtener Todas las Personas

**Endpoint**: `GET /api/persons`

**Descripción**: Lista todas las personas registradas.

**JSON de Salida** (200 OK):
```json
[
  {
    "id": "1234567890",
    "firstName": "Juan",
    "lastName": "Pérez García",
    "cityId": "BOG"
  },
  {
    "id": "9876543210",
    "firstName": "María",
    "lastName": "Rodríguez López",
    "cityId": "MED"
  }
]
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/persons
```

---

### 3. Obtener una Persona por ID

**Endpoint**: `GET /api/persons/{id}`

**Descripción**: Busca una persona por su documento de identidad.

**Parámetros**:
- `id` (String): Documento de identidad

**JSON de Salida** (200 OK):
```json
{
  "id": "1234567890",
  "firstName": "Juan",
  "lastName": "Pérez García",
  "cityId": "BOG"
}
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/persons/1234567890
```

**Códigos de Respuesta**:
- `200 OK`: Persona encontrada
- `404 Not Found`: Persona no existe

---

### 4. Actualizar una Persona

**Endpoint**: `PUT /api/persons/{id}`

**Descripción**: Actualiza los datos de una persona.

**Parámetros**:
- `id` (String): Documento de identidad

**JSON de Entrada**:
```json
{
  "id": "1234567890",
  "firstName": "Juan Carlos",
  "lastName": "Pérez García",
  "cityId": "MED"
}
```

**JSON de Salida** (200 OK):
```json
{
  "id": "1234567890",
  "firstName": "Juan Carlos",
  "lastName": "Pérez García",
  "cityId": "MED"
}
```

**Ejemplo con cURL**:
```bash
curl -X PUT http://localhost:8080/api/persons/1234567890 \
  -H "Content-Type: application/json" \
  -d '{
    "id": "1234567890",
    "firstName": "Juan Carlos",
    "lastName": "Pérez García",
    "cityId": "MED"
  }'
```

---

### 5. Eliminar una Persona

**Endpoint**: `DELETE /api/persons/{id}`

**Descripción**: Elimina una persona del sistema.

**Parámetros**:
- `id` (String): Documento de identidad

**Ejemplo con cURL**:
```bash
curl -X DELETE http://localhost:8080/api/persons/1234567890
```

**Códigos de Respuesta**:
- `204 No Content`: Eliminada exitosamente

---

### 6. Buscar Personas por Ciudad

**Endpoint**: `GET /api/persons/city/{cityId}`

**Descripción**: Obtiene todas las personas que residen en una ciudad específica.

**Parámetros**:
- `cityId` (String): ID de la ciudad

**JSON de Salida** (200 OK):
```json
[
  {
    "id": "1234567890",
    "firstName": "Juan",
    "lastName": "Pérez García",
    "cityId": "BOG"
  },
  {
    "id": "5555555555",
    "firstName": "Ana",
    "lastName": "Martínez Cruz",
    "cityId": "BOG"
  }
]
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/persons/city/BOG
```

---

## 🏢 EMPRESAS (Companies)

### 1. Crear una Empresa

**Endpoint**: `POST /api/companies`

**Descripción**: Registra una nueva empresa en el sistema.

**JSON de Entrada**:
```json
{
  "nui": "900123456",
  "name": "Tech Solutions S.A.S.",
  "cityId": "BOG",
  "contactName": "Carlos Gómez",
  "emailCorp": "info@techsolutions.com",
  "emailContact": "carlos.gomez@techsolutions.com"
}
```

**JSON de Salida** (201 Created):
```json
{
  "nui": "900123456",
  "name": "Tech Solutions S.A.S.",
  "cityId": "BOG",
  "contactName": "Carlos Gómez",
  "emailCorp": "info@techsolutions.com",
  "emailContact": "carlos.gomez@techsolutions.com"
}
```

**Ejemplo con cURL**:
```bash
curl -X POST http://localhost:8080/api/companies \
  -H "Content-Type: application/json" \
  -d '{
    "nui": "900123456",
    "name": "Tech Solutions S.A.S.",
    "cityId": "BOG",
    "contactName": "Carlos Gómez",
    "emailCorp": "info@techsolutions.com",
    "emailContact": "carlos.gomez@techsolutions.com"
  }'
```

**Códigos de Respuesta**:
- `201 Created`: Empresa creada exitosamente
- `400 Bad Request`: Datos inválidos

---

### 2. Obtener Todas las Empresas

**Endpoint**: `GET /api/companies`

**Descripción**: Lista todas las empresas registradas.

**JSON de Salida** (200 OK):
```json
[
  {
    "nui": "900123456",
    "name": "Tech Solutions S.A.S.",
    "cityId": "BOG",
    "contactName": "Carlos Gómez",
    "emailCorp": "info@techsolutions.com",
    "emailContact": "carlos.gomez@techsolutions.com"
  },
  {
    "nui": "900654321",
    "name": "Innovación Digital Ltda.",
    "cityId": "MED",
    "contactName": "Laura Díaz",
    "emailCorp": "contacto@innovacion.com",
    "emailContact": "laura.diaz@innovacion.com"
  }
]
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/companies
```

---

### 3. Obtener una Empresa por NUI

**Endpoint**: `GET /api/companies/{nui}`

**Descripción**: Busca una empresa por su NUI (Número Único de Identificación).

**Parámetros**:
- `nui` (String): NUI de la empresa

**JSON de Salida** (200 OK):
```json
{
  "nui": "900123456",
  "name": "Tech Solutions S.A.S.",
  "cityId": "BOG",
  "contactName": "Carlos Gómez",
  "emailCorp": "info@techsolutions.com",
  "emailContact": "carlos.gomez@techsolutions.com"
}
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/companies/900123456
```

**Códigos de Respuesta**:
- `200 OK`: Empresa encontrada
- `404 Not Found`: Empresa no existe

---

### 4. Actualizar una Empresa

**Endpoint**: `PUT /api/companies/{nui}`

**Descripción**: Actualiza la información de una empresa.

**Parámetros**:
- `nui` (String): NUI de la empresa

**JSON de Entrada**:
```json
{
  "nui": "900123456",
  "name": "Tech Solutions Colombia S.A.S.",
  "cityId": "BOG",
  "contactName": "Carlos Alberto Gómez",
  "emailCorp": "contacto@techsolutions.com.co",
  "emailContact": "carlos.gomez@techsolutions.com.co"
}
```

**JSON de Salida** (200 OK):
```json
{
  "nui": "900123456",
  "name": "Tech Solutions Colombia S.A.S.",
  "cityId": "BOG",
  "contactName": "Carlos Alberto Gómez",
  "emailCorp": "contacto@techsolutions.com.co",
  "emailContact": "carlos.gomez@techsolutions.com.co"
}
```

**Ejemplo con cURL**:
```bash
curl -X PUT http://localhost:8080/api/companies/900123456 \
  -H "Content-Type: application/json" \
  -d '{
    "nui": "900123456",
    "name": "Tech Solutions Colombia S.A.S.",
    "cityId": "BOG",
    "contactName": "Carlos Alberto Gómez",
    "emailCorp": "contacto@techsolutions.com.co",
    "emailContact": "carlos.gomez@techsolutions.com.co"
  }'
```

---

### 5. Eliminar una Empresa

**Endpoint**: `DELETE /api/companies/{nui}`

**Descripción**: Elimina una empresa del sistema.

**Parámetros**:
- `nui` (String): NUI de la empresa

**Ejemplo con cURL**:
```bash
curl -X DELETE http://localhost:8080/api/companies/900123456
```

**Códigos de Respuesta**:
- `204 No Content`: Eliminada exitosamente

---

### 6. Buscar Empresas por Ciudad

**Endpoint**: `GET /api/companies/city/{cityId}`

**Descripción**: Obtiene todas las empresas ubicadas en una ciudad específica.

**Parámetros**:
- `cityId` (String): ID de la ciudad

**JSON de Salida** (200 OK):
```json
[
  {
    "nui": "900123456",
    "name": "Tech Solutions S.A.S.",
    "cityId": "BOG",
    "contactName": "Carlos Gómez",
    "emailCorp": "info@techsolutions.com",
    "emailContact": "carlos.gomez@techsolutions.com"
  },
  {
    "nui": "900789456",
    "name": "Software House Bogotá",
    "cityId": "BOG",
    "contactName": "Diana López",
    "emailCorp": "info@swhouse.com",
    "emailContact": "diana.lopez@swhouse.com"
  }
]
```

**Ejemplo con cURL**:
```bash
curl -X GET http://localhost:8080/api/companies/city/BOG
```

---

## 📝 Notas Importantes

### Códigos de Estado HTTP

| Código | Significado                      | Cuándo se usa                           |
|--------|----------------------------------|-----------------------------------------|
| 200    | OK                               | Operación exitosa (GET, PUT)            |
| 201    | Created                          | Recurso creado exitosamente (POST)      |
| 204    | No Content                       | Eliminación exitosa (DELETE)            |
| 400    | Bad Request                      | Datos inválidos o incompletos           |
| 404    | Not Found                        | Recurso no encontrado                   |

### Pruebas con Postman

1. Importa esta colección en Postman
2. Configura la URL base: `http://localhost:8080`
3. Asegúrate de que el servidor esté corriendo
4. Comienza creando personas antes de crear empleados

### Orden Sugerido para Pruebas

1. **Crear personas** → `POST /api/persons`
2. **Crear empresas** → `POST /api/companies`
3. **Crear empleados** → `POST /api/employees`
4. **Consultar datos** → `GET /api/employees`

---

**¡Listo para probar todos los endpoints! 🚀**