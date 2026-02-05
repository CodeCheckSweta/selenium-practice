package makemytrip;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class MakeMyTripTest {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	
	@Test
	public void selectCurrentDate() {
		driver.get("https://www.makemytrip.com/");
		By closeModalButtonLocator =By.xpath("//span[@data-cy='closeModal']");
		WebElement closeModalButton = wait.until(ExpectedConditions.elementToBeClickable(closeModalButtonLocator));
		closeModalButton.click();
		
		By fromCityLabelLocator = By.id("fromCity");
		WebElement fromCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityLabelLocator));
		fromCityLabel.click();		
		By fromCityInputTextboxLocator = By.xpath("//input[@placeholder='From']");
		WebElement fromCityInputTextbox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityInputTextboxLocator));
		fromCityInputTextbox.sendKeys("Mumbai");
		By fromCitySuggestionListLocator = By.xpath("//p[contains(text(),'SUGGESTIONS')]/ancestor::div[contains(@class,'react-autosuggest')]/ul/li");
		boolean state = wait.until(ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(fromCitySuggestionListLocator), 
				ExpectedConditions.numberOfElementsToBeLessThan(fromCitySuggestionListLocator, 12)));
		
		List<WebElement> fromCitySuggestionList = null; 
		
		if(state) {
			fromCitySuggestionList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(fromCitySuggestionListLocator));
		}
		
		for(WebElement suggestion:fromCitySuggestionList) {
			System.out.println(suggestion.getText());
		}
		fromCitySuggestionList.get(0).click();
		
		By toCityLabelLocator = By.id("toCity");
		WebElement toCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityLabelLocator));
		toCityLabel.click();
		By toCityInputTextboxLocator = By.xpath("//input[@placeholder='To']");
		WebElement toCityInputTextbox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityInputTextboxLocator));
		toCityInputTextbox.sendKeys("Bengaluru");
		By toCitySuggestionListLocator = By.xpath("//p[contains(text(),'SUGGESTIONS')]/ancestor::div[contains(@class,'react-autosuggest')]/ul/li");
		state = wait.until(ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(toCitySuggestionListLocator), 
				ExpectedConditions.numberOfElementsToBeLessThan(toCitySuggestionListLocator, 12)));
		List<WebElement> toCitySuggestionList = null;
		if(state) {
			toCitySuggestionList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(toCitySuggestionListLocator));
		}
		
		toCitySuggestionList.get(0).click();
		
		LocalDate targetdate = LocalDate.now();
		targetdate = targetdate.plusDays(5);
		String targetMonth = targetdate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH); // July
		int targetYear = targetdate.getYear(); // 2025
		int targetDay = targetdate.getDayOfMonth(); // 21
		System.out.println(targetDay);
		System.out.println(targetMonth);
		System.out.println(targetYear);
		
		By calendarMonthLocator = By.xpath("//div[contains(text(),'" + targetMonth + " " + targetYear
				+ "')]/ancestor::div[@class=\"DayPicker-Month\"]");

		WebElement calendarMonth = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarMonthLocator));

		By dateLocator = By.xpath(".//p[text()='" + targetDay + "']/ancestor::div[contains(@class,\"DayPicker-Day\")]");
		WebElement date = calendarMonth.findElement(dateLocator);
		date.click();
		
		By searchButtonLocator = By.xpath("//a[text()='Search']");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();
	}
	
	@AfterClass
	public void tearDown() {
		if(driver!=null)
			driver.quit();
	}
}
