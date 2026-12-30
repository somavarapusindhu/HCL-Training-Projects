# Cucumber SauceDemo Login Project

## Requirements
- JDK 17 or later
- IntelliJ IDEA
- Maven
- Google Chrome

## Project structure
```text
Cucumber/
├── pom.xml
└── src/
    └── test/
        ├── java/
        │   ├── pages/LoginPage.java
        │   ├── runner/TestRunner.java
        │   └── stepdefinitions/LoginSteps.java
        └── resources/
            ├── features/login.feature
            └── log4j2.xml
```

## Run in IntelliJ
1. Open the folder containing `pom.xml` as a project.
2. If prompted, choose **Load Maven Project**.
3. Wait for Maven dependencies to finish downloading.
4. Open `src/test/java/runner/TestRunner.java`.
5. Right-click the class and select **Run 'TestRunner'**.

You can also run `mvn clean test` from the terminal.

## Reports
After execution, check:
- `target/cucumber-report.html`
- `target/cucumber-report.json`

The test uses SauceDemo's public demo credentials: `standard_user` / `secret_sauce`.
ChromeDriver is managed by Selenium Manager; a compatible Chrome installation and internet access may be needed on the first run.
