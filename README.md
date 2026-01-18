# AutomationExercise – Selenium Test Automation Framework

## 📌 Project Overview

This project is a **UI test automation framework** built in **Java** using **Selenium WebDriver**, **TestNG**, and **Allure Reports**.  
It automates end-to-end user scenarios for the public website **automationexercise.com** using the **Page Object Model (POM)** pattern.

The framework is designed to reflect **real-world QA Automation standards**, focusing on:
- maintainability
- readability
- extensibility
- clear separation of concerns

---

## 🧰 Tech Stack

- **Java 17**
- **Selenium WebDriver 4**
- **TestNG**
- **Maven**
- **Allure Reports**
- **WebDriverManager**
- **JavaFaker**
- **Log4j (prepared for logging)**

---

## 📂 Project Structure

```text
automationexercise-selenium-tests
│
├── pom.xml
├── allure.properties
│
├── src
│   ├── main
│   │   └── java
│   │       ├── base
│   │       │   ├── BasePage.java
│   │       │   └── BaseTest.java
│   │       │
│   │       ├── utils
│   │       │   ├── DriverFactory.java
│   │       │   ├── ConfigReader.java
│   │       │   ├── FakerUtils.java
│   │       │   └── WebDriverProvider.java
│   │       │
│   │       └── pages
│   │           ├── HomePage.java
│   │           ├── RegisterPage.java
│   │           ├── AccountInformationPage.java
│   │           ├── AccountCreatedPage.java
│   │           ├── LoggedInPage.java
│   │           └── DeleteAccountPage.java
│   │
│   └── test
│       ├── java
│       │   ├── tests
│       │   │   └── TC1.java
│       │   │
│       │   └── utils
│       │       └── AllureTestListener.java
│       │
│       └── resources
│           └── testng.xml
│
└── target
    └── allure-results
```



---

## 🧠 Framework Design

### ✅ Page Object Model (POM)
- Each page has its own class
- Page classes contain **only locators and page actions**
- No assertions inside page objects

### ✅ BasePage
- Common actions (`click`, `type`, `waitForElement`)
- Centralized waits
- Cookie consent handling

### ✅ BaseTest
- Test lifecycle management (`@BeforeMethod`, `@AfterMethod`)
- WebDriver initialization and cleanup
- Screenshot capture on test failure
- Integration with Allure via attachments

### ✅ DriverFactory
- Centralized WebDriver creation
- Browser configuration via properties
- Singleton-style driver management

---

## 📊 Allure Reporting

Allure is used for:
- test execution reports
- screenshots on failure
- structured test results

### Configuration
`allure.properties`
allure.results.directory=target/allure-results

### Run report
allure serve target/allure-results


---

## ▶️ Running Tests

### Using TestNG (IDE)
- Run `testng.xml`

### Using Maven
- Run 'mvn clean test'

---

## 🧪 Implemented Test Case

### TC1 – Register New User
- Open homepage
- Navigate to Signup/Login
- Register new user with generated test data
- Verify account creation
- Verify logged-in state
- Delete account
- Verify account deletion

---

## 🎯 Project Goals

This project was created to:
- practice real-world Selenium framework design
- understand TestNG lifecycle and listeners
- integrate Allure reporting properly
- prepare for mid-level QA Automation roles

---

## 🚧 Future Improvements

- Multi-browser execution (Firefox, Edge)
- Parallel execution
- Logging with Log4j
- CI integration (GitHub Actions)
- API + UI hybrid tests

---

## 👤 Author

**Jakub (QA Engineer)**  
Project built as part of hands-on automation learning and interview preparation.
