package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class BribooksSmoke {

    @Test
    public void verifyBribooksRegistrationPage() {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        try {
            // Open Bribooks UAT
            driver.get("https://uat.bribooks.com/signup/?back=account/mybooks");

            driver.manage().window().maximize();

            // Assertion 1: Verify page title
            Assert.assertTrue(
                    driver.getTitle().toLowerCase().contains("bribooks"),
                    "Bribooks website did not open correctly"
            );

            // Wait for mobile number field
            By mobileField = By.xpath(
                    "//input[@placeholder='Phone Number']"
            );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(mobileField)
            );

            // Assertion 2: Verify mobile number field is displayed
            Assert.assertTrue(
                    driver.findElement(mobileField).isDisplayed(),
                    "Mobile number field is not displayed"
            );

            System.out.println(
                    "Smoke Test Passed: Bribooks registration page is accessible."
            );

        } finally {
            driver.quit();
        }
    }
}
