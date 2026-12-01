import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Task21 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {


            driver.get("https://demoqa.com/nestedframes");
            List<WebElement> frames = driver.findElements(By.tagName("iframe"));
            System.out.println("Total main page frames: " + frames.size());
            driver.switchTo().frame(0);
            WebElement parentText = driver.findElement(By.tagName("body"));
            System.out.println("Part 1: " + parentText.getText());
            driver.switchTo().defaultContent();


            WebElement parentFrame = driver.findElement(By.id("frame1"));
            driver.switchTo().frame(parentFrame);
            System.out.println("Part 2: Switched using WebElement");
            WebElement childFrame = driver.findElement(By.tagName("iframe"));
            driver.switchTo().frame(childFrame);
            WebElement childText = driver.findElement(By.tagName("body"));
            System.out.println("Child frame text: " + childText.getText());
            driver.switchTo().defaultContent();




            driver.get("https://demoqa.com/frames");
            driver.switchTo().frame("frame1");
            WebElement heading = driver.findElement(By.id("sampleHeading"));
            System.out.println("Part 3: " + heading.getText());
            driver.switchTo().defaultContent();




            driver.get("https://demoqa.com/nestedframes");
            driver.switchTo().frame("frame1");
            System.out.println("Switched to parent frame");
            WebElement child = driver.findElement(By.tagName("iframe"));
            driver.switchTo().frame(child);
            System.out.println("Switched to child frame");
            WebElement childBody = driver.findElement(By.tagName("body"));
            System.out.println("Child text: " + childBody.getText());

            driver.switchTo().parentFrame();
            System.out.println("Returned to parent frame");


            driver.switchTo().defaultContent();
            System.out.println("Returned to main webpage");

        }
        finally
        {

            driver.quit();

        }
    }
}
