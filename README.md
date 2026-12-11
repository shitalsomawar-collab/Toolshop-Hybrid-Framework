# ToolShop Demo – Selenium Hybrid Automation Framework

A Java-based test automation framework for the **ToolShop Demo** web application. The framework combines Selenium WebDriver, Cucumber BDD, TestNG, Maven, and Allure reporting to organize and execute UI automation scenarios.

**Application under test:** https://practicesoftwaretesting.com/

## Technology Stack

- **Language:** Java
- **Browser automation:** Selenium WebDriver
- **BDD:** Cucumber
- **Test execution:** TestNG
- **Build and dependency management:** Maven
- **Reporting:** Allure Reports
- **IDE:** IntelliJ IDEA / Eclipse
- **Version control:** Git

Dependency and plugin versions are maintained in the project's `pom.xml` file.

## Framework Structure

The project follows a Page Object Model (POM) approach. Browser setup, reusable Selenium operations, page objects, test data, waits, and Cucumber step definitions are kept in separate packages.

```text
com.HybridFramework
|
|-- pom.xml
|-- testng.xml
|-- src
    |-- main
    |   |-- java
    |   |   |-- com.HybridFramework
    |   |       |-- Base
    |   |       |   |-- DriverManager.java
    |   |       |   |-- Keyword.java
    |   |       |   |-- SetupDriver.java
    |   |       |
    |   |       |-- Exceptions
    |   |       |   |-- InvalidLocatorException.java
    |   |       |   |-- NoSuchBrowserException.java
    |   |       |
    |   |       |-- pages
    |   |       |   |-- AccountPage.java
    |   |       |   |-- Categories.java
    |   |       |   |-- HandToolProductPage.java
    |   |       |   |-- InvoicePage.java
    |   |       |   |-- LoginPage.java
    |   |       |   |-- ProfilePage.java
    |   |       |   |-- RegistrationPage.java
    |   |       |
    |   |       |-- utils
    |   |           |-- Locator.java
    |   |           |-- TestData.java
    |   |           |-- TestListener.java
    |   |           |-- WaitFor.java
    |   |
    |   |-- resources
    |
    |-- test
        |-- java
        |   |-- com.HybridFramework.stepDefinitions
        |   |   |-- CategoriesSteps.java
        |   |   |-- HandToolSteps.java
        |   |   |-- LoginSteps.java
        |   |   |-- ProfileSteps.java
        |   |   |-- RegistrationSteps.java
        |   |
        |   |-- runner
        |       |-- Runner.java
        |
        |-- resources
            |-- Features
                |-- 01_Registration1.feature
                |-- 02_Login.feature
                |-- (other feature files)
```

> The tree above reflects the package and class names visible in the supplied project screenshots. Add any additional feature files or classes that are present in your local project.

## Framework Components

### Base

- **DriverManager:** Manages access to the WebDriver instance.
- **Keyword:** Contains reusable browser and element interaction operations used by the framework.
- **SetupDriver:** Handles browser setup and teardown operations.

### Page Objects

Page classes represent the pages or major areas of the ToolShop application. They keep page locators and page-level actions separate from Cucumber step definitions.

Current page classes include registration, login, account, profile, product categories, Hand Tools products, and invoice pages.

### Utilities

- **Locator:** Supports reusable locator handling.
- **TestData:** Stores or provides test data used by the scenarios.
- **TestListener:** Contains test execution listener functionality.
- **WaitFor:** Provides reusable wait operations.

### Step Definitions and Runner

Cucumber step definitions connect Gherkin steps to Java page-object methods. `Runner.java` uses `AbstractTestNGCucumberTests` and the Cucumber TestNG integration to execute feature files. The runner configuration also includes the Allure Cucumber plugin.

## Functional Test Coverage

The framework is used to automate ToolShop workflows such as:

- User registration and registration-field validations.
- Login with valid and invalid credentials.
- Product category navigation and category selection.
- Hand Tools product listing and product selection.
- Adding a selected product to the shopping cart and validating cart contents.
- Checkout, payment-method selection, and order confirmation.
- Account and profile-related scenarios.

The exact scenarios executed are defined in the `.feature` files under `src/test/resources/Features`.

## Prerequisites

Install and configure the following before running the framework:

1. A JDK compatible with the Java compiler settings in `pom.xml`.
2. Apache Maven.
3. IntelliJ IDEA or Eclipse.
4. A supported browser such as Google Chrome.
5. Git, if you are cloning or updating the repository.

## Clone the Repository

Use your repository URL in place of `<repository-url>`:

```bash
git clone <repository-url>
cd com.HybridFramework
```

Open the project in IntelliJ IDEA or Eclipse and allow Maven to load the dependencies declared in `pom.xml`.

## Execute the Tests

From the project root directory, run the TestNG Cucumber runner:

```bash
mvn clean test -Dtest=Runner
```

You can also run the `Runner` class from the IDE using **Run as TestNG Test**. The feature path, glue package, and reporting plugin are configured in `Runner.java`.

## Allure Reports

The Cucumber Allure plugin writes test execution data to the Allure results directory when configured in the project. If the Allure command-line tool is installed, you can view the results with:

```bash
allure serve allure-results
```

Or generate a report folder:

```bash
allure generate allure-results --clean -o allure-report
```

`allure-results` and `allure-report` are generated output folders. They should generally not be committed to Git.

## Git Ignore Recommendations

Add the following entries to the `.gitignore` file in the project root to avoid committing generated files and local IDE output:

```gitignore
target/
test-output/
allure-results/
allure-report/
.idea/
*.iml
mylog*.txt
```

## Notes

- Keep locators and page-specific actions in page classes rather than duplicating them in step definitions.
- Reuse page-object methods from step definitions to reduce duplicate automation code.
- Use Cucumber `Background` for common business steps within a feature and Cucumber hooks for scenario setup and cleanup.
- Keep test data and credentials out of source control when they are sensitive. Use local configuration or environment variables for secrets.
- Review `pom.xml` for the exact dependency versions, Maven plugins, Java compiler level, and test execution configuration.
