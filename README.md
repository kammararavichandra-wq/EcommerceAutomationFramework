# E-commerce Automation Framework

A Java-based test automation framework for UI and API testing, built using Selenium WebDriver, TestNG, Maven, and REST Assured.

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- REST Assured
- Maven
- Page Object Model (POM)
- TestNG HTML reports

## Project Features

### UI Automation
- Login validation with valid and invalid credentials
- Product listing verification
- Add-to-cart validation
- Checkout information and order overview validation

### API Automation
- HTTP GET request testing
- HTTP status code validation
- JSON response field validation

## Application Under Test

UI practice site: https://www.saucedemo.com/

API practice endpoint: https://jsonplaceholder.typicode.com/users/1

## Prerequisites

- Java JDK
- Eclipse IDE or another Java IDE
- Maven
- Google Chrome
- Internet access for the practice sites

## How to Run

1. Clone or download this repository.
2. Import it into Eclipse as an existing Maven project.
3. Update Maven dependencies.
4. Run individual test classes using **Run As → TestNG Test**.
5. Or run the full suite from the project root with `mvn test`.
6. View the TestNG reports in `test-output/` (Eclipse) or `target/surefire-reports/` (Maven).

## Project Structure

```text
src/test/java/
├── pages/
│   ├── LoginPage.java
│   ├── ProductsPage.java
│   └── CheckoutPage.java
└── tests/
    ├── LoginTest.java
    ├── ProductTest.java
    ├── CartTest.java
    ├── CheckoutTest.java
    └── ApiTest.java
```

## Notes

This is a learning and portfolio project using public practice applications and APIs. Test results depend on the availability of those services.

## Author

QA Automation / SDET Portfolio Project
