# Student API Automation Framework

A Java-based REST API automation framework built using REST Assured, TestNG, Cucumber BDD, and Java Faker. It supports reusable API testing, dynamic test data generation, request and response handling, and Extent Reports integration.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Maven | Build and dependency management |
| REST Assured 5.5.6 | REST API automation |
| TestNG 7.11.0 | Test execution |
| Cucumber 7.15.0 | BDD and Gherkin |
| Java Faker 1.0.2 | Dynamic test data generation |
| Jackson 2.20.1 | JSON serialization and deserialization |
| JSON Schema Validator | API response schema validation |
| Extent Reports 5.1.2 | Test execution reporting |
| Git & GitHub | Version control |

## Project Structure

```text
Student-API-Automation-Framework/
├── src/
│   └── test/
│       ├── java/
│       │   ├── cucumber/
│       │   │   ├── common/
│       │   │   ├── datageneration/
│       │   │   ├── request/
│       │   │   ├── response/
│       │   │   ├── stepdef/
│       │   │   └── validation/
│       │   ├── listeners/
│       │   │   └── ExtentReportListener.java
│       │   └── runner/
│       │       └── TestRunner.java
│       └── resources/
│           ├── Feature/
│           │   └── CucumberScenarioExample.feature
│           ├── META-INF/
│           │   └── services/
│           ├── create-student-request.json
│           └── extent.properties
├── pom.xml
├── .gitignore
└── README.md
```

## Prerequisites

- Java JDK 21
- Apache Maven
- IntelliJ IDEA
- Git

Verify Java and Maven installation:

```bash
java -version
mvn -version
```

## Framework Features

- REST API automation using REST Assured.
- Cucumber BDD with Gherkin feature files.
- Cucumber integrated with TestNG.
- Page-independent reusable API request handling.
- Java Faker for dynamic test data generation.
- POJO-based request and response handling.
- JSON serialization and deserialization using Jackson.
- HTTP status code validation.
- Response data validation.
- JSON Schema validation support.
- Path parameter extraction and handling.
- Extent Reports integration.

## API Test Workflow

The current student creation scenario covers:

1. Generate dynamic student data using Java Faker.
2. Send a POST request to create a student.
3. Validate the HTTP response status code.
4. Extract the generated student ID from the POST response.
5. Send a GET request using the extracted student ID.

## Cucumber BDD

Feature files are maintained under:

`src/test/resources/Feature/`

Step definitions are maintained under:

`src/test/java/cucumber/stepdef/`

Cucumber scenarios are executed through the TestNG runner:

`src/test/java/runner/TestRunner.java`

Run the framework through IntelliJ IDEA Maven Lifecycle or execute:

```bash
mvn clean test
```

## Test Reporting — Extent Reports

Extent Reports integration is configured using:

- `ExtentReportListener.java`
- `extent.properties`
- Extent Reports TestNG and Cucumber dependencies.

Generated report output is maintained separately from source code and excluded from Git using `.gitignore`.

## Latest Test Execution

**Verified execution: 18 December 2026**

| Metric | Result |
|---|---:|
| Tests executed | 1 |
| Passed | 1 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

## Repository

GitHub: https://github.com/Sherryy-7/Java-REST-Assured-API-Automation-Framework

---

Developed by **Shehroz**.
