package testBase;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;

import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.io.IOException;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;


public class DriverSetup {


    public WebDriverWait wait;
    public SoftAssert softassert;
    public Actions mouse;


    @BeforeClass
    @Parameters({"browsers"})
    public void setup(String browsers) throws IOException {

        switch (browsers) {
            case "Chrome":
                DriverManager.setDriver(new ChromeDriver());
                break;

            case "Edge":
                DriverManager.setDriver(new EdgeDriver());
                break;
            case "FirFox":
                DriverManager.setDriver(new FirefoxDriver());
                break;
            default:
                System.out.println("Browser not Mach");
                return;
        }


        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().manage().deleteAllCookies();
        wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
        mouse=new Actions(DriverManager.getDriver());
        softassert = new SoftAssert();
        DriverManager.getDriver().get("https://www.saucedemo.com/");
    }

    @AfterClass
    public void tearDown() {

            softassert.assertAll();
        DriverManager.getDriver().close();
            DriverManager.getDriver().quit();
          DriverManager.unload();

        }


}