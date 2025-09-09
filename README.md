# Shohoz Air Ticket Automation

## Overview
This is a Selenium + TestNG automation project built to test the Shohoz Air Ticket booking flow.  
The project demonstrates the use of Page Object Model (POM), utility classes for waits and interactions, and structured test methods.

**Note:** This is a partial implementation due to time constraints of the assessment.

---

## Project Structure

ShohozAirTicketAutomation
│
├─ src
│ └─ main
│ └─ java
│ └─ com.example
│ ├─ pages
│ │ ├─ BasePage.java
│ │ └─ ShohozAirTicketHomePage.java
│ └─ utils
│ ├─ TestUtils.java
│ └─ ExtentManager.java
│
├─ src
│ └─ test
│ └─ java
│ └─ com.example.tests
│ ├─ BaseTest.java
│ └─ AirTicketSelectionTest.java
│
├─ reports
│ └─ screenshots
│ └─ extent-report.html
│
├─ pom.xml
└─ README.md

markdown
Copy code

---

## Framework Design

### Page Objects
- `ShohozAirTicketHomePage`:
    - Handles UI interactions like selecting cities, dates, travelers, class, and searching flights.
    - Contains dynamic locators for date and dropdown selections.

### Test Class
- `AirTicketSelectionTest`:
    - TestNG-based sequential tests with `dependsOnMethods`.
    - Steps:
        1. Open air ticket page
        2. Select flight details
        3. Search flights

### Utilities
- `TestUtils`:
    - Wait for visibility
    - Take screenshots
    - Scroll to element

- `ExtentManager`:
    - Handles ExtentReports logging and report generation.

---

## How to Run
1. Clone the repo:
   git clone https://github.com/MarufMonem/WSD_Task_Assesment_Shohoz_Flights
2. Import into IntelliJ IDEA as a Maven project.
3. Execute tests using TestNG (`testng.xml`).
4. Reports and screenshots will be generated under `/reports`.

---

## Notes
- Project uses **Selenium WebDriver**, **TestNG**, and **ExtentReports**.
- Some functionalities like modal handling, airline filtering, and price verification are not fully implemented due to time constraints.
- Designed with scalability in mind; Page Object Model allows adding new tests and pages easily.