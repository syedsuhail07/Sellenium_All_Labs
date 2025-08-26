package Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Part245 {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step-1: Enter invalid First Name
        WebElement firstName = driver.findElement(By.id("input-firstname"));
        String firstNameInput = "ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFG";
       
        firstName.clear();
        firstName.sendKeys(firstNameInput);

        WebElement continueBtn = driver.findElement(By.xpath("//input[@value='Continue']"));
        continueBtn.click();

        // Wait for First Name error message
        WebElement firstNameError = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'First Name must be between')]")));

        if (firstNameError.isDisplayed()) {
            System.out.println("First Name validation PASSED, Error showed");
        } else {
            System.out.println("First Name validation FAILED, Error not displayed");
        }

        // Enter invalid Last Name
        WebElement lastName = driver.findElement(By.id("input-lastname"));
        String lastNameInput = "ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFG";
        lastName.clear();
        lastName.sendKeys(lastNameInput);

        WebElement continueBtn1 = driver.findElement(By.xpath("//input[@value='Continue']"));
        continueBtn1.click();

        // Wait for Last Name error message
        WebElement lastNameError = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Last Name must be between')]")));

        if (lastNameError.isDisplayed()) {
            System.out.println("Last Name validation PASSED, Error showed");
        } else {
            System.out.println("Last Name validation FAILED, Error not displayed");
        }

        firstName = driver.findElement(By.id("input-firstname"));
        firstName.clear();
        firstName.sendKeys("Suhail");
        
        lastName = driver.findElement(By.id("input-lastname"));
        lastName.clear();
        lastName.sendKeys("Syed");
        
        WebElement email = driver.findElement(By.id("input-email"));
        email.sendKeys("suhailtaj012@gmail.com");
        
        WebElement telephone = driver.findElement(By.id("input-telephone"));
        telephone.sendKeys("1234567890");
        
        WebElement password = driver.findElement(By.id("input-password"));
        password.sendKeys("Suhail12@");
        
        WebElement passwordConfirm = driver.findElement(By.id("input-confirm"));
        passwordConfirm.sendKeys("Suhail12@");
        
        WebElement checkBox = driver.findElement(By.name("agree"));
        checkBox.click();
        
        WebElement continueBtn2 = driver.findElement(By.xpath("//input[@value='Continue']"));
        continueBtn2.click();
        
        WebElement alreadyRegisteredMsg = wait.until
        		(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Warning: E-Mail Address is already registered!')]")));
        if(alreadyRegisteredMsg.isDisplayed()) {
        	System.out.println("Already registered validation passed,Error showed");
        } else {
        	System.out.println("Already registered validation failed,Error not showed");
        }
    }
}