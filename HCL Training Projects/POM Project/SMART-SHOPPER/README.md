# 🛒 The Smart Shopper – E-Commerce Automation

## Selenium WebDriver | Java | TestNG | Maven | Page Object Model (POM)

### 📌 Project Overview

The **Smart Shopper – E-Commerce Automation** project is an automation testing framework developed using Selenium WebDriver, Java, TestNG, Maven, and the Page Object Model (POM) design pattern.

This project automates the end-to-end shopping workflow of the SauceDemo (Swag Labs) e-commerce application, starting from user login to successful order confirmation.

**Application URL:** https://www.saucedemo.com/

### 🎯 Project Objectives

- Understand and implement the Page Object Model (POM) design pattern.
- Automate web application functionality using Selenium WebDriver.
- Identify web elements and implement appropriate locators.
- Create reusable page classes and methods.
- Implement positive and negative test scenarios.
- Execute automated test cases using TestNG.
- Automate a complete end-to-end shopping journey.

### 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver 4 | Browser automation |
| TestNG | Test execution and assertions |
| Maven | Dependency management |
| Page Object Model | Framework design pattern |
| Eclipse / IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

### 🏗️ Project Architecture

The project follows the Page Object Model architecture.

**Execution Flow:**

`Test Class → Page Object Class → Selenium WebDriver → Web Application → Test Assertion`

### 📂 Project Structure

```text
SmartShopperAutomation
│
├── pom.xml
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.smartshopper
│   │           ├── pages
│   │           │   ├── LoginPage.java
│   │           │   ├── ProductsPage.java
│   │           │   ├── ProductDetailsPage.java
│   │           │   ├── CartPage.java
│   │           │   ├── CheckoutInformationPage.java
│   │           │   ├── CheckoutOverviewPage.java
│   │           │   └── OrderCompletePage.java
│   │           │
│   │           ├── components
│   │           │   └── MenuComponent.java
│   │           │
│   │           └── utilities
│   │               ├── WaitUtils.java
│   │               ├── ScreenshotUtils.java
│   │               └── ConfigReader.java
│   │
│   ├── test
│   │   ├── java
│   │   │   └── com.smartshopper.tests
│   │   │       ├── BaseTest.java
│   │   │       ├── LoginTest.java
│   │   │       ├── ProductsTest.java
│   │   │       ├── CartTest.java
│   │   │       ├── CheckoutTest.java
│   │   │       └── EndToEndShoppingTest.java
│   │   │
│   │   └── resources
│   │       └── config.properties
│
└── README.md
```

### 🧪 Modules Covered

**1. Login Module**
- Verify successful login.
- Verify invalid login credentials.
- Validate error messages.
- Verify login functionality.

**2. Products Module**
- Verify products page.
- Retrieve product names and prices.
- Test product sorting.
- Add products to cart.
- Remove products from cart.
- Verify cart item count.

**3. Shopping Cart Module**
- Verify cart products.
- Validate product names and prices.
- Remove selected products.
- Continue shopping.
- Navigate to checkout.

**4. Checkout Module**
- Enter customer information.
- Validate mandatory fields.
- Verify checkout overview.
- Validate payment and shipping information.
- Verify item total, tax, and final price.
- Complete the order.

**5. End-to-End Shopping Module**
- Login to the application.
- Browse available products.
- Add products to the cart.
- Review shopping cart.
- Enter checkout information.
- Verify order summary.
- Finish the order.
- Validate successful order confirmation.

### 📋 Test Scenarios

A minimum of 23 test scenarios are planned across the following modules.

| Module | Minimum Test Scenarios |
|---|---:|
| Login | 5 |
| Products | 6 |
| Shopping Cart | 5 |
| Checkout | 5 |
| End-to-End Shopping | 2 |
| **Total** | **23** |

Both positive and negative test scenarios are included.

### ⚙️ Prerequisites

Before running the project, ensure the following are installed:

- Java JDK
- Eclipse IDE or IntelliJ IDEA
- Maven
- Google Chrome browser
- Git

### 🚀 How to Run the Project

**Step 1:** Clone the repository.

```bash
git clone <your-github-repository-url>
```

**Step 2:** Open the project in Eclipse or IntelliJ IDEA.

**Step 3:** Update Maven dependencies.

```bash
mvn clean install
```

**Step 4:** Execute the TestNG test cases.

```bash
mvn test
```

**Step 5:** Review the execution results and TestNG reports.

### 📊 Reporting and Test Evidence

The project aims to include:

- TestNG execution reports.
- Test case execution status.
- Expected and actual results.
- Failure screenshots.
- Defect tracking details.
- Browser and execution environment information.

### 🎓 Key Learnings

Through this project, I aim to gain practical knowledge of:

- Selenium WebDriver automation.
- Java programming for automation testing.
- Page Object Model implementation.
- WebElement identification and locator strategies.
- Reusable page methods.
- TestNG annotations and assertions.
- Maven project management.
- Explicit waits and synchronization.
- End-to-end automation testing.
- Git and GitHub version control.

### 👨‍💻 Project Goal

The main goal of this project is to build a structured, reusable, and maintainable Selenium automation framework using the Page Object Model design pattern.

It demonstrates a complete e-commerce shopping journey, from login to successful order confirmation.

### ⚠️ Disclaimer

This project uses the SauceDemo practice application for learning and automation testing purposes only.

Use only the demo credentials provided by SauceDemo. Do not enter real personal, banking, or payment information.

---

**Project:** The Smart Shopper – E-Commerce Automation  
**Domain:** E-Commerce  
**Automation Framework:** Selenium WebDriver with Java and TestNG  
**Design Pattern:** Page Object Model (POM)
