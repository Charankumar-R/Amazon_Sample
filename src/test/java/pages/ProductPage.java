package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

import java.util.List;

public class ProductPage {
    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(ProductPage.class);

    @FindBy(xpath = "//div[@data-component-type='s-search-result']")
    private List<WebElement> searchResults;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isProductPresent(String expectedName, String expectedPrice) {
        logger.info("Validating product presence: Name=" + expectedName + ", Price=" + expectedPrice);
        WaitHelper.waitForElementsVisible(driver, searchResults, 10);
        
        for (WebElement result : searchResults) {
            try {
                String title = result.findElement(By.xpath(".//h2//span")).getText();
                String priceWhole = "";
                try {
                     priceWhole = result.findElement(By.xpath(".//span[@class='a-price-whole']")).getText().replace(",", "");
                } catch (Exception e) {
                     // price might not be present for all items
                }

                if (title.contains(expectedName)) {
                    logger.info("Found matching product title. Expected: " + expectedName + ", Actual: " + title);
                    if (expectedPrice != null && !expectedPrice.isEmpty()) {
                        if (priceWhole.equals(expectedPrice)) {
                             logger.info("Price also matches: " + priceWhole);
                             return true;
                        } else {
                             logger.warn("Price mismatch for " + title + ". Expected: " + expectedPrice + ", Actual: " + priceWhole);
                        }
                    } else {
                         return true; // if no price to compare
                    }
                }
            } catch (Exception e) {
                 logger.debug("Error parsing a product item: " + e.getMessage());
            }
        }
        logger.error("Product Name=" + expectedName + " with Price=" + expectedPrice + " not found!");
        return false;
    }
}
