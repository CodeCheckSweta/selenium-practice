package spicejet;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SpiceJetAutomation {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeTest
	public void setUp() {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("start-maximized");
		driver = new ChromeDriver(chromeOptions);
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	
	@Test
	public void  searchFlight(){
		driver.get("https://www.spicejet.com/");
		
		By fromCityTextBoxlocator = By.xpath("//div[text()='From']//following-sibling::div/input");
		WebElement fromCityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityTextBoxlocator));
		fromCityTextBox.sendKeys("Mum");
		
		By toCityTextBoxlocator = By.xpath("//div[text()='To']//following-sibling::div/input");
		WebElement toCityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityTextBoxlocator));
		toCityTextBox.sendKeys("Pun");
		
		By calendarPickerLocator = By.xpath("//div[@data-testid='undefined-calendar-picker']");
		WebElement calendarPicker = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarPickerLocator));
		
		By nextButtonLocator = By.xpath(".//*[local-name()='svg' and @data-testid='svg-img']");
		WebElement nextButton = calendarPicker.findElement(nextButtonLocator);
		nextButton.click();
		
		LocalDate localdate = LocalDate.now();
		localdate = localdate.plusMonths(2);
		String month = localdate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int year = localdate.getYear();
		System.out.println(month);
		System.out.println(year);
		
		sleepFor(2);
		By monthCalendarLocator = By.xpath("//div[@data-testid='undefined-month-" + month + "-" + year + "']");
		WebElement monthCalendar = wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalendarLocator));
		
		By dateLocator = By.xpath(".//div[contains(text(),'9')]");
		monthCalendar.findElement(dateLocator).click();
		
		By searchButtonLocator = By.xpath("//div[@data-testid='home-page-flight-cta']");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();
	}

	public static void sleepFor(int timeInSec) {
		try {
			Thread.sleep(timeInSec*1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	@AfterTest
	public void tearDown() {
		if(driver!=null)
			driver.quit();
	}
}
