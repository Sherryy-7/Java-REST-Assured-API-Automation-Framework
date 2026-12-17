# Java REST Assured API Automation Framework

A Java-based REST API automation framework built using REST Assured, TestNG, and Cucumber BDD. The framework demonstrates API testing through reusable request specifications, data-driven test scenarios, POJO serialization/deserialization, JSON validation, and automated reporting.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Maven | Build and dependency management |
| REST Assured 5.5.6 | REST API automation |
| TestNG 7.11.0 | Test execution and assertions |
| Cucumber 7.15.0 | BDD and Gherkin |
| Allure 2.33.0 | Test reporting integration |
| Java Faker 1.0.2 | Dynamic test data generation |
| Jackson 2.20.1 | JSON serialization and deserialization |
| JSON Schema Validator | JSON response schema validation |
| Git & GitHub | Version control |

## Project Structure

```text
API-Automation/
├── backend/
│   └── student-app-0.0.1-SNAPSHOT.jar
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/sj/
│   └── test/
│       ├── java/
│       │   ├── runner/
│       │   │   └── TestRunner.java
│       │   ├── stepdefinition/
│       │   │   ├── CucumberStepDefinition.java
│       │   │   └── stepdefinition.java
│       │   ├── DataGeneration.java
│       │   ├── PostTest.java
│       │   ├── RequestPayload.java
│       │   ├── SampleTest.java
│       │   ├── StudentRequest.java
│       │   └── StudentResponse.java
│       └── resources/
│           ├── test/
│           │   ├── CucumberScenarioExample.feature
│           │   └── login.feature
│           └── create-student-request.json
├── pom.xml
└── README.md
```

## Prerequisites

Make sure the following are installed:

- Java JDK 21
- Apache Maven 3.9+
- IntelliJ IDEA or another Java IDE
- Git

Verify Java and Maven:

```bash
java -version
mvn -version
```

## Backend Setup

This project includes a sample Student API backend JAR.

Start the backend from the project root:

```bash
java -jar backend/student-app-0.0.1-SNAPSHOT.jar
```

The application runs locally on port `8080`.

### Swagger UI

http://localhost:8080/swagger-ui.html

### API Documentation

http://localhost:8080/v2/api-docs

Keep the backend running while executing API tests.

## Running the Tests

Run all tests using Maven:

```bash
mvn clean test
```

Alternatively, use IntelliJ IDEA's Maven Lifecycle:
1. Run `clean`.
2. Run `test`.

## API Test Coverage

The framework currently demonstrates:

- GET API requests
- POST API requests
- HTTP status code validation
- Response body validation
- JSON path assertions
- Request and response specifications
- Path parameter handling
- POJO-based request payloads
- JSON file-based request payloads
- Jackson serialization and deserialization
- Java Faker dynamic test data
- TestNG hard and soft assertions
- Cucumber BDD scenarios using Gherkin

## Cucumber BDD

Feature files are maintained under:

`src/test/resources/test/`

Current scenarios cover:
- Retrieving student records.
- Creating a student using data-driven Gherkin steps.

Cucumber execution is integrated with TestNG through `TestRunner.java`.

## Test Reports

Maven Surefire generates TestNG reports in:

`target/surefire-reports/`

Available reports include:

- `index.html`
- `emailable-report.html`
- `testng-results.xml`
- `TEST-TestSuite.xml`

Open `target/surefire-reports/index.html` in a browser to review the TestNG execution report.

Allure integration is configured in the Cucumber runner and REST Assured dependencies. Allure report generation is subject to separate CLI/results verification.

## Latest Test Execution

**Latest verified execution: 17 December 2026**

| Metric | Result |
|---|---:|
| Tests executed | 15 |
| Passed | 15 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

## Future Enhancements

- GitHub Actions CI/CD integration
- Enhanced reusable API utilities
- Expanded JSON Schema validation coverage
- Additional positive and negative API scenarios
- Enhanced Allure reporting and execution history

## Repository

GitHub: https://github.com/Sherryy-7/Java-REST-Assured-API-Automation-Framework

---

Developed by **Shehroz**.