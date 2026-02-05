package amazon;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AmazonAutocompleteTest {
	WebDriver driver;
	WebDriverWait wait;

	@BeforeClass
	public void setUp() {
		ChromeOptions chromOptions = new ChromeOptions();
		chromOptions.addArguments("--start-maximized");
		driver = new ChromeDriver(chromOptions);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@Test
	public void selectAutoCompleteSuggestions() {
		try {
			driver.get("https://www.amazon.in");
			WebElement searchBar = driver.findElement(By.id("twotabsearchtextbox"));
			searchBar.sendKeys("iphone");

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".s-suggestion")));
			List<WebElement> suggestions = driver.findElements(By.cssSelector(".s-suggestion"));

			if (suggestions.size() >= 4) {
				suggestions.get(3).click();
			} else {
				System.out.println("Less than 4 suggestions available.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
