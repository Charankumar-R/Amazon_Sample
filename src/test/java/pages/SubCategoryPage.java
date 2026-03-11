package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

public class SubCategoryPage {
    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(SubCategoryPage.class);

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    public SubCategoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public SubCategoryPage selectSubCategory(String subCategoryName) {
        logger.info("Selecting sub-category: " + subCategoryName);
        String subCatXpath = "//span[contains(text(), '" + subCategoryName + "')] | //a[contains(text(), '" + subCategoryName + "')]";
        WebElement link = WaitHelper.waitForElementPresence(driver, By.xpath(subCatXpath), 10);
        WaitHelper.waitForElementClickable(driver, link, 10).click();
        return this;
    }

    public ProductPage searchProduct(String productName) {
        logger.info("Searching for product: " + productName);
        WaitHelper.waitForElementVisible(driver, searchBox, 10).clear();
        searchBox.sendKeys(productName);
        searchButton.click();
        return new ProductPage(driver);
    }
    
    public ProductPage applyFilter(String filterName) {
         logger.info("Applying filter: " + filterName);
         String filterXpath = "//span[contains(text(), '" + filterName + "')]/preceding-sibling::div/label/i | //span[text()='" + filterName + "']";
         WebElement filterCheckbox = WaitHelper.waitForElementPresence(driver, By.xpath(filterXpath), 10);
         WaitHelper.waitForElementClickable(driver, filterCheckbox, 10).click();
         return new ProductPage(driver);
    }
}
