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

        loginpage=new LoginPage(getDriver());
        productlistingpage=new ProductListingPage(getDriver(),wait);
        loginpage.login(username,password);

        if (status.equals("valid")) {

            softassert.assertTrue(
                    getDriver().getCurrentUrl().contains("inventory.html"),
                    "FAIL: Login was unsuccessful with valid credentials. Username: " + username
            );
            productlistingpage.clickSideIcon();
            wait.until(ExpectedConditions.visibilityOf(productlistingpage.productListingMenu));
            productlistingpage.clickLogout();
            Assert.assertEquals(DriverManager.getDriver().getCurrentUrl(),"https://www.saucedemo.com/", "FAIL: User was unable to logout after successful login. Username: " + username);



        } else {

            softassert.assertEquals(getDriver().getCurrentUrl(),"https://www.saucedemo.com/", "FAIL: Login was successful with invalid credentials. Username: " + username);
            if (getDriver().getCurrentUrl().contains("inventory.html")) {
                productlistingpage.clickSideIcon();
                wait.until(ExpectedConditions.visibilityOf(productlistingpage.productListingMenu));
                productlistingpage.clickLogout();
                Assert.assertEquals(DriverManager.getDriver().getCurrentUrl(), "https://www.saucedemo.com/");
            }

        }
}}
