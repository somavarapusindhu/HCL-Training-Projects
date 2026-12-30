# Selenium WebDriver – Java Real-Time Browser Controls

This Maven/TestNG project implements the student problem statement in
`Selenium_Browser_Controls_Real_Time_Case_Study_Student_Problem.pdf`.

## Technology
- Java 17+
- Selenium WebDriver 4.27.0
- TestNG 7.11.0
- Maven
- Chrome (default) or Edge

## Project structure
- `base/BaseTest.java` – browser setup, waits, teardown and page evidence
- `utils/ConfigReader.java` – reads `config.properties`
- `tests/BrowserLaunchAndWindowTests.java` – BR-01 to BR-03 and window controls
- `tests/DemoBlazeJourneyTests.java` – BR-04, BR-05 and BR-14
- `tests/WindowAndDialogTests.java` – BR-06 to BR-10
- `tests/FrameTests.java` – BR-11
- `tests/CookieAndTimeoutTests.java` – BR-12 and BR-13
- `tests/SessionTerminationTests.java` – BR-15
- `testng.xml` – suite configuration

## Run in IntelliJ IDEA or Eclipse
1. Install JDK 17 or later and Maven.
2. Import the folder as an existing Maven project.
3. Ensure Chrome or Edge is installed.
4. Selenium Manager normally resolves the matching browser driver automatically.
5. Open `src/test/resources/config.properties` and choose `browser=chrome` or `browser=edge`.
6. Run `testng.xml` as a TestNG suite, or run `mvn clean test` from the project root.

## Execution evidence
Test methods print the page title, current URL and window handles after major navigation or context switches. Maven Surefire reports are generated under `target/surefire-reports/`.

## Important notes
- Tests use public demo/practice sites. Their layout or behavior may change.
- No real account, payment information or purchase is used.
- The DemoBlaze journey only browses a category and product details; it does not add items to a cart or purchase.
- The window-controls test demonstrates maximize, custom size, fullscreen and minimize. Some desktop environments may handle minimize/fullscreen differently.
- The session test closes its only browser window. BaseTest teardown is responsible for ending the driver session.
- Browser cookies are domain-scoped. The test adds and removes only a temporary test cookie on DemoBlaze.
- If a website is temporarily unavailable, rerun the test or inspect the failing selector/page state before changing the test.

## Requirement coverage
| Requirement | Test coverage |
|---|---|
| BR-01 to BR-03 | launchAndReadPageDetails |
| BR-04, BR-05, BR-14 | browseCategoryAndProduct |
| BR-06 to BR-09 | handleMultipleWindows |
| BR-10 | handleJavaScriptAlerts |
| BR-11 | interactWithFrame |
| BR-12 | readAndManageCookies |
| BR-13 | configureTimeoutsAndConditionWait |
| BR-15 | closeCurrentWindow + BaseTest teardown |

## Suggested execution record
Record date, browser/version, test method, PASS/FAIL, observed title/URL, and any failure details. The automated console output and Surefire reports provide the initial evidence; attach screenshots separately if your instructor requires them.
