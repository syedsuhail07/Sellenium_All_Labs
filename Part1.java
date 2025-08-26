package Project;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Part1 {
    public static void main(String[] args) {
        // setup chrome driver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1. Launch the URL on Chrome
        driver.get("https://tutorialsninja.com/demo/index.php?");

        // 2. Verify 'Title' of the page
        String expectedTitle = "Your Store";   // ✅ corrected spelling
        String actualTitle = driver.getTitle();

        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title verified: " + actualTitle);
        } else {
            System.out.println("Title mismatch. Actual: " + actualTitle);
        }

        // 3. Click on 'My Account' dropdown
        driver.findElement(By.linkText("My Account")).click();

        // 4. Select 'Register' from dropdown
        driver.findElement(By.linkText("Register")).click();

        // 5. Verify heading ‘Register Account'
        WebElement heading = driver.findElement(By.xpath("//h1[text()='Register Account']"));
        if (heading.getText().equals("Register Account")) {
            System.out.println("Heading Verified: " + heading.getText());
        } else {
            System.out.println("Heading mismatched");
        }

        // 6. Click on 'Continue' button at the bottom of the page
        driver.findElement(By.xpath("//input[@value='Continue']")).click();  // ✅ corrected locator

        // 7. Verify warning message 'Warning: You must agree to the Privacy Policy!'
        WebElement warningMsg = driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]"));
        String expectedMsg = "Warning: You must agree to the Privacy Policy!";
        if (warningMsg.getText().contains(expectedMsg)) {
            System.out.println("Warning message verification passed");
        } else {
            System.out.println("Warning message verification failed");
        }

        driver.quit();
    }
}
