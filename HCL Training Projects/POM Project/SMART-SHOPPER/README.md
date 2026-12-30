# SMART-SHOPPER – Selenium POM Automation

## Technology
- Java 17+
- Selenium WebDriver 4
- Maven
- TestNG
- Page Object Model (POM)
- SauceDemo: https://www.saucedemo.com/

## Demo credentials
- Username: standard_user
- Password: secret_sauce

Use only the public demo credentials on SauceDemo. Do not enter personal or real payment information.

## Run
1. Open this folder as a Maven project in IntelliJ IDEA.
2. Make sure Java and Maven are configured.
3. Allow Maven to download dependencies.
4. Run `testing.xml` from IntelliJ, or execute `mvn clean test` in the project terminal.
5. TestNG reports are generated under `target/surefire-reports`.

Selenium Manager normally obtains the appropriate browser driver automatically. Make sure the selected browser is installed.

## Notes
- Locators and page methods are kept in `pages`.
- Reusable Selenium actions and explicit waits are in `extensions/CommonExtensions.java`.
- Browser setup and cleanup are in `config/Configuration.java`.
- Test scenarios and assertions are in `tests`.
- The `ProductDetailsPage` is provided as a reusable page object; add a product-details navigation test if you want to exercise it.
