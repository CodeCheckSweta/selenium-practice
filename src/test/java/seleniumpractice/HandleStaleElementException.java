package seleniumpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HandleStaleElementException {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));		
	}
	
	@Test
	public void staleElementExceptionTest() {
		driver.get("https://www.lambdatest.com/selenium-playground/");
		WebElement tableDataSearchLink = driver.findElement(By.linkText("Table Data Search"));
		tableDataSearchLink.click();
		
		WebElement filterByField = driver.findElement(By.id("task-table-filter"));
		filterByField.sendKeys("in progress");
		
		driver.navigate().back();
		tableDataSearchLink.click();
		
		// Using WebDriverWait to wait until the element is available again
	    filterByField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("task-table-filter")));
		filterByField.sendKeys("completed");
	}


	@AfterClass
	public void tearDown() {
		if(driver!=null)
			driver.quit();
	}


}
