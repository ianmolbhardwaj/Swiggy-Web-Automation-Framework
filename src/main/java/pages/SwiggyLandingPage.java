package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SwiggyLandingPage {
    private final WebDriver driver;
    private final WebDriverWait wait;


    private final By locationInput = By.id("location");


    public SwiggyLandingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void enterDeliveryLocation(String locationName) {
        WebElement inputElement = wait.until(ExpectedConditions.elementToBeClickable(locationInput));
        inputElement.clear();
        inputElement.sendKeys(locationName);
    }

    public void selectLocationFromDropdown() {
        selectLocationFromDropdown("Amritsar");
    }

    public void selectLocationFromDropdown(String locationName) {
        By dropdownSuggestion = By.xpath("//span[contains(normalize-space()," + xpathLiteral(locationName) + ")]");
        WebElement suggestionElement = wait.until(ExpectedConditions.elementToBeClickable(dropdownSuggestion));
        suggestionElement.click();
    }

    private String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }

        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }

        String[] parts = value.split("'");
        StringBuilder literal = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                literal.append(", \"'\", ");
            }
            literal.append("'").append(parts[i]).append("'");
        }
        literal.append(")");
        return literal.toString();
    }
}
