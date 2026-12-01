package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import testBase.DriverManager;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShot {
    public static String takesScreenshot(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String screenshotPath = System.getProperty("user.dir") + "\\screenshots\\testscreenshot_" + timeStamp + "_"
                + tname + ".jpg";
        TakesScreenshot screenshot = (TakesScreenshot) DriverManager.getDriver();
        File file = screenshot.getScreenshotAs(OutputType.FILE);
        File srcFile = new File(screenshotPath);
        FileUtils.copyFile(file, srcFile);

        return screenshotPath;

    }

}
