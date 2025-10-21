package sec2webelements;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RadioButton {
    WebDriver driver;
    @BeforeTest
    public void setup() {

        //webdriver initialization

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
       // driver.get("https://trytestingthis.netlify.app/");
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().window().maximize();
    }
//@Test(description = "Select the radio button")
    //public void radiobutton(){



  //  WebElement rbutton= driver.findElement(By.id("female"));
       // rbutton.click();

//}

//@Test
    //public void staticdropdown(){
       //WebElement staticdropdown= driver.findElement(By.id("option"));
       //create a select object
    //Select dropdown= new Select(staticdropdown);
    //dropdown.selectByValue("option 2");
    //dropdown.selectByVisibleText("Option 1");
   // dropdown.selectByIndex(2);

@Test
    public void loopdropdown(){
        driver.findElement(By.id("divpaxinfo")).click();
        int i=1;
        while(i<4) {
            driver.findElement(By.id("hrefIncAdt")).click();
            i++;
        }


}


//}
}
