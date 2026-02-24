# Employee Management & Payroll System

Spring Boot REST API demonstrating layered architecture (domain, service, controller), design patterns (Builder, Factory, Repository, Singleton), and DDD-lite principles.

## Architecture

**Domain Layer**: Immutable domain objects with composition/aggregation
- `Employee` (immutable, built via Builder)
- `Salary` (calculates gross, tax, net)
- `Address` (composition)
- `Department`, `Role` (aggregation)

**Utility**: Validation helpers
- `ValidationUtil`: email, ID, salary range, age validation

**Factory**: Object creation
- `EmployeeFactory`: creates full-time and part-time employees

**Repository**: Data access (in-memory implementation)
- `IEmployeeRepository` interface
- `InMemoryEmployeeRepository` implementation
- Singleton-injected into `EmployeeService`

**Service Layer**: Business logic
- `EmployeeService`: CRUD, salary calculation, promotions, bonus application

**Controller**: REST endpoints
- `EmployeeController`: HTTP API for employee management

## Build & Run

**With Maven installed** (add to PATH):
```bash
mvn clean install
mvn spring-boot:run
```

**Via VS Code tasks**:
- Build: `Ctrl+Shift+B` (or Terminal → Run Build Task)
- Run: `Ctrl+Shift+B` (or Terminal → Run Test Task)

## Test

```bash
mvn test
```

Tests verify:
- Bonus application
- Employee promotion
- Net salary calculation

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/employees` | Create employee |
| GET | `/employees/{id}` | Get employee by ID |
| GET | `/employees` | Get all employees |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |
| POST | `/employees/{id}/bonus` | Apply bonus |

## Example Request

```json
POST /employees
{
  "id": "emp-001",
  "name": "John Doe",
  "email": "john@example.com",
  "age": 30,
  "street": "123 Main St",
  "city": "Metro",
  "state": "CA",
  "postalCode": "90210",
  "country": "USA",
  "departmentId": "dept-1",
  "departmentName": "Engineering",
  "roleId": "role-1",
  "roleTitle": "Senior Developer",
  "employmentType": "FULL_TIME",
  "baseSalary": 5000.00
}
```

## Project Setup

- Java 17
- Spring Boot 3.2.5
- Maven 3.9.12
- JUnit 5
