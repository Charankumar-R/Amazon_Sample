package base;

import config.ConfigManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        logger.info("Setting up the test context...");
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        
        ConfigManager config = ConfigManager.getInstance();
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
        
        logger.info("Navigating to URL: " + config.getAppUrl());
        driver.get(config.getAppUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("Tearing down the test context...");
        DriverFactory.quitDriver();
    }
}
