package redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RedBusAutomation {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void setUp() {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("start-maximized");
		driver = new ChromeDriver(chromeOptions);
		wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	
	@Test
	public void  numberOfBusesBetweenLocations(){
		driver.get("https://www.redbus.in/");
		
		By sourceButtonLocator = By.xpath("//div[contains(text(),'From')]");		//... //div[contains(@class,'srcDestWrapper') and @role='button']
		WebElement sourceButton = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
		sourceButton.click();
		
		By searchSuggestionSectionLocator = By.xpath("//div[contains(@class,'searchSuggestionWrapper')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionSectionLocator));
		selectLocation(driver, wait, "Mumbai");
		selectLocation(driver, wait, "Pune");
		By searchButtonLocator = By.xpath("//button[contains(@class,'searchButtonWrapper')]");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();
		
		By primoButtonLocator = By.xpath("//div[contains(text(),'Primo')]");
		WebElement primoButton = wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocator));
		primoButton.click();		

		By tuppleWrapperLocator = By.xpath("//li[contains(@class,'tupleWrapper')]");
		By busesNameLocator = By.xpath(".//div[contains(@class,'travelsName')]");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
		
		By eveningButtonLocator = By.xpath("//div[contains(text(),'18:00-24:00')]");
		WebElement eveningButton = wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));
		eveningButton.click();
		
		By subTitleLocator = By.xpath("//span[contains(@class,'subtitle')]");
		WebElement subTitle = null;
		if(wait.until(ExpectedConditions.textToBePresentInElementLocated(subTitleLocator,"buses"))) {
			subTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleLocator));
		}
		System.out.println(subTitle.getText());
		
		By endOfListLocator = By.xpath("//span[contains(text(),'End of list')]");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		while(true) {
			List<WebElement> busesList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
			List<WebElement> endOfList = driver.findElements(endOfListLocator);
			if(!endOfList.isEmpty()) {
				break;
			}
			js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", busesList.get(busesList.size()-3));
		}
		List<WebElement> busesList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));

		System.out.println("Total Number of buses: "+ busesList.size());
		for(WebElement bus:busesList) {
			System.out.println(bus.findElement(busesNameLocator).getText());
		}
	}

	private static void selectLocation(WebDriver driver, WebDriverWait wait, String location) {
		WebElement searchTextBoxElement = driver.switchTo().activeElement();
		searchTextBoxElement.sendKeys(location);
		
		By searchCategory = By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement> searchList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategory,2));
		System.out.println(searchList.size());

		WebElement locationSearchResult = searchList.get(0);
		//Chaining of WebElements
		By locationNameLocator = By.xpath(".//div[contains(@class,'listHeader')]");
		List<WebElement> locationList = locationNameLocator.findElements(locationSearchResult);
		System.out.println(locationList.size());
		
		for(WebElement loc:locationList) {
			String lName = loc.getText();
			if(lName.equalsIgnoreCase(location)) {
				loc.click();
				break;
			}
		}
	}
	
	@AfterClass
	public void tearDown() {
		if(driver!=null)
			driver.quit();
	}
}
