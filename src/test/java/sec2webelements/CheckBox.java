package sec2webelements;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CheckBox {
    WebDriver driver;
    @BeforeTest
    public void setup() {

        //webdriver initialization

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        // driver.get("https://trytestingthis.netlify.app/");
        driver.get("https://trytestingthis.netlify.app/");
        driver.manage().window().maximize();
    }
    @Test
    public void checkbox(){
      WebElement ckbox= driver.findElement(By.id("motion"));
      ckbox.click();



    }
}
