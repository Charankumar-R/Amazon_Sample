package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

public class CategoryPage {
    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(CategoryPage.class);

    @FindBy(xpath = "//a[text()='Cameras & Photography' or contains(text(), 'Camera')]")
    private WebElement cameraCategoryText;

    @FindBy(xpath = "//a[text()='Mobiles, Computers' or contains(text(), 'Mobile')]")
    private WebElement mobileCategoryText;

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public SubCategoryPage selectCategory(String categoryName) {
        logger.info("Selecting category: " + categoryName);
        String categoryXpath = "//a[contains(text(), '" + categoryName + "')]";
        WebElement categoryLink = WaitHelper.waitForElementPresence(driver, By.xpath(categoryXpath), 10);
        WaitHelper.waitForElementClickable(driver, categoryLink, 10).click();
        return new SubCategoryPage(driver);
    }
}
