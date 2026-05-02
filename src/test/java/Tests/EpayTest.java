package Tests;

import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;
import utils.DriverManager;
import io.qameta.allure.Step;

public class EpayTest {
    WebDriver driver;
    HomePage home;
    SearchResultsPage results;

    @Test
    public void testSearchFlow() throws InterruptedException {
        driver = DriverManager.getDriver();

        home = new HomePage(driver);
        home.open();

        assert home.isLoaded();

        try {
            home.search("mazda mx-5");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        results = new SearchResultsPage(driver);

        int count = results.getResultsCount();
        System.out.println("Results count: " + count);
        Thread.sleep(5000);

        results.applyManualFilter();
        driver.close();
        driver.quit();

    }
    @Test
    @Epic("Ebay Search")
    @Feature("Search Functionality")
    @Story("Search Mazda MX-5")
    @Severity(SeverityLevel.CRITICAL)
    public void searchTest() {

        System.out.println("Open browser");

        System.out.println("Search Mazda MX-5");

        System.out.println("Validate results");
    }

    @Step("Open eBay homepage")
    public void openHomePage() {}

    @Step("Search for product: {product}")
    public void searchProduct(String product) {}

    @Step("Validate results are displayed")
    public void validateResults() {}
}

