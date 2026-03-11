# Amazon Electronics QA Automation Framework

This project is a production-level, Data-Driven test automation framework constructed in Java using Selenium WebDriver, TestNG, Maven, Page Object Model (POM), Extent Reports, and Log4j2.

## Features Included
- **Thread-safe Parallel Execution**: Provided via `DriverFactory` and `ThreadLocal`.
- **Page Object Model (POM)**: Maintained in `pages` using `@FindBy`.
- **Data-Driven Testing (DDT)**: Configured in `CategoryTest` using Apache POI (`ExcelReader`).
- **Advanced Reporting**: Implemented Extent Reports with automatic screenshot attachments on failure.
- **Fail-Retry Mechanism**: Integrated TestNG `IRetryAnalyzer`.
- **Comprehensive Logging**: Log4j2 setup for both Console and `automation.log` files.
- **Centralized Configuration**: `ConfigManager` reading from `config.properties`.

## Prerequisites
- **Java JDK 11+** installed and set in PATH.
- **Maven** installed and set in PATH.

## Getting Started

### 1. Generate Test Data Excel
Before executing the tests, generate the base test data (`testdata.xlsx`) by compiling and running the included utility script:
```bash
mvn test-compile exec:java -Dexec.mainClass="utils.DataGenerator" -Dexec.classpathScope=test
```
This script creates the `src/test/resources/testdata.xlsx` utilized by the `CategoryTest`.

### 2. Execute Tests
To execute parallel tests utilizing `testng.xml`:
```bash
mvn clean test
```

### 3. View Reports
Upon test completion, an interactive HTML report is generated inside the `/reports` directory. Screenshots for any failed tests will be found under `/reports/screenshots/`.
