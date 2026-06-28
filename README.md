# REST Assured + Cucumber BDD API Automation Framework

Enterprise-grade API test automation framework built with **Java 17**, **Maven**, **REST Assured**, **Cucumber BDD**, **TestNG**, **ExtentReports**, and **Log4j2**.

---

## Tech Stack

| Layer              | Technology                          |
|--------------------|--------------------------------------|
| Language           | Java 17                              |
| Build Tool         | Maven                                |
| API Testing        | REST Assured 5.5.0                   |
| BDD                | Cucumber 7.18.1 (Gherkin)            |
| Test Runner        | TestNG 7.10.2                        |
| Reporting          | ExtentReports 5.1.2 + Cucumber HTML  |
| Logging            | Log4j2 (rolling, multi-file)         |
| JSON Mapping       | Jackson Databind                     |
| Test Data          | JavaFaker                            |
| Boilerplate        | Lombok                               |
| CI/CD              | GitHub Actions (included)            |

Demo API under test: **[reqres.in](https://reqres.in)** — a free public REST API, so the suite runs out of the box with zero setup. Swap the `base.uri` in the environment properties files to point at your own service.

---

## Project Structure

```
restassured-bdd-framework/
├── src/
│   ├── main/java/com/sumit/api/
│   │   ├── config/          # ConfigManager, Endpoints, RestAssuredConfigFactory
│   │   ├── clients/         # BaseApiClient, UserApiClient (request builders)
│   │   ├── models/          # POJOs (User, LoginRequest) - Lombok + Jackson
│   │   ├── utils/           # Logger, ExtentReportManager, Schema Validator, TestDataGenerator
│   │   └── listeners/       # RequestResponseLoggingFilter, ExtentReportListener (TestNG)
│   └── test/
│       ├── java/com/sumit/api/
│       │   ├── stepdefinitions/  # Gherkin step implementations
│       │   ├── hooks/            # Cucumber @Before/@After hooks
│       │   └── runners/          # TestRunner (Cucumber-TestNG bridge)
│       └── resources/
│           ├── features/         # .feature Gherkin files
│           ├── schemas/          # JSON Schema files for response validation
│           ├── testdata/         # Static JSON test data
│           ├── config/           # qa/dev/staging/prod .properties + log4j2.xml
│           └── cucumber.properties
├── testng.xml                # Suite definition, parallel execution config
├── pom.xml
└── .github/workflows/        # CI pipeline (GitHub Actions)
```

---

## Prerequisites

- **JDK 17+** installed and on your `PATH`
- **Maven 3.8+**
- An IDE — IntelliJ IDEA (recommended), Eclipse, or VS Code with the Java + Cucumber + TestNG plugins

---

## Getting Started (IDE Setup)

1. **Unzip** the project and open it in your IDE as a Maven project (IntelliJ: `File > Open` → select the folder, it auto-detects `pom.xml`).
2. Let Maven download all dependencies (first run only).
3. Install IDE plugins if prompted:
   - **Cucumber for Java**
   - **Gherkin**
   - **TestNG**
4. Right-click `testng.xml` → **Run**, or run `TestRunner.java` directly, or use Maven from the terminal (see below).

---

## Running the Tests

```bash
# Run the full suite (default: qa environment, all tags)
mvn clean test

# Run only smoke tests
mvn clean test -Dcucumber.filter.tags="@smoke"

# Run smoke OR regression, excluding negative
mvn clean test -Dcucumber.filter.tags="(@smoke or @regression) and not @negative"

# Run against a specific environment
mvn clean test -Denv=staging

# Combine env + tags
mvn clean test -Denv=qa -Dcucumber.filter.tags="@users"
```

Available environments: `qa`, `dev`, `staging`, `prod` (see `src/test/resources/config/`).

---

## Reports

After execution, two report formats are generated:

1. **ExtentReports (primary)** → `reports/ExtentReport_<timestamp>.html`
   Dark-themed dashboard with pass/fail breakdown, category tags, timeline, and per-scenario step logs.

2. **Cucumber native HTML/JSON/JUnit reports** → `test-output/cucumber-reports/`
   Useful for CI integrations (Jenkins Cucumber plugin, etc.) and the `rerun.txt` failed-scenario rerun file.

Open the ExtentReport HTML file in any browser — no server needed.

---

## Logs

Log4j2 writes to three separate rolling log files under `logs/`:

| File                  | Contents                                  |
|-----------------------|---------------------------------------------|
| `automation.log`      | All INFO+ logs across the run                |
| `error.log`           | ERROR-level logs only (fast failure triage)  |
| `api-traffic.log`     | Full request/response trace for every API call (method, URI, headers, body, status, response time) |

Logs roll over daily and at 10–20MB, retaining the last 15 archives (gzip-compressed) per appender — configured in `src/test/resources/config/log4j2.xml`.

---

## Framework Design Highlights

- **Layered architecture**: Step Definitions → API Clients → REST Assured config — no raw `given().when().then()` chains inside step definitions.
- **Environment-driven config**: `ConfigManager` resolves `base.uri`, timeouts, and API keys per environment, with JVM `-D` system property override support for CI flexibility.
- **POJO request/response models** with Lombok (`@Builder`, `@Data`) and Jackson `@JsonIgnoreProperties(ignoreUnknown = true)` for resilient deserialization.
- **JSON Schema validation** via REST Assured's `json-schema-validator` module — contract testing built in.
- **Custom request/response logging filter** attached to every REST Assured call — full audit trail without cluttering step definitions.
- **Thread-safe parallel execution**: Cucumber scenarios run in parallel via TestNG's `DataProvider(parallel = true)`; `ExtentTest` is assigned per-thread via `ThreadLocal` to prevent report cross-contamination.
- **Tag-based execution**: `@smoke`, `@regression`, `@negative`, `@users`, `@auth`, `@performance` — mix and match via `cucumber.filter.tags`.
- **Data-driven scenarios** using Cucumber `Scenario Outline` + `Examples`, plus `JavaFaker` for randomized data generation where needed.
- **CI-ready**: GitHub Actions workflow included — runs on push/PR, uploads ExtentReport, Cucumber report, and logs as build artifacts.

---

## Extending the Framework

**Add a new endpoint:**
1. Add the path constant to `Endpoints.java`.
2. Add a method to the relevant `*ApiClient` class (or create a new one extending `BaseApiClient`).
3. Add/extend a POJO in `models/` if needed.

**Add a new feature:**
1. Write the `.feature` file under `src/test/resources/features/`.
2. Implement step definitions under `src/test/java/.../stepdefinitions/`.
3. Tag scenarios appropriately (`@smoke`, `@regression`, etc.) for selective execution.

**Point at your own API:**
- Update `base.uri` (and `api.key` if applicable) in each `src/test/resources/config/{env}.properties` file.
- Adjust `Endpoints.java` and the POJOs in `models/` to match your service's contract.

---

## Author

Sumit Kumar Mohapatra — Software Quality Engineer (Test Automation)
