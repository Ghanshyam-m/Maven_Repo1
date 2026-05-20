package sel1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class LaunchEdgeTest {

    @Test
    public void launchBrowser() throws InterruptedException {

        // Set path of EdgeDriver (make sure file exists here)
        System.setProperty("webdriver.edge.driver", "C:\\Program Files\\EdgeDriver\\msedgedriver.exe");

        // Edge options (NO headless → browser will be visible)
        EdgeOptions options = new EdgeOptions();

        // Launch Edge browser
        WebDriver driver = new EdgeDriver(options);

        // Open website
        driver.get("https://www.google.com");

        // Maximize window
        driver.manage().window().maximize();

        // Print title
        System.out.println("Title: " + driver.getTitle());

        // Wait so you can see browser
        Thread.sleep(5000);

        // Close browser
        driver.quit();
    }
}