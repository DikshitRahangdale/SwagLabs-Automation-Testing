package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import testBase.ConstructorBase;

import java.util.List;
import java.util.NoSuchElementException;

public class CheckOut extends ConstructorBase {

    @FindBy(id="first-name")
    WebElement firstName;

    @FindBy(id="last-name")
    WebElement lastName;

    @FindBy(id="postal-code")
    WebElement postalCode;

    @FindBy(id="continue")
    WebElement continueButton;

    @FindBy(id="finish")
    WebElement finishButton;

    @FindBy(css=".cart_item")
    List<WebElement> products;

    @FindBy(css=".complete-header")
    WebElement completeCheckoutMsg;

    @FindBy(id="back-to-products")
    WebElement backToProductsBtn;

    public CheckOut(WebDriver driver)
    {
       super(driver);
    }

    public void enterFirstName(String firstName)
    {
        this.firstName.sendKeys(firstName);
    }
    public void enterLastName(String LastName)
    {
        this.lastName.sendKeys(LastName);
    }
    public void enterPostalCode(String code)
    {
        this.postalCode.sendKeys(code);
    }

    public void clickOnContinueButton()
    {
        continueButton.click();
    }

    public void clickOnFinishBtn()
    {
        finishButton.click();
    }

    public Boolean compaireProducts(String productName) {

        for (WebElement product : products) {

            String actualProductName = product.findElement(By.cssSelector("[data-test='inventory-item-name']")).getText();

            if (actualProductName.equalsIgnoreCase(productName)) {
                return true;
            }
        }

       return false;

    }

    public String getCompleteCheckoutMsg()
    {
      return   completeCheckoutMsg.getText();
    }
    public void clickBackProductBtn()
    {
        backToProductsBtn.click();
    }
}
