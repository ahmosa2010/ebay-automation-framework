package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    By searchBox = By.id("gh-ac");
    By searchButton = By.className("gh-search-button__label");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://www.ebay.com/");
    }

    public boolean isLoaded() {
        return driver.getTitle().contains("eBay");
    }

    public void search(String term) throws InterruptedException {
        driver.findElement(searchBox).sendKeys(term);
        driver.findElement(searchButton).click();

    }
}

