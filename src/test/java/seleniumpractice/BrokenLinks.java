package seleniumpractice;

import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BrokenLinks {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	@Test
	public void verifyBrokenLinks() {
		driver.get("https://bstackdemo.com/");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		for(WebElement link:links) {
			String url = link.getDomAttribute("href");
			verifyLink(url);
		}
	}
	
	public static void verifyLink(String url) {
		try {
			URL link = new URL(url);
			//HttpURLConnection httpURLConnection = new HttpU
		}catch(Exception e) {
			
		}
	}
	
	@AfterClass
	public void tearDown() {
		if(driver!=null)
			driver.close();
	}
}
