**bamboo-insurance-project**

A robust Selenium WebDriver framework built for Behavior-Driven Development (BDD) using Cucumber and TestNG for automated web application testing. The framework follows Page Object Model (POM) principles and integrates ExtentReports for detailed HTML reporting.

**Key Features**
Page Object Model (POM): Utilizes PageFactory for element initialization and better maintainability.
BDD with Cucumber: Test cases written in Gherkin syntax for better collaboration.
TestNG Integration: Manages test execution.
ExtentReports: Generates customizable HTML reports with test results and logs.
Screenshot Capture on Failure: Automatically captures screenshots when tests fail for easier debugging.
Reusable Steps: Step definitions are organized for reuse across scenarios.

**Project Structure**
src/
├── main/ 
│   ├── java/
|      |     ├── base/  
|      |     ├── pages/  
src/
├── test/
│   ├── java/
│   │   ├── runner/         
│   │   ├── steps/            
│   │   └── util/            
│   └── resources/
│       └── featureFiles/ 
target/
├──screenshots/
├──cucumber-reports
├──extent-reports
pom.xml
testng.xml
