import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Task23
{

    public static void main(String args[])
    {

        WebDriver driver = new ChromeDriver();

        try
        {
            driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(5));
            driver.get("https://www.saucedemo.com/");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            // Get page title
            String title = (String) js.executeScript("return document.title");
            System.out.println("Page Title: " + title);
            // Get current URL
            String url = (String) js.executeScript("return document.URL");
            System.out.println("Current URL: " + url);
            // Scroll to bottom
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000);
            // Scroll to top
            js.executeScript("window.scrollTo(0, 0);");
            // Scroll to a particular element
            WebElement loginButton = driver.findElement(By.id("login-button"));
            js.executeScript("arguments[0].scrollIntoView(true);", loginButton);
            System.out.println("Login button found!");
            // Get complete page text
            String pageText = (String) js.executeScript("return document.body.innerText;");
            System.out.println("Page Text: " + pageText);

        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        finally
        {
            driver.quit();
        }
    }
}
