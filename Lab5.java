package Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Lab5 {
    public static void main(String[] args) {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        //	Part 1
        // 1. Launch the URL
        driver.get("https://tutorialsninja.com/demo/index.php?");

        // 2. Verify 'Title' of the page
        String expectedTitle = "Your Store";
        String actualTitle = driver.getTitle();

        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title verified: " + actualTitle);
        } else {
            System.out.println("Title mismatch. Actual: " + actualTitle);
        }

        // 3. Click on 'My Account' dropdown
        driver.findElement(By.linkText("My Account")).click();

        // 4. Select 'Register'
        driver.findElement(By.linkText("Register")).click();

        // 5. Verify heading ‘Register Account'
        WebElement heading = driver.findElement(By.xpath("//h1[text()='Register Account']"));
        if (heading.getText().equals("Register Account")) {
            System.out.println("Heading Verified: " + heading.getText());
        } else {
            System.out.println("Heading mismatched");
        }

        // 6. Click on 'Continue' without filling details
        driver.findElement(By.xpath("//input[@value='Continue']")).click();

        // 7. Verify warning message
        WebElement warningMsg = driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]"));
        String expectedMsg = "Warning: You must agree to the Privacy Policy!";
        if (warningMsg.getText().contains(expectedMsg)) {
            System.out.println("Warning message verification passed");
        } else {
            System.out.println("Warning message verification failed");
        }
        
        

        // Part 2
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
        firstName.sendKeys("Chakradhar");
        
        lastName = driver.findElement(By.id("input-lastname"));
        lastName.clear();
        lastName.sendKeys("Reddy");
        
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


//        driver.quit();
    }
}
