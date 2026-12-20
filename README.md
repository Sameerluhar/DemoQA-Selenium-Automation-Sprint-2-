# DemoQA Automation Testing Framework

A web application automation testing project developed using **Java, Selenium WebDriver, TestNG, and Maven** to automate functional and end-to-end testing of the [DemoQA website](https://demoqa.com/).

## 🚀 Project Overview

This project focuses on automating essential web application functionalities, validating user interactions, and identifying potential UI issues through automated test scripts.

## 🛠️ Technologies Used

- **Programming Language:** Java 17
- **Automation Tool:** Selenium WebDriver 4.55.0
- **Testing Framework:** TestNG 7.11.0
- **Build Management:** Apache Maven
- **Browser:** Google Chrome
- **IDE:** IntelliJ IDEA / Eclipse

## ✨ Features & Test Scenarios

### 1. Home Page Testing
- Verify website page title.
- Validate website URL.
- Verify Elements section visibility.

### 2. Elements Module Testing
- Radio button selection.
- Add records to Web Tables.
- Modal dialog verification.

### 3. Customer Details Testing
- Enter customer name.
- Submit customer information.
- Validate name, email, and address details.

### 4. Form Validation Testing
- Validate email input.
- Verify successful form submission.
- Data-driven testing using TestNG DataProvider.

### 5. Practice Form End-to-End Testing
- Automate student registration.
- Enter personal information.
- Select gender and hobbies.
- Validate registration confirmation.
- Test subject suggestion list interaction and UI behavior.

## 📂 Project Structure

```text
DemoQAAutomation/
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/demoqa/tests/
│       │       ├── BaseTest.java
│       │       ├── HomePageTest.java
│       │       ├── ElementsTest.java
│       │       ├── CustomerDetailsTest.java
│       │       ├── FormValidationTest.java
│       │       └── PracticeFormEndToEndTest.java
│       │
│       └── resources/
│           └── testng.xml
│
└── pom.xml
```

## ⚙️ Prerequisites

Before running the project, ensure you have:

- Java JDK 17 or later.
- Apache Maven installed.
- Google Chrome browser installed.
- IntelliJ IDEA or Eclipse (recommended).

## ▶️ Installation & Execution

**Step 1: Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**Step 2: Navigate to the project directory**

```bash
cd DemoQAAutomation
```

**Step 3: Install dependencies**

```bash
mvn clean install
```

**Step 4: Execute automation test cases**

```bash
mvn test
```

The project uses Selenium Manager through Selenium WebDriver to manage the browser driver automatically.

## 📊 Test Execution

Test execution is configured through the TestNG XML suite:

`src/test/resources/testng.xml`

Maven Surefire Plugin executes the configured test classes.

## 🎯 Project Objectives

- Understand web application automation testing.
- Implement Selenium WebDriver automation.
- Perform functional and regression testing.
- Validate UI elements and user interactions.
- Develop reusable test scripts using TestNG.
- Identify potential UI defects through automated testing.

## 👨‍💻 Author

**Sameer Luhar**

GitHub: https://github.com/Sameerluhar

LinkedIn: https://www.linkedin.com/in/Sameer-luhar/

---

⭐ If you find this project useful, consider giving it a star!

**Project:** DemoQA Automation Testing Framework  
**Version:** 1.0-SNAPSHOT  
**Status:** Development / Testing
