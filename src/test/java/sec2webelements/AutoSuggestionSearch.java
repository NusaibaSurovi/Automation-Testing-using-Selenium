package sec2webelements;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
public class AutoSuggestionSearch {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        // WebDriver initialization
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().window().maximize();
    }

    @Test
    public void autoSuggestionSearchTest() {
        WebElement autoSuggest = driver.findElement(By.id("autosuggest"));
        autoSuggest.sendKeys("Ban");

        // Wait until suggestions are visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("li.ui-menu-item div")));

        // Get all suggestion options
        List<WebElement> options = driver.findElements(By.cssSelector("li.ui-menu-item div"));

        // Loop through suggestions and click Bangladesh
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase("Bangladesh")) {
                option.click();
                break;
            }
        }
    }
}

