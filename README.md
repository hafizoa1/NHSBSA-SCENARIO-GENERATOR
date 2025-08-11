# Random IT Scenario Generator

A RESTful API that generates realistic IT troubleshooting scenarios based on user-specified technology, role, and environment inputs.

## Architectural Overview for Assessors

This project is a RESTful API built with **Spring Boot** following a classic **Layered Architecture** to ensure a clear separation of concerns, maintainability, and testability.

## Project Structure

The application is organized into standard packages:

* `controller`: This layer handles incoming HTTP requests and routes them to the appropriate service. It is responsible for the web layer, including request validation and formatting the final response.
* `service`: This contains the core business logic of the application. It is intentionally decoupled from the web layer, making it reusable and easy to test.
* `model`: This defines the Plain Old Java Objects (POJOs) for data transfer (`DTOs`) and the core `Scenario` entity.
* `utils`: This houses static data and utility classes, such as the `Data` class containing the predefined scenario components.

## Usage

**Endpoint:** `POST /api/v1/scenarios/generate`

**Request:**
```json
{
  "technology": "Cloud Computing",
  "role": "System Administrator", 
  "environment": "Production"
}
```

**Response:**
```json
{
  "technology": "Cloud Computing",
  "role": "System Administrator",
  "environment": "Production",
  "scenario": {
    "challenge": "System performance is severely degraded",
    "incident": "Users unable to access critical systems", 
    "troubleShooting": "Check system logs for error messages"
  }
}
```

## Key Architectural Decisions

1. **Separation of Concerns**: The application strictly separates its responsibilities. The `ScenarioController` handles HTTP communication, while the `ScenarioService` encapsulates the core logic for generating scenarios.

2. **Scenario Generation Logic**: The `ScenarioService` implements a key requirement of the project by generating a completely random scenario. It randomly selects a challenge, incident, and troubleshooting step from a predefined dataset and then incorporates all user inputs (`role`, `environment`, `technology`) into a cohesive final narrative.

3. **Test-Driven Development (TDD)**: The project was developed with a TDD mindset. Unit tests were written to fail on specific requirements (e.g., the scenario text must contain the user's role) before the corresponding implementation was added. This approach ensured comprehensive test coverage and verified that all project requirements were met.

4. **Modern Java and Spring Practices**:
    * **Dependency Injection**: Dependencies are managed via `@Autowired` and constructor injection for loose coupling and improved testability.
    * **Immutability and Lombok**: DTO and model classes use Lombok annotations (`@Data`, `@Builder`) to reduce boilerplate and promote immutability where appropriate.
    * **Validation**: Input validation is performed at the controller level using `@Valid` and standard `jakarta.validation` annotations to ensure data integrity before it reaches the service layer.

## Technical Stack

- Java 17
- Spring Boot 3.5.4
- Spring Web MVC
- Jakarta Validation
- JUnit 5
- Mockito
- Lombok
- Gradle

## Running the Application

1. Clone the repository
2. Run `./gradlew bootRun`
3. Access the API at `http://localhost:8080/api/v1/scenarios/generate`

## Running Tests

```bash
./gradlew test
```

The test suite includes comprehensive unit tests for both the service layer (business logic) and controller layer (web layer) following TDD principles.