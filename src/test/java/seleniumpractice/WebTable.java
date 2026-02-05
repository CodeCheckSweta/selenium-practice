package seleniumpractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class WebTable {
	WebDriver driver;
	WebDriverWait wait;

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.dezlearn.com/webtable-example/");
	}

	@Test(dataProvider = "names")
	public void checkUpdate(String name) {

		List<WebElement> rows = driver.findElements(By.xpath("//div[@data-id='004334a']//tbody/tr"));

		for (int i = 2; i <= rows.size(); i++) {
			WebElement nm = driver.findElement(By.xpath("//div[@data-id='004334a']//tbody/tr[" + i + "]/td[1]"));

			if (nm.getText().equals(name)) {
				List<WebElement> checkboxes = driver.findElements(
						By.xpath("//div[@data-id='004334a']//tbody/tr[" + i + "]/td/input[@type='checkbox']"));
				for (WebElement cb : checkboxes) {
					safeClick(cb);
				}

				WebElement dropdown = driver.findElement(By.xpath("//div[@data-id='004334a']//tbody/tr[" + i + "]/td/select"));
				Select select = new Select(dropdown);
				select.selectByValue("Sedan");

				driver.findElement(By.xpath("//div[@data-id='004334a']//tbody/tr[" + i + "]/td/input[@type='text']"))
						.sendKeys("Comments");

				WebElement updateBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("demo")));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", updateBtn);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", updateBtn);

				WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("updateDiv")));
				String actualText = successMsg.getText();
				Assert.assertEquals(actualText.trim(), "Details updated successfully.",
						"Update confirmation text mismatch!");
				break;
			}
		}
	}

	public void safeClick(WebElement element) {
	    try {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	        element.click();
	    } catch (Exception e) {
	        // Fallback to JS click if normal click fails
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	    }
	}
	
	@DataProvider
	public Object[][] names() {
		return new Object[][] { { "Tim Watson" }, { "Monica Singh" }, { "Chris Porter" } };
	}

	@AfterClass
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}
}
