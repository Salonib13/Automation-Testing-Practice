import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task20 {
    public static void main(String args[])
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationcentral.com/demo/alerts.html");


        //simple alert
        driver.findElement(By.cssSelector("[data-target='alert-tab']")).click();
        driver.findElement(By.xpath("//button[text()='Show Alert']")).click();
        Alert simpleAlert = driver.switchTo().alert();
        System.out.println("Show Simple Alert msg : " +simpleAlert.getText());
        simpleAlert.accept();
        System.out.println("Simple Alert is completed");

        //prompt alert
       driver.findElement(By.cssSelector("[data-target='prompt-tab']")).click();
        driver.findElement(By.xpath("//button[normalize-space()='Show Prompt']")).click();
       Alert promptAlert = driver.switchTo().alert();
       System.out.println("Show prompt Alert text : " +promptAlert.getText());
       promptAlert.sendKeys("saloni");
       promptAlert.accept();
       System.out.println("Prompt Alert is completed");

       //confirm tab
        driver.findElement(By.cssSelector("[data-target='confirm-tab']")).click();
        driver.findElement(By.xpath("//button[normalize-space()='Show Confirm']")).click();
        Alert confirmAlert = driver.switchTo().alert();
        System.out.println("Show confirm Alert text : " +confirmAlert.getText());
        confirmAlert.dismiss();
        System.out.println("Confirm Alert is completed");

        driver.quit();
    }
}
