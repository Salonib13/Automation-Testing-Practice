import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Task19 {
    public static void main(String args[])
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");
        System.out.println("Implicit Wait completed");

        WebDriverWait expliciteWait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement password = expliciteWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.sendKeys("secret_sauce");

        WebElement loginButton = expliciteWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
        loginButton.click();
        System.out.println("Explicit Wait completed");

        Wait<WebDriver> fluentwait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);

        WebElement inventoryTitle = fluentwait.until(
                d -> d.findElement(By.className("title")));

        System.out.println("Fluent Wait completed");

        System.out.println("Page heading: " + inventoryTitle.getText());
        driver.quit();
    }
}
