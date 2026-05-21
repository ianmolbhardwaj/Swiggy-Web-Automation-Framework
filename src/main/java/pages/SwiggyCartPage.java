package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SwiggyCartPage {
    WebDriver driver;
    WebDriverWait wait;


    By cartIcon = By.xpath("//span[text()='Cart'] | //a[@href='/checkout']");
    By cartItemName = By.xpath("//div[@class='_33_Z_'] | //div[contains(@class,'ItemName')]"); // Swiggy's cart item text indicator


    public SwiggyCartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void navigateToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public String getCartItemNameText() {
        WebElement itemNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemName));
        return itemNameElement.getText();
    }
}