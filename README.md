# Swag Labs Automation Testing

## Project Description

This project automates the Login, Shopping Cart, and Checkout functionalities of the Swag Labs (SauceDemo) application using Selenium WebDriver, Java, and TestNG.

## Application Under Test

- **Application Name:** Swag Labs
- **Application URL:** https://www.saucedemo.com/

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE / IntelliJ IDEA

## Automated Test Scenarios

### 1. Login
- Verify successful login with valid credentials.
- Verify login failure with invalid credentials.
- Verify login failure with locked-out user credentials.


### 2. Shopping Cart
- Verify products can be added to the shopping cart.
- Verify selected products are displayed correctly in the cart.
- Verify products can be removed from the shopping cart.
- Verify cart item count is updated correctly.

### 3. Checkout
- Verify checkout using valid customer information.
- Verify product details in the checkout overview.
- Verify successful order completion.

## Framework Design

The project follows a Hybrid Framework design approach, incorporating Page Object Model (POM), Data-Driven Testing, and Modular Framework principles to ensure reusable, organized, scalable, and maintainable automation code.
## Test Data Management

Test data is managed using TestNG DataProviders to execute test scenarios with different input values.

## Prerequisites

- Java JDK
- Maven
- Google Chrome
- Eclipse IDE or IntelliJ IDEA

## How to Execute the Automation Scripts

1. Clone or download the project from GitHub.
2. Import the project into Eclipse or IntelliJ IDEA as an Existing Maven Project.
3. Update Maven dependencies.
4. Open the `testng.xml` file.
5. Right-click and select **Run As → TestNG Suite** in Eclipse.



## Test Execution Reports

After execution, review the generated reports and screenshots:

- **TestNG Reports:** Available in the `test-output` directory.
- **Extent Reports:** Available in the `Reports` folder.
- **Screenshots:** Available in the `Screenshots` folder for captured test failures or configured screenshots.

## Testing Approach

- **Functional Testing:** Verify application functionalities against expected requirements.
- **Positive Testing:** Validate workflows using valid inputs and credentials.
- **Negative Testing:** Verify application behavior using invalid inputs and locked-out user credentials.
- **Regression Testing:** Ensure existing functionalities work correctly after changes.
- **End-to-End Testing:** Validate complete user workflows from login to successful order completion.
- **Data-Driven Testing:** Execute test scenarios using multiple sets of test data through TestNG DataProviders.
- **Parallel Execution:** Execute multiple test cases simultaneously using TestNG parallel execution to reduce overall test execution time and improve testing efficiency.
- **Assertion-Based Validation:** Use TestNG assertions to compare actual results with expected results.