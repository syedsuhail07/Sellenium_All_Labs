package Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part3_Address {
	public static void main(String args[]) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/address/add");
		
		WebElement loginEmail = driver.findElement(By.id("input-email"));
		loginEmail.sendKeys("suhailtaj012@gmail.com");
		
		WebElement loginPasssword = driver.findElement(By.id("input-password"));
		loginPasssword.sendKeys("Suhail12@");
		
		WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
		loginBtn.click();
		
		WebElement addAddress = driver.findElement(By.xpath("//a[text()='New Address']"));
		addAddress.click();
		
		WebElement firstNameInAddress = driver.findElement(By.id("input-firstname"));
		firstNameInAddress.sendKeys("Suhail");
		
		WebElement lastNameInAddress = driver.findElement(By.id("input-lastname"));
		lastNameInAddress.sendKeys("Syed");
		
		WebElement address1 = driver.findElement(By.id("input-address-1"));
		address1.sendKeys("!st main road, Rajula COlony, Rayachoti, Andhrapradesh");
		
		WebElement city = driver.findElement(By.id("input-city"));
		city.sendKeys("Rayachoti");
		
		WebElement postCode = driver.findElement(By.id("input-postcode"));
		postCode.sendKeys("516269");
		 
		WebElement countryDropDown = driver.findElement(By.id("input-country"));
		
		
		Select selectCountry = new Select(countryDropDown);
		selectCountry.selectByValue("99");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("input-zone")));

        // Re-locate state dropdown (to avoid stale element)
        WebElement stateDropDown = driver.findElement(By.id("input-zone"));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("input-zone"), "Andhra Pradesh"));

        // Select state
        Select selectState = new Select(stateDropDown);
        selectState.selectByVisibleText("Andhra Pradesh");
        
        WebElement continueBtn = driver.findElement(By.xpath("//input[@value='Continue']"));
        continueBtn.click();
	}
}