package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.LoginPage;
import pageObject.ProductListingPage;
import pageObject.Shopincart;
import testBase.DriverSetup;

import static testBase.DriverManager.getDriver;

public class ShoppingCard extends DriverSetup {

    public LoginPage loginpage;
    public ProductListingPage productlistingpage;
    public Shopincart shopincart;

    @Test(priority = 1)
    public void addRemoveProduct()
    {
        loginpage=new LoginPage(getDriver());
        productlistingpage=new ProductListingPage(getDriver(),wait);
        shopincart=new Shopincart(getDriver(),wait);

        loginpage.login("standard_user","secret_sauce");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory.html"), "FAIL: Login was unsuccessful with valid credentials.");
        productlistingpage.clickProductButton("Sauce Labs Bike Light");
        int productCount=productlistingpage.getProductCount();
        Assert.assertEquals(productCount,1,"FAIL: Cart badge count is incorrect. Expected: 1, Actual: " + productCount);
        productlistingpage.clickonCartIcon();
        Assert.assertEquals(getDriver().getCurrentUrl(),"https://www.saucedemo.com/cart.html","FAIL: Shopping Cart page was not opened successfully.");
        shopincart.removeProduct("Sauce Labs Bike Light");
        Assert.assertEquals(shopincart.cartProducts.size(),0,  "FAIL: Cart is not empty. Products were not removed successfully. Remaining products: "
                + shopincart.cartProducts.size());

    }

}
