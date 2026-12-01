package testCases;

import org.apache.hc.core5.reactor.Command;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.CheckOut;
import pageObject.LoginPage;
import pageObject.ProductListingPage;
import pageObject.Shopincart;
import testBase.DriverSetup;

import static testBase.DriverManager.getDriver;

public class CheckOutTest extends DriverSetup {
    public LoginPage loginpage;
    public ProductListingPage productlistingpage;
    Shopincart shopincart;
    CheckOut checkout;;

    @Test(priority = 1)
    public void checkOutWorkFlow()
    {

        loginpage=new LoginPage(getDriver());
        productlistingpage=new ProductListingPage(getDriver(),wait);
        shopincart=new Shopincart(getDriver(),wait);
        checkout=new CheckOut(getDriver());

        loginpage.login("standard_user","secret_sauce");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory.html"), "FAIL: Login was unsuccessful with valid credentials.");
        productlistingpage.clickProductButton("Sauce Labs Bike Light");
        int productCount=productlistingpage.getProductCount();
        Assert.assertEquals(productCount,1,"FAIL: Cart badge count is incorrect. Expected: 1, Actual: " + productCount);
        productlistingpage.clickonCartIcon();
        Assert.assertEquals(getDriver().getCurrentUrl(),"https://www.saucedemo.com/cart.html","FAIL: Shopping Cart page was not opened successfully.");
        shopincart.clickOnCheckoutButton();
        Assert.assertEquals(getDriver().getCurrentUrl(),"https://www.saucedemo.com/checkout-step-one.html","FAIL: Chekout page was not opened successfully.");
        checkout.enterFirstName("Demo");
        checkout.enterLastName("Test");
        checkout.enterPostalCode("44111101");
        checkout.clickOnContinueButton();

       Boolean status= checkout.compaireProducts("Sauce Labs Bike Light");
       Assert.assertTrue(status,"FAIL: Product was not matched with selected Product.");
        checkout.clickOnFinishBtn();

        Assert.assertEquals(getDriver().getCurrentUrl(),"https://www.saucedemo.com/checkout-complete.html","FAIL: Chekout Complete page was not opened successfully.");
        Assert.assertEquals(checkout.getCompleteCheckoutMsg(),"Thank you for your order!","FAIL: Checkout completion message was not displayed.");
         checkout.clickBackProductBtn();
        Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory.html"), "FAIL:Product Listing page was not opened successfully.");



    }
}
