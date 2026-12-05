package testCases;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.LoginPage;
import pageObject.ProductListingPage;
import testBase.DriverManager;
import testBase.DriverSetup;
import utilities.DataProviders;

import static testBase.DriverManager.getDriver;

public class Login extends DriverSetup {
    public LoginPage loginpage;
    public ProductListingPage productlistingpage;

    @Test(priority = 1,dataProviderClass = DataProviders.class,dataProvider ="Logindata")
    public void loginUser(String username,String password,String status)
    {

//        loginpage=new LoginPage(getDriver());
//        productlistingpage=new ProductListingPage(getDriver(),wait);
//        loginpage.login(username,password);
//
//        if (status.equals("valid")) {
//
//            softassert.assertTrue(
//                    getDriver().getCurrentUrl().contains("inventory.html"),
//                    "FAIL: Login was unsuccessful with valid credentials. Username: " + username
//            );
//            productlistingpage.clickSideIcon();
//            wait.until(ExpectedConditions.visibilityOf(productlistingpage.productListingMenu));
//            productlistingpage.clickLogout();
//            Assert.assertEquals(DriverManager.getDriver().getCurrentUrl(),"https://www.saucedemo.com/", "FAIL: User was unable to logout after successful login. Username: " + username);
//
//
//
//        } else {
//
//            softassert.assertEquals(getDriver().getCurrentUrl(),"https://www.saucedemo.com/", "FAIL: Login was successful with invalid credentials. Username: " + username);
//            if (getDriver().getCurrentUrl().contains("inventory.html")) {
//                productlistingpage.clickSideIcon();
//                wait.until(ExpectedConditions.visibilityOf(productlistingpage.productListingMenu));
//                productlistingpage.clickLogout();
//                Assert.assertEquals(DriverManager.getDriver().getCurrentUrl(), "https://www.saucedemo.com/");
//            }
//
//        }

        String baseUrl = "https://www.saucedemo.com/";
        String inventoryUrl = "inventory.html";

        loginpage = new LoginPage(getDriver());
        productlistingpage = new ProductListingPage(getDriver(), wait);

        try {

            // Step 1: Perform login
            loginpage.login(username, password);

            boolean isLoggedIn =
                    getDriver().getCurrentUrl().contains(inventoryUrl);

            // Step 2: Validate login based on test data
            if (status.equalsIgnoreCase("valid")) {

                if (!isLoggedIn) {

                    softassert.fail(
                            "Login failed with valid credentials. Username: " + username
                    );

                    // Do not execute further dependent steps
                } else {

                    // Step 3: Perform actions after successful login
                    productlistingpage.clickSideIcon();

                    wait.until(ExpectedConditions.visibilityOf(
                            productlistingpage.productListingMenu
                    ));

                    productlistingpage.clickLogout();

                    softassert.assertEquals(
                            getDriver().getCurrentUrl(),
                            baseUrl,
                            "Logout failed. Username: " + username
                    );
                }

            } else {

                // Invalid credentials should not allow login
                if (isLoggedIn) {

                    softassert.fail(
                            "Login succeeded with invalid credentials. Username: " + username
                    );

                    // Cleanup: Logout if invalid credentials unexpectedly worked
                    productlistingpage.clickSideIcon();

                    wait.until(ExpectedConditions.visibilityOf(
                            productlistingpage.productListingMenu
                    ));

                    productlistingpage.clickLogout();

                } else {

                    softassert.assertTrue(
                            getDriver().getCurrentUrl().equals(baseUrl),
                            "Unexpected URL after invalid login. Username: " + username
                    );
                }
            }

        } catch (Exception e) {

            // Record unexpected exceptions instead of silently ignoring them
            softassert.fail(
                    "Unexpected exception for username: " + username +
                            " | Exception: " + e.getMessage()
            );

        }
}}
