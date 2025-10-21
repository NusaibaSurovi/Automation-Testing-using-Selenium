package sec1locators;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestLocators {

    @BeforeTest
    public void setup() {

        //webdriver initialization

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/v1/");

    }

    @Test
    public void loginsaucedemo() {
        System.out.println("Mohoshi");
    }

}
