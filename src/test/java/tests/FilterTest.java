package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;
import pages.SubCategoryPage;
import utils.RetryAnalyzer;

public class FilterTest extends BaseTest {

    @Test(description = "Verify Filter Application on Search Results", retryAnalyzer = RetryAnalyzer.class)
    public void testFilterApplication() {
        logger.info("Starting Filter Test...");
        SubCategoryPage globalSearch = new SubCategoryPage(driver);

        globalSearch.searchProduct("Laptop");

        // Assume 'HP' is an available brand filter
        ProductPage filteredPage = globalSearch.applyFilter("HP");

        boolean isPresent = filteredPage.isProductPresent("HP", null);
        Assert.assertTrue(isPresent, "Filtered results did not contain the expected brand.");
    }
}
