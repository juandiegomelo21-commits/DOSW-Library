# 📚 DOSW-Library

Sistema de gestión de biblioteca desarrollado con Spring Boot como parte del laboratorio S08 de DOSW Company.

---

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.0.0
- Maven
- Lombok
- Swagger / SpringDoc OpenAPI 2.8.6
- JUnit 5 + Mockito
- JaCoCo (cobertura de pruebas)
- SonarQube (análisis estático)

---

## Cómo ejecutar el proyecto
```bash
git clone https://github.com/TU_USUARIO/DOSW-Library.git
cd DOSW-Library
mvn spring-boot:run
```

Una vez iniciado, abre Swagger en el navegador:
```
http://localhost:8080/swagger-ui.html
```

---

## Ejecutar pruebas y cobertura
```bash
# Correr todas las pruebas
mvn test

# Abrir reporte de cobertura
start target/site/jacoco/index.html
```

---

## Endpoints disponibles

### Books — `/api/books`

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/books` | Obtener todos los libros |
| GET | `/api/books/{id}` | Obtener libro por ID |
| POST | `/api/books?copies=N` | Agregar un libro |
| PATCH | `/api/books/{id}/availability` | Actualizar disponibilidad |

### Users — `/api/users`

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/users` | Obtener todos los usuarios |
| GET | `/api/users/{id}` | Obtener usuario por ID |
| POST | `/api/users` | Registrar un usuario |

### Loans — `/api/loans`

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/loans` | Obtener todos los préstamos |
| POST | `/api/loans` | Crear un préstamo |
| PATCH | `/api/loans/{id}/return` | Devolver un libro |
| GET | `/api/loans/user/{userId}` | Préstamos por usuario |

---

## Diagramas

### Diagrama general de componentes

<!-- Pega aquí la imagen del diagrama general -->

### Diagrama específico de componentes

<!-- Pega aquí la imagen del diagrama específico -->

### Diagrama de clases

<!-- Pega aquí la imagen del diagrama de clases -->

---

## Evidencias

### Swagger UI funcionando

<!-- Captura de Swagger con los endpoints -->

### Ejecución de pruebas

<!-- Captura del resultado de mvn test -->

### Cobertura JaCoCo

<!-- Captura del reporte de cobertura -->

### Análisis estático SonarQube

<!-- Captura del análisis de SonarQube -->

---

## Resultados de cobertura

| Paquete | Instrucciones | Branches |
|---|---|---|
| service | 100% | 92% |
| controller | 100% | n/a |
| model | 100% | n/a |
| util | 100% | 83% |
| **Total** | **89%** | **90%** |

---

## Estructura del proyecto
```
src/main/java/edu/eci/dosw/library/
├── controller/
│   ├── BookController.java
│   ├── UserController.java
│   └── LoanController.java
├── service/
│   ├── BookService.java
│   ├── UserService.java
│   └── LoanService.java
├── model/
│   ├── Book.java
│   ├── User.java
│   └── Loan.java
├── util/
│   ├── ValidationUtil.java
│   └── LibraryProperties.java
└── exception/
    ├── BookNotAvailableException.java
    └── GlobalExceptionHandler.java
```