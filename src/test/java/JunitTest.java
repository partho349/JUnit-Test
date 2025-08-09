import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class JunitTest {
    WebDriver driver;

    @BeforeAll
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @DisplayName("Visit Url and chcek if title is showing properly")
    @Test
    public void visitUrl() {
        driver.get("https://demoqa.com/elements");
        String actualResult = driver.getTitle();
        String acceptedResult = "DEMOQA";
        Assertions.assertEquals(actualResult, acceptedResult);
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertTrue(currentUrl.contains("elements"));
        System.out.println(driver.getPageSource());

    }
    @Test
   public void formAutomation(){
        driver.get("https://demoqa.com/text-box");
        driver.findElement(By.id("userName")).sendKeys("Test User");
        driver.findElement(By.cssSelector("[type=email]")).sendKeys("test@test.com");
        List<WebElement> addressElem= driver.findElements(By.className("form-control"));
        addressElem.get(2).sendKeys("Gulsan");
        addressElem.get(3).sendKeys("Dhaka");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
        driver.findElements(By.tagName("submit")).get(1).click();


    }

}