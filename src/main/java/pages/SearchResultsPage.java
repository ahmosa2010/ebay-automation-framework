package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {
    WebDriver driver;

    By results = By.cssSelector(".s-item");
    By manualFilter = By.xpath("//span[text()='Manual']");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getResultsCount() {
        return driver.findElements(results).size();
    }

    public void applyManualFilter() {
        driver.findElement(manualFilter).click();
    }
}
