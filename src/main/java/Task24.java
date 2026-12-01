import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Task24 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        Path destination = Path.of("screeshots/login.png");
        Files.createDirectories(destination.getParent());
        Files.copy(source.toPath(),destination, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Screenshot captured successfully!");
        driver.quit();
    }

}
