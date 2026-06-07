import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;

public class AmazonTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void verifyPageTitle() {
        driver.get("https://www.saucedemo.com");
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Swag Labs"), "Page title should contain Swag Labs");
        System.out.println("Test 1 PASSED: Page title is - " + title);
    }

    @Test(priority = 2)
    public void verifyUsernameFieldVisible() {
        driver.get("https://www.saucedemo.com");
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
        );
        Assert.assertTrue(username.isDisplayed(), "Username field should be visible");
        System.out.println("Test 2 PASSED: Username field is visible");
    }

    @Test(priority = 3)
    public void verifyPasswordFieldVisible() {
        driver.get("https://www.saucedemo.com");
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("password"))
        );
        Assert.assertTrue(password.isDisplayed(), "Password field should be visible");
        System.out.println("Test 3 PASSED: Password field is visible");
    }

    @Test(priority = 4)
    public void verifyLoginWithValidCredentials() {
        driver.get("https://www.saucedemo.com");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        wait.until(ExpectedConditions.urlContains("inventory"));
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Should be redirected to inventory page after login");
        System.out.println("Test 4 PASSED: Login successful - " + driver.getCurrentUrl());
    }

    @Test(priority = 5)
    public void verifyLoginWithInvalidCredentials() {
        driver.get("https://www.saucedemo.com");
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_pass");
        driver.findElement(By.id("login-button")).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        boolean errorExists = driver.findElements(
                By.cssSelector("h3[data-test='error']")).size() > 0;
        Assert.assertTrue(errorExists, "Error message should appear for invalid login");
        System.out.println("Test 5 PASSED: Error message shown for invalid credentials");
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}