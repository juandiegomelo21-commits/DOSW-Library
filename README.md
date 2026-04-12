# DOSW-Library

Sistema de gestión de biblioteca desarrollado con Spring Boot como parte del laboratorio S08 de DOSW Company.

---

## Tecnologías utilizadas

| Tecnología | Versión |
|:-----------|:--------|
| Java | 21 |
| Spring Boot | 4.0.0 |
| Maven | - |
| Lombok | - |
| SpringDoc OpenAPI (Swagger) | 2.8.6 |
| JUnit 5 + Mockito | - |
| JaCoCo | 0.8.12 |
| SonarQube Plugin | 5.0.0.4389 |

---

## Cómo ejecutar el proyecto

```bash
git clone https://github.com/juandiegomelo21-commits/DOSW-Library.git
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

# Generar reporte JaCoCo
mvn jacoco:report

# Abrir reporte (Windows)
start target/site/jacoco/index.html
```

---

## Endpoints disponibles

### Books — `/api/books`

| Método | Endpoint | Descripción |
|:-------|:---------|:------------|
| GET | `/api/books` | Obtener todos los libros |
| GET | `/api/books/{bookId}` | Obtener libro por ID |
| POST | `/api/books` | Agregar un libro |
| PUT | `/api/books/{bookId}/availability` | Actualizar copias disponibles |

### Users — `/api/users`

| Método | Endpoint | Descripción |
|:-------|:---------|:------------|
| GET | `/api/users` | Obtener todos los usuarios |
| GET | `/api/users/{userId}` | Obtener usuario por ID |
| POST | `/api/users` | Registrar un usuario |

### Loans — `/api/loans`

| Método | Endpoint | Descripción |
|:-------|:---------|:------------|
| GET | `/api/loans` | Obtener todos los préstamos |
| GET | `/api/loans/{loanId}` | Obtener préstamo por ID |
| POST | `/api/loans` | Crear un préstamo |
| PUT | `/api/loans/{loanId}/return` | Devolver un libro |

---

## Estructura del proyecto

```
src/main/java/edu/eci/dosw/library/
├── controller/
│   ├── BookController.java
│   ├── UserController.java
│   ├── LoanController.java
│   ├── GlobalExceptionHandler.java
│   └── dto/
│       ├── BookDTO.java
│       ├── UserDTO.java
│       └── LoanDTO.java
├── core/
│   ├── model/
│   │   ├── Book.java
│   │   ├── User.java
│   │   └── Loan.java
│   ├── service/
│   │   ├── IBookService.java
│   │   ├── IUserService.java
│   │   ├── ILoanService.java
│   │   ├── BookService.java
│   │   ├── UserService.java
│   │   └── LoanService.java
│   ├── exception/
│   │   ├── BookNotAvailableException.java
│   │   ├── UserNotFoundException.java
│   │   └── LoanLimitExceededException.java
│   └── util/
│       ├── ValidationUtil.java
│       ├── IdGeneratorUtil.java
│       └── DateUtil.java
└── persistence/
    ├── BookRepository.java
    ├── UserRepository.java
    ├── LoanRepository.java
    └── inmemory/
        ├── InMemoryBookRepository.java
        ├── InMemoryUserRepository.java
        └── InMemoryLoanRepository.java
```

---

## Diagramas

### Diagrama general de componentes

![](/docs/componentes.png)

### Diagrama específico de componentes

![](/docs/especifico.png)

### Diagrama de clases

![](/docs/bases.png)

---

## Evidencias

### Swagger UI

![](/docs/swager.png)

### Ejecución de pruebas

<!-- imagen aqui -->


### Análisis estático SonarQube

![](docs/sonar.png)
---

## Resultados de cobertura

| Paquete | Instrucciones | Branches |
|:--------|:-------------|:---------|
| core/service | 100% | 92% |
| controller | 100% | n/a |
| core/model | 100% | n/a |
| core/util | 100% | 83% |
| **Total** | **89%** | **90%** |
