package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SwiggySearchPage {
    WebDriver driver;
    WebDriverWait wait;


    By searchIcon = By.xpath("//span[normalize-space()='Search']/ancestor::a[1]");
    By searchInput = By.xpath("//input[@placeholder='Search for restaurants and food']");
    By firstRestaurantResult = By.xpath("(//button[@data-testid='autosuggest-item'])[1]");
    By addToCartButton = By.xpath("(//button[contains(@class,'sc-flFixB')])[1]");


    public SwiggySearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void clickSearchIcon() {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement searchLink = wait.until(ExpectedConditions.elementToBeClickable(searchIcon));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchLink);
                return;
            } catch (StaleElementReferenceException ignored) {

            }
        }

        wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();
    }

    public void searchForFoodItem(String foodName) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(foodName);
    }

    public void selectFirstResultAndAdd() {

        WebElement firstResult = wait.until(ExpectedConditions.elementToBeClickable(firstRestaurantResult));
        firstResult.click();


        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        addBtn.click();
    }
}
