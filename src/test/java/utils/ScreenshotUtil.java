package utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);

    public static String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            logger.warn("Driver is null. Cannot capture screenshot.");
            return "";
        }
        
        String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String destination = System.getProperty("user.dir") + "/reports/screenshots/" + testName + "_" + dateName + ".png";
        
        File finalDestination = new File(destination);
        try {
            FileUtils.copyFile(source, finalDestination);
            logger.info("Screenshot saved: " + destination);
        } catch (IOException e) {
            logger.error("Failed to capture screenshot: " + e.getMessage());
        }
        return destination;
    }
}
