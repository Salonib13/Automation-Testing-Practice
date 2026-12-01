import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task22 {
    public static void main(String args[])
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/hovers");
        Actions actions = new Actions(driver);
        WebElement profile = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
        actions.moveToElement(profile).perform();
        WebElement profileInfo = driver.findElement(By.xpath("(//div[@class='figcaption'])[1]"));
        if (profileInfo.isDisplayed())
        {
            System.out.println("PASS - Mouse hover successful");
            System.out.println("Profile information: " + profileInfo.getText());
        }
        else {
            System.out.println("FAIL - Profile information not displayed");
        }
        driver.quit();

    }
}
