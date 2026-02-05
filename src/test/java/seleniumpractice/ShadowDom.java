package seleniumpractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ShadowDom {
	WebDriver driver;
	WebDriverWait wait;

	@BeforeTest
	public void setUp() {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		driver = new ChromeDriver(chromeOptions);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	@Test
	public void shadowDomTest() {
		driver.get("https://jatin99.github.io/ShadowDomAssignment/");
		
		By inputTextBoxLocator = By.cssSelector("input#email");
		WebElement inputTextBox = driver.findElement(inputTextBoxLocator);
		inputTextBox.sendKeys("Sweta");
		
		By divHeaderLocator = By.cssSelector("input#email");
		WebElement divHeader = driver.findElement(divHeaderLocator);
		System.out.println(divHeader.getText());
		
		By usernameTextBoxLocator = By.cssSelector("input[name='username']");
		WebElement usernameTextBox = driver.findElement(usernameTextBoxLocator);
		usernameTextBox.sendKeys("12345");
		
		By submitButtonLocator = By.cssSelector("input#email");
		WebElement submitButton = driver.findElement(submitButtonLocator);
		System.out.println(submitButton.getText());
		
		By combinedDivLocator = By.cssSelector("div.main.header");
		WebElement combinedDiv = driver.findElement(combinedDivLocator);
		System.out.println(combinedDiv.getText());

		By itemOneLocator = By.cssSelector("ul>li");
		WebElement itemOne = driver.findElement(itemOneLocator);
		System.out.println(itemOne.getText());

		List<WebElement> itemList = driver.findElements(itemOneLocator);
		System.out.println(itemList.size());

		By itemThreeLocator = By.cssSelector("ul>li:nth-child(3)");
		WebElement itemThree = driver.findElement(itemThreeLocator);
		System.out.println(itemThree.getText());

		By nestedSpanLocator = By.cssSelector("div>span");
		WebElement nestedSpan = driver.findElement(nestedSpanLocator);
		System.out.println(nestedSpan.getText());
		
		By myComponentLocator = By.xpath("//my-component");
		WebElement myComponent = driver.findElement(myComponentLocator);
		SearchContext shadowContext = myComponent.getShadowRoot();

		By shadowdivHeaderLocator = By.cssSelector("div.header");
		WebElement shadowdivHeader = shadowContext.findElement(shadowdivHeaderLocator);
		System.out.println(shadowdivHeader.getText()); 
	}
	
	@AfterTest
	public void tearDown() {
		if(driver!=null)
			driver.quit();
	}

}
