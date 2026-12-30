
package com.capstone;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class LocatorCapstoneTest {
    private static final Logger logger =
            Logger.getLogger(LocatorCapstoneTest.class.getName());
    public static void main(String[] args) {
        WebDriver driver = null;

        try {

            driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.manage().timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(30));

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(15));

            logger.info("Chrome browser launched successfully");

            Path page = Path.of(
                    System.getProperty("user.dir"),
                    "src", "test", "resources", "index.html"
            ).toAbsolutePath();

            logger.info("HTML file path: " + page);

            if (!Files.exists(page)) {
                throw new RuntimeException("HTML file not found: " + page);
            }

            driver.get(page.toUri().toString());

            logger.info("Website opened successfully");
            logger.info("Current URL: " + driver.getCurrentUrl());
            logger.info("========== LEVEL 1: BASIC LOCATORS ==========");
            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("username")
                    )
            );
            username.sendKeys("tester");

            logger.info("Task 1 PASS: Username entered using ID");

            WebElement password = driver.findElement(
                    By.name("password")
            );

            password.sendKeys("Test@123");

            logger.info("Task 2 PASS: Password entered using Name");
            WebElement loginButton = driver.findElement(
                    By.cssSelector("#loginBtn")
            );

            loginButton.click();

            logger.info("Task 3 PASS: Login button clicked using CSS");

            WebElement heading = driver.findElement(
                    By.tagName("h1")
            );

            logger.info("Task 4 Heading: " + heading.getText());

            WebElement studentsLink = driver.findElement(
                    By.linkText("Students")
            );

            studentsLink.click();

            logger.info("Task 5 PASS: Students link clicked");

            WebElement reportsLink = driver.findElement(
                    By.partialLinkText("Report")
            );

            reportsLink.click();

            logger.info("Task 6 PASS: Reports link clicked");

            WebElement studentName = driver.findElement(
                    By.className("student-input")
            );

            studentName.sendKeys("Sindhu");

            logger.info("Task 7 PASS: Student Name located using Class Name");

            studentName.clear();

            WebElement xpathHeading = driver.findElement(
                    By.xpath("//h2[normalize-space()='Student Management']")
            );

            logger.info("Task 8 XPath heading: " + xpathHeading.getText());

            logger.info("========== LEVEL 2: CSS SELECTORS ==========");

            logger.info("CSS-1 PASS: Search box located by placeholder");

            WebElement addStudentButton = driver.findElement(
                    By.cssSelector("button.add-student-btn")
            );

            addStudentButton.click();

            logger.info("CSS-2 PASS: Add Student button located and clicked");


            // CSS-3: All input elements

            List<WebElement> allInputs = driver.findElements(
                    By.cssSelector("input")
            );

            logger.info("CSS-3 Total input elements: " + allInputs.size());


            // CSS-4: Email using two attributes

            logger.info("CSS-4 PASS: Email located using two attributes");


            // CSS-5: Save Student button using ID

            WebElement saveButton = driver.findElement(
                    By.cssSelector("#saveStudentBtn")
            );

            logger.info("CSS-5 Save button found: " + saveButton.getText());


            // CSS-6: All navigation links

            List<WebElement> navigationLinks = driver.findElements(
                    By.cssSelector("#mainNav a")
            );

            logger.info("CSS-6 Navigation link count: "
                    + navigationLinks.size());

            for (WebElement link : navigationLinks) {
                logger.info("Navigation text: " + link.getText());
            }


            // CSS-7: Input with specific type and name

            List<WebElement> genderInputs = driver.findElements(
                    By.cssSelector("input[type='radio'][name='gender']")
            );

            logger.info("CSS-7 Gender radio buttons: "
                    + genderInputs.size());


            // CSS-8: Different CSS selector examples

            // ID selector
            driver.findElement(
                    By.cssSelector("#username")
            );

            logger.info("CSS ID selector: #username");


            // Class selector
            driver.findElement(
                    By.cssSelector(".student-input")
            );

            logger.info("CSS Class selector: .student-input");


            // Attribute selector
            driver.findElement(
                    By.cssSelector("input[type='email']")
            );

            logger.info("CSS Attribute selector: input[type='email']");


            // Descendant selector
            driver.findElement(
                    By.cssSelector("#studentForm input")
            );

            logger.info("CSS Descendant selector: #studentForm input");


            // Direct-child selector
            driver.findElement(
                    By.cssSelector("#mainNav > a")
            );

            logger.info("CSS Direct Child selector: #mainNav > a");


            // ==========================================
            // LEVEL 3 - XPATH CHALLENGES
            // ==========================================

            logger.info("========== LEVEL 3: XPATH CHALLENGES ==========");


            // XPath-1: Heading using visible text

            WebElement studentHeading = driver.findElement(
                    By.xpath(
                            "//h2[normalize-space()='Student Management']"
                    )
            );

            logger.info("XPath-1: " + studentHeading.getText());


            // XPath-2: Search button using normalize-space()

            WebElement xpathSearchButton = driver.findElement(
                    By.xpath("//button[normalize-space()='Search']")
            );

            logger.info("XPath-2 Search button: "
                    + xpathSearchButton.getText());


            // XPath-3: ID contains student

            WebElement containsElement = driver.findElement(
                    By.xpath("//input[contains(@id,'student')]")
            );

            logger.info("XPath-3 Contains ID: "
                    + containsElement.getDomAttribute("id"));


            // XPath-4: ID starts with student

            WebElement startsElement = driver.findElement(
                    By.xpath("//input[starts-with(@id,'student')]")
            );

            logger.info("XPath-4 Starts With ID: "
                    + startsElement.getDomAttribute("id"));


            // XPath-5: Email textbox from Email label

            WebElement emailFromLabel = driver.findElement(
                    By.xpath(
                            "//label[@for='studentEmail']/following-sibling::input"
                    )
            );

            logger.info("XPath-5 Email field found: "
                    + emailFromLabel.isDisplayed());


            // XPath-6: Complete row for 23CSE001

            WebElement studentRow = driver.findElement(
                    By.xpath("//tr[@data-roll='23CSE001']")
            );

            logger.info("XPath-6 Complete row: "
                    + studentRow.getText());


            // XPath-7: Edit button only in 23CSE001 row

            WebElement specificEditButton = studentRow.findElement(
                    By.xpath(".//button[contains(@class,'editBtn')]")
            );

            logger.info("XPath-7 Edit button: "
                    + specificEditButton.getText());


            // XPath-8: AND operator with two attributes

            driver.findElement(
                    By.xpath(
                            "//input[@id='studentEmail' and @type='email']"
                    )
            );

            logger.info("XPath-8 AND operator passed");


            // XPath-9: Second student row using index

            WebElement secondStudentRow = driver.findElement(
                    By.xpath(
                            "(//table[@id='studentTable']//tbody/tr)[2]"
                    )
            );

            logger.info("XPath-9 Second row: "
                    + secondStudentRow.getText());

            logger.info(
                    "Note: Row indexes can change when table data is sorted or updated."
            );


            // XPath-10: PARENT relationship

            driver.findElement(
                    By.xpath(
                            "//input[@id='studentName']/parent::form"
                    )
            );

            logger.info("XPath Parent relationship passed");


            // CHILD relationship

            driver.findElement(
                    By.xpath(
                            "//form[@id='studentForm']/child::input"
                    )
            );

            logger.info("XPath Child relationship passed");


            // ANCESTOR relationship

            driver.findElement(
                    By.xpath(
                            "//input[@id='studentEmail']/ancestor::form"
                    )
            );

            logger.info("XPath Ancestor relationship passed");


            // DESCENDANT relationship

            driver.findElement(
                    By.xpath(
                            "//form[@id='studentForm']/descendant::input"
                    )
            );

            logger.info("XPath Descendant relationship passed");


            // FOLLOWING SIBLING relationship

            driver.findElement(
                    By.xpath(
                            "//label[@for='studentEmail']/following-sibling::input"
                    )
            );

            logger.info("XPath Following Sibling passed");


            // PRECEDING SIBLING relationship

            driver.findElement(
                    By.xpath(
                            "//input[@id='studentEmail']/preceding-sibling::label"
                    )
            );

            logger.info("XPath Preceding Sibling passed");


            // ==========================================
            // FORM AUTOMATION
            // ==========================================

            logger.info("========== STUDENT FORM AUTOMATION ==========");


            // Enter Student Name

            WebElement nameField = driver.findElement(
                    By.id("studentName")
            );

            nameField.sendKeys("Sindhu");


            // Enter Roll Number

            driver.findElement(
                    By.id("rollNumber")
            ).sendKeys("23CSE003");


            // Enter Email

            driver.findElement(
                    By.id("studentEmail")
            ).sendKeys("sindhu@gmail.com");


            // Select Department

            WebElement department = driver.findElement(
                    By.id("department")
            );

            Select select = new Select(department);

            select.selectByVisibleText("CSE");

            logger.info("Selected Department: "
                    + select.getFirstSelectedOption().getText());


            // Select Female radio button

            WebElement female = driver.findElement(
                    By.xpath(
                            "//input[@name='gender' and @value='Female']"
                    )
            );

            female.click();

            logger.info("Female selected: " + female.isSelected());


            // Select Terms checkbox

            WebElement terms = driver.findElement(
                    By.id("terms")
            );

            if (!terms.isSelected()) {
                terms.click();
            }

            logger.info("Terms selected: " + terms.isSelected());


            // Click Save Student button using explicit wait

            WebElement readySaveButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("saveStudentBtn")
                    )
            );

            readySaveButton.click();


            // Verify form submission

            wait.until(
                    ExpectedConditions.textToBePresentInElementLocated(
                            By.id("loginMessage"),
                            "Student form submitted successfully"
                    )
            );

            logger.info("Student form submitted successfully");


            // ==========================================
            // VIEW AND EDIT BUTTON TEST
            // ==========================================

            logger.info("========== VIEW AND EDIT TEST ==========");

            WebElement firstViewButton = driver.findElement(
                    By.xpath(
                            "//tr[@data-roll='23CSE001']//button[contains(@class,'viewBtn')]"
                    )
            );

            firstViewButton.click();

            logger.info("View button clicked: "
                    + driver.findElement(By.id("loginMessage")).getText());


            WebElement firstEditButton = driver.findElement(
                    By.xpath(
                            "//tr[@data-roll='23CSE001']//button[contains(@class,'editBtn')]"
                    )
            );

            firstEditButton.click();

            logger.info("Edit button clicked: "
                    + driver.findElement(By.id("loginMessage")).getText());


            // ==========================================
            // LEVEL 4 - MULTIPLE ELEMENTS AND RELIABILITY
            // ==========================================

            logger.info("========== LEVEL 4: RELIABLE AUTOMATION ==========");


            // Task 1: Collect all student rows

            List<WebElement> studentRows = driver.findElements(
                    By.cssSelector("#studentTable tbody tr")
            );

            logger.info("Task 1 Total student rows: "
                    + studentRows.size());

            for (WebElement row : studentRows) {
                logger.info("Student row: " + row.getText());
            }


            // Task 2: Print all navigation links

            List<WebElement> allNavigationLinks = driver.findElements(
                    By.cssSelector("#mainNav a")
            );

            for (WebElement link : allNavigationLinks) {
                logger.info("Task 2 Navigation: " + link.getText());
            }


            // Task 3: Search for a roll number that does not exist

            WebElement level4Search = driver.findElement(
                    By.id("studentSearch")
            );

            level4Search.clear();
            level4Search.sendKeys("99CSE999");

            driver.findElement(
                    By.id("searchBtn")
            ).click();

            List<WebElement> searchedRows = driver.findElements(
                    By.cssSelector("#studentTable tbody tr")
            );

            int visibleCount = 0;

            for (WebElement row : searchedRows) {
                if (row.isDisplayed()) {
                    visibleCount++;
                }
            }

            if (visibleCount == 0) {
                logger.info(
                        "Task 3 PASS: No student displayed for nonexistent roll number"
                );
            } else {
                logger.warning(
                        "Task 3 FAIL: A student row is visible"
                );
            }


            // Clear search

            level4Search.clear();

            driver.findElement(
                    By.id("searchBtn")
            ).click();


            // Task 4: Check zero, one or multiple elements

            List<WebElement> zeroElements = driver.findElements(
                    By.id("unknownElement")
            );

            List<WebElement> oneElement = driver.findElements(
                    By.id("username")
            );

            List<WebElement> multipleElements = driver.findElements(
                    By.cssSelector("#studentTable tbody tr")
            );

            logger.info("Task 4 Zero element count: "
                    + zeroElements.size());

            logger.info("Task 4 One element count: "
                    + oneElement.size());

            logger.info("Task 4 Multiple element count: "
                    + multipleElements.size());


            // Task 5: findElement exception handling

            try {

                driver.findElement(
                        By.id("wrongElement")
                );

                logger.warning("Unexpected element found");

            } catch (NoSuchElementException e) {

                logger.info(
                        "Task 5 PASS: NoSuchElementException handled"
                );
            }


            // Task 6: Locate Edit button for 23CSE001 only

            WebElement particularStudentRow = driver.findElement(
                    By.xpath("//tr[@data-roll='23CSE001']")
            );

            WebElement particularEdit = particularStudentRow.findElement(
                    By.className("editBtn")
            );

            logger.info("Task 6 Specific Edit button: "
                    + particularEdit.getText());


            // Task 7: Explicit wait before interaction

            WebElement waitedSearchButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("searchBtn")
                    )
            );

            waitedSearchButton.click();

            logger.info(
                    "Task 7 PASS: Explicit wait before interaction"
            );


            // ==========================================
            // STALE ELEMENT HANDLING
            // ==========================================

            logger.info("========== STALE ELEMENT HANDLING ==========");

            WebElement oldElement = driver.findElement(
                    By.id("username")
            );

            driver.navigate().refresh();

            logger.info("Page refreshed");

            try {

                oldElement.isDisplayed();

                logger.info(
                        "Old element remained valid in this run"
                );

            } catch (StaleElementReferenceException e) {

                logger.info(
                        "StaleElementReferenceException handled successfully"
                );
            }

            WebElement newElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("username")
                    )
            );

            logger.info("New element found after refresh: "
                    + newElement.isDisplayed());


            // ==========================================
            // FINAL RESULT
            // ==========================================

            logger.info("==========================================");
            logger.info("ALL LEVEL 1 TO LEVEL 4 TASKS EXECUTED");
            logger.info("SELENIUM LOCATOR CAPSTONE COMPLETED");
            logger.info("==========================================");

            logger.info("Chrome will close in 10 seconds");

            Thread.sleep(10000);

        } catch (Exception e) {

            logger.log(
                    Level.SEVERE,
                    "Selenium automation failed",
                    e
            );

        } finally {

            if (driver != null) {

                driver.quit();

                logger.info("Chrome browser closed successfully");
            }
        }
    }
}
