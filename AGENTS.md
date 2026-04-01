# AGENTS.md - AI Coding Guide for Capgemini Pet Shop

## Project Overview
A distributed **Spring Boot 3.2.3** pet shop management system with:
- **Backend** (port 8082, context path `/api`): REST API handling 10+ entities (Pets, Customers, Employees, Grooming Services, Vaccinations, etc.)
- **Frontend** (Thymeleaf + RestTemplate): HTML-based UI with team member-specific API exploration pages
- **Database**: MySQL (localhost:3306/petshop) with 15+ complex relationships

## Build & Execution

### Local Development Setup
```bash
# Backend build and test
cd backend && ./mvnw clean install
./mvnw spring-boot:run  # Starts on http://localhost:8082/api

# Frontend build and test  
cd frontend && ./mvnw clean install
./mvnw spring-boot:run  # Starts on http://localhost:8080

# Run all tests
./mvnw test -f backend/pom.xml
./mvnw test -f frontend/pom.xml
```

**Key constraint**: MySQL must be running with database `petshop`, credentials: `remote_user:password`

## Architecture Patterns

### 1. **Service-Repository-DTO Hierarchy**
Each domain entity follows this pattern:
- **Entity** (e.g., `Pet.java`): JPA entity with relationships, uses Lombok `@Data`
- **Interface Service** (e.g., `PetService.java`): Defines contract (getAll, getById, create, update, patch, domain-specific queries)
- **ServiceImpl** (e.g., `PetServiceImpl.java`): Implements with `@Service`, injects repository, handles business logic
- **Repository** (e.g., `PetRepository.java`): Extends `JpaRepository<Entity, Long>` with custom queries
- **DTO** (e.g., `PetDTO.java`): Validation annotations (`@NotBlank`, `@Min`, `@Positive`) via `jakarta.validation.constraints`
- **Controller** (e.g., `PetController.java`): REST endpoints with `@CrossOrigin("*")`, uses `@RequiredArgsConstructor` for dependency injection

### 2. **Complex Many-to-Many Relationships**
Pets have multiple `@ManyToMany` relationships with Grooming Services, Vaccinations, Pet Foods, and Suppliers through join tables:
```java
@ManyToMany
@JoinTable(name = "pet_grooming_relationship", ...)
@JsonIgnore  // Always use @JsonIgnore on collection fields to prevent circular references
private List<GroomingService> groomingServices;
```
**Critical**: Each such field in entity MUST have `@JsonIgnore` to avoid infinite serialization loops.

### 3. **Controller Endpoint Patterns**
Standard CRUD + specialized operations:
- `GET /entity` → getAll()
- `GET /entity/{id}` → getById(Long id)
- `POST /entity` → create(DTO)
- `PUT /entity/{id}` → update(Long id, DTO)
- `PATCH /entity/{id}` → patch(Long id, Map<String,Object> fields)
- Domain queries: `GET /entity/filterBy/value` → getPetsByBreed(String), getPetsByCategory(String), etc.
- Pagination: `GET /entity?page=0&size=10&sortField=name&sortDir=asc` → getPaginated()

### 4. **Frontend-to-Backend Communication**
Frontend uses injected `RestTemplate` bean (defined in `FrontendApplication`) to call backend:
```java
@Bean
public RestTemplate restTemplate() {
    return new RestTemplate();
}
```
Frontend UI divided by team member responsibility (member1.html → member5.html), each exposing different entity APIs.

## Critical Files & Conventions

| Component | Key Files |
|-----------|-----------|
| Backend APIs | `backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/{controller,service,repository,dto,entity}/*.java` |
| Configuration | `backend/src/main/resources/application.properties` (DB: localhost, port 8082, context `/api`) |
| Database Setup | `spring.jpa.hibernate.ddl-auto=update` auto-creates schema |
| Frontend UI | `frontend/src/main/resources/templates/{index,member1-5,results}.html` |
| Tests | `backend/src/test/**/*Test.java` uses JUnit 5 + Mockito |

## Development Workflow

1. **Adding an Entity**:
   - Create Entity class in `entity/` with `@Entity`, `@Table`, Lombok `@Data`
   - Create Repository extending `JpaRepository`
   - Define Service interface, then ServiceImpl with `@Service`
   - Create DTO with validation annotations
   - Generate Controller with standard CRUD + domain queries

2. **Testing**:
   - Mock service layer with `@Mock` + `@InjectMocks`
   - Use MockMvc for controller testing
   - Test database uses H2 (in-memory, declared in pom.xml as test scope)

3. **Build Issues**:
   - Lombok annotation processing configured in `maven-compiler-plugin` with `<parameters>true</parameters>`
   - If IDE doesn't recognize Lombok, rebuild with `./mvnw clean compile`

## Validation & Data Constraints
All DTOs use `jakarta.validation.constraints` (Java EE 11 namespace):
- `@NotBlank(message="...")` for strings
- `@NotNull` for required objects
- `@Min/@Max`, `@Positive`, `@Size` for numeric/string bounds
- Example from PetDTO: age 0-30, name/breed required, price > 0

## External Integrations
- **Swagger/OpenAPI**: `springdoc-openapi-starter-webmvc-ui:2.3.0` auto-generates API docs (accessible at `/api/swagger-ui.html` when running backend)
- No external messaging or caching; pure REST synchronous calls

## Common Pitfalls
1. **Forgetting @JsonIgnore** on entity collection fields → causes JSON infinite loops
2. **Mismatched ports/context paths** → frontend can't reach backend if endpoints wrong
3. **Missing @RequiredArgsConstructor** in controllers → dependency injection fails
4. **Not using @CrossOrigin("*")** on controllers → CORS errors from frontend
5. **Mixing entity models and DTOs** → violates layer separation

