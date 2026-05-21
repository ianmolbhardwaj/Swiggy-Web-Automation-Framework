# Swiggy Web E2E Automation Framework

A robust, production-grade test automation framework built from scratch to validate critical user journeys on the Swiggy web application. This project demonstrates industry-standard framework architecture using the Page Object Model (POM) to handle dynamic web elements, asynchronous data loads, and geolocation constraints.

## 🛠 Tech Stack & Tools
* **Language:** Java 21 (LTS)
* **Automation Tool:** Selenium WebDriver (v4.18.1)
* **Test Engine:** TestNG (v7.9.0)
* **Build Management:** Maven

## 📐 Architecture Design (Page Object Model)
To ensure maximum scalability and reduce code duplication, the project separates UI elements (Locators) from the operational Test Logic:
* **`src/main/java/pages/`**: Contains page objects encapsulating web locators and modular interaction actions.
* **`src/test/java/tests/`**: Contains execution scripts, configuration suites (`@BeforeMethod`/`@AfterMethod`), and programmatic assertions.

## ⚡ Real-World Challenges Solved
1. **Automation Geolocation Bypass:** Utilized custom ChromeOptions experimental preferences to cleanly disable browser-level location prompt blocks asynchronously.
2. **Dynamic Lazy-Loading & Elements:** Mitigated element flakiness and `ElementClickInterceptedException` issues by integrating JavascriptExecutor to force dynamic element views before interaction blocks.
3. **Synchronization Control:** Employed robust explicit `WebDriverWait` rules over fragile static sleeps to securely stabilize dynamic search layout changes.

## 🏃 How to Run the Scripts
1. Clone this repository to your local machine.
2. Ensure you have JDK 17/21 configured.
3. Right-click `SwiggyE2ETest.java` inside IntelliJ/Eclipse and select **Run**.