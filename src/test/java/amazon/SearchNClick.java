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

public class SearchNClick {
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
    public void searchNClickAProduct() {
    	try {
	    	driver.get("https://www.amazon.in");
	    	WebElement searchBar = wait.until(
	    		    ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))
	    		);
	    	WebElement submitBtn = driver.findElement(By.id("nav-search-submit-button"));
	    	searchBar.sendKeys("iphone 13");
	    	submitBtn.click();
	    	
	    	List<WebElement> suggestions = driver.findElements(By.xpath("//h2//span[contains(text(),'Apple iPhone 13')]"));
	    	if(suggestions.size()>=10)
	    		suggestions.get(9).click();
	    	else {
	    		System.out.println("Less than 10 suggestions available");
	    	}
    	} catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    @AfterClass
    public void tearDown() {
    	if(driver!=null)
    		driver.quit();
    }

}
