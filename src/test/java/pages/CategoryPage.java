package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

public class CategoryPage {

    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(CategoryPage.class);

    // Scrollable hamburger menu container
    @FindBy(id = "hmenu-content")
    private WebElement menuContainer;

    // Target menu item
    @FindBy(xpath = "//a[normalize-space()='All Electronics']")
    private WebElement allElectronics;

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public SubCategoryPage selectCategory(String category) {

        logger.info("Selecting category: " + category);

        // wait for element presence
        WaitHelper.waitForElementVisible(driver, allElectronics, 15);

        // scroll the hamburger menu container
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollTop = arguments[0].scrollHeight",
                menuContainer
        );

        // wait until clickable
        WaitHelper.waitForElementClickable(driver, allElectronics, 10);

        // click element
        allElectronics.click();

        return new SubCategoryPage(driver);
    }
}