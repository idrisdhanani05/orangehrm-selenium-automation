import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrangeHRMTest {

    WebDriver driver;
    WebDriverWait wait;

   @Before
public void setUp() {
    driver = new ChromeDriver();
    driver.manage().window().maximize();

    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    wait = new WebDriverWait(driver, Duration.ofSeconds(15));
}

    @Test
    public void validLoginTest() {

        // ID locator
        driver.findElement(By.id("app"));

        // Name locator
       wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.name("username"))).sendKeys("Admin");

        // Name locator
      wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.name("password"))).sendKeys("admin123");

        // CSS Selector locator
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // JUnit Assertion
        assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    public void invalidLoginTest() {

        
        // XPath locator
       wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@name='username']")))
        .sendKeys("WrongUser");
        // XPath locator
       wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@name='password']")))
        .sendKeys("WrongPassword");

        // CSS Selector locator
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // JUnit Assertion
        assertTrue(driver.getCurrentUrl().contains("/auth/login"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}