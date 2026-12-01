package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testBase.ConstructorBase;

import java.util.List;
import java.util.NoSuchElementException;

public class ProductListingPage extends ConstructorBase {
    WebDriverWait wait;
    @FindBy(id="react-burger-menu-btn")
   public WebElement sidebarICOn;

    @FindBy(css=".bm-menu")
   public WebElement productListingMenu;

    @FindBy(id="logout_sidebar_link")
    WebElement logout_sidebar;

    @FindBy(css = "div.inventory_item")
    List<WebElement> products;

    @FindBy(css=".shopping_cart_badge")
    WebElement cartBadge;

    @FindBy(css=".shopping_cart_link")
    WebElement shopingCartIcon;

    public ProductListingPage(WebDriver driver, WebDriverWait wait) {
        super(driver);
        this.wait=wait;
    }

    public void clickSideIcon()
    {
        sidebarICOn.click();
    }
    public void  clickSidebarIcon()
    {
        sidebarICOn.click();
    }
    public void clickLogout()
    {
       wait.until(ExpectedConditions.elementToBeClickable(logout_sidebar)).click();
    }

    public void clickProductButton(String productName) {

        for (WebElement product : products) {

            String actualProductName = product.findElement(By.cssSelector("[data-test='inventory-item-name']")).getText();

            if (actualProductName.equalsIgnoreCase(productName)) {

                WebElement button = product.findElement(By.tagName("button"));
                button.click();
                return;
            }
        }

        throw new NoSuchElementException("Product not found: " + productName);

   }
    public void clickonCartIcon()
    {
        shopingCartIcon.click();
    }
    public int getProductCount()
    {
        String cartCount = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".shopping_cart_badge"))).getText();
      return Integer.parseInt(cartCount);
    }

}
