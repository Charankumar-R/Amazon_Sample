package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CategoryPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SubCategoryPage;
import utils.ExcelReader;
import utils.RetryAnalyzer;

public class CategoryTest extends BaseTest {
@DataProvider(name = "categoryData")
public Object[][] getCategoryData() {
    ExcelReader excelReader = new ExcelReader("src/test/resources/testdata.xlsx");
    Object[][] data = excelReader.getTestData("Categories");

    System.out.println("Category rows loaded: " + data.length);

    return data;
}

    @Test(description = "Verify Navigation and Product in Electronics Category", 
          dataProvider = "categoryData", 
          retryAnalyzer = RetryAnalyzer.class)
    public void testElectronicsCategoryNavigation(String mainCategory, String subCategory, String productName, String expectedPrice) {
        HomePage homePage = new HomePage(driver);
        logger.info("Starting Category Test for: " + mainCategory + " -> " + subCategory);

        CategoryPage categoryPage = homePage.navigateToElectronics();
        SubCategoryPage subCategoryPage = categoryPage.selectCategory(mainCategory);
        subCategoryPage.selectSubCategory(subCategory);
        
        // Either search the product or just validate presence in the current list
        ProductPage productPage = subCategoryPage.searchProduct(productName);
        
        boolean isPresent = productPage.isProductPresent(productName, expectedPrice);
        Assert.assertTrue(isPresent, "Product " + productName + " with price " + expectedPrice + " was not found in " + subCategory);
    }
}
