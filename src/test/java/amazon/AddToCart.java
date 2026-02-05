package amazon;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AddToCart {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@Test
	public void addTocart() {
		driver.get("https://www.amazon.in");
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		WebElement submitBtn = driver.findElement(By.id("nav-search-submit-button"));
		searchBox.sendKeys("iphone 13");
		submitBtn.click();
		
		List<WebElement> suggestions = driver.findElements(By.xpath("//h2//span[contains(text(),'Apple iPhone 13')]"));
		
		if(suggestions.size()>=10) {
			suggestions.get(9).click();
		} else {
			System.out.println("Less than 10 suggestions available");
		}
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div/a")));		
	}
	
	@AfterClass
	public void tearDown() {
		if(driver!=null)
			driver.quit();
	}
	
}
