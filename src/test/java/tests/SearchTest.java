package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;
import pages.SubCategoryPage;
import utils.RetryAnalyzer;

public class SearchTest extends BaseTest {

    @Test(description = "Verify General Search Functionality", retryAnalyzer = RetryAnalyzer.class)
    public void testGeneralProductSearch() {
        logger.info("Starting Search Test...");
        // Directly search from whatever page we load into (HomePage initially)
        SubCategoryPage globalSearch = new SubCategoryPage(driver);

        String productName = "iPhone 15";
        ProductPage productPage = globalSearch.searchProduct(productName);

        boolean isPresent = productPage.isProductPresent("iPhone", null); // Just check name roughly
        Assert.assertTrue(isPresent, "Search results did not contain expected product name.");
    }
}
