package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SwiggyCartPage;
import pages.SwiggyLandingPage;
import pages.SwiggySearchPage; // This imports your search page layer

import java.util.HashMap;
import java.util.Map;

public class SwiggyE2ETest {
    WebDriver driver;
    SwiggyLandingPage landingPage;
    SwiggySearchPage searchPage; // Declaring the search page object
    SwiggyCartPage cartPage;

    @BeforeMethod
    public void setup() {
        // Step 1: Handle browser geolocation popups automatically
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("profile.default_content_setting_values.geolocation", 2);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.swiggy.com/");

        // Step 2: Initialize both page objects with the active driver session
        landingPage = new SwiggyLandingPage(driver);
        searchPage = new SwiggySearchPage(driver);
        cartPage = new SwiggyCartPage(driver);
    }

    @Test
    public void verifyUserCanSearchAndAddFood() {
        // Landing Page
        landingPage.enterDeliveryLocation("Amritsar");
        landingPage.selectLocationFromDropdown();


        searchPage.clickSearchIcon();
        searchPage.searchForFoodItem("Pizza");
        searchPage.selectFirstResultAndAdd();

        System.out.println("Success: End-to-End flow executed up to adding an item to the cart!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            //driver.quit();
        }
    }
}
