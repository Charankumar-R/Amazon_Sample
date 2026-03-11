package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

public class HomePage {

    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(HomePage.class);

    @FindBy(id = "nav-hamburger-menu")
    private WebElement hamburgerMenu;

    @FindBy(xpath = "//div[text()='TV, Appliances, Electronics']")
    private WebElement electronicsMenu;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public CategoryPage navigateToElectronics() {

        logger.info("Opening hamburger menu...");
        WaitHelper.waitForElementClickable(driver, hamburgerMenu, 10).click();

        logger.info("Selecting TV, Appliances, Electronics...");
        WaitHelper.waitForElementClickable(driver, electronicsMenu, 10).click();

        // Wait until the submenu containing "All Electronics" is loaded
        WaitHelper.waitForElementPresence(
                driver,
                By.xpath("//ul[contains(@class,'hmenu-visible')]//a[normalize-space()='All Electronics']"),
                15
        );

        return new CategoryPage(driver);
    }
}