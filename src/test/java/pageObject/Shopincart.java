package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testBase.ConstructorBase;

import java.util.List;

public class Shopincart extends ConstructorBase {

    @FindBy(css = "[data-test='inventory-item']")
   public List<WebElement> cartProducts;

    @FindBy(id="checkout")
     WebElement checkoutButton;

WebDriverWait wait;

    public Shopincart(WebDriver driver,WebDriverWait wait) {
        super(driver);
        this.wait=wait;
    }

    public void removeProduct(String productName) {

        for (WebElement product : cartProducts) {

            String actualProductName = product.findElement(
                    By.cssSelector("[data-test='inventory-item-name']")
            ).getText();

            if (actualProductName.equalsIgnoreCase(productName)) {
                WebElement removeButton = product.findElement(
                        By.tagName("button")
                );

                removeButton.click();
                return;
            }
      }

    }

    public void clickOnCheckoutButton() {
        checkoutButton.click();
    }

}
