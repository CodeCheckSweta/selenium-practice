package seleniumpractice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GetWindowHandles {
	WebDriver driver;
	WebDriverWait wait;

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));		
	}
	
	@Test
	public void getWindowHandles() {
		driver.get("https://secure.indeed.com/account/login");
		driver.findElement(By.id("login-google-button")).click();
		Set<String> windows = driver.getWindowHandles();
		System.out.println(windows);
		for(String window:windows) {
			driver.switchTo().window(window);
			//if(driver.getTitle().contains(""))
		}
		
	}
	
	@AfterClass
	public void tearDown() {
		if(driver!=null)
			driver.close();
	}
}
