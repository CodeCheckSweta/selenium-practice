package amazon;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.*;
import org.testng.Assert;

public class AmazonAutomationTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(dataProvider = "linkData")
    public void testDigitalContentAndDevicesLinks(String linkName) {
        driver.get("https://www.amazon.in"); 
        
        WebElement hamburgerMenu = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-hamburger-menu")));
        hamburgerMenu.click();

        WebElement digitalContentAndDevicesHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Digital Content and Devices']")));
        List<WebElement> links = digitalContentAndDevicesHeader.findElements(By.xpath(".//following::li/a"));

        boolean linkFound = false;
        for (WebElement link : links) {
            if (link.getText().equals(linkName)) {
                linkFound = true;
                link.click();
                break;
            }
        }

        Assert.assertTrue(linkFound, "Link with name '" + linkName + "' not found under Digital Content and Devices header.");
    }

    @DataProvider(name = "linkData")
    public Object[][] getLinkData() throws IOException {
        return readExcelData(System.getProperty("user.dir") + "/src/test/resources/TestData/TestData.xlsx", "links");		
    }																												

    public Object[][] readExcelData(String filePath, String sheetName) throws IOException {
    	FileInputStream fileInputStream = null;
        Workbook workbook = null;
    	try {
    		fileInputStream = new FileInputStream(filePath);
    		workbook = new XSSFWorkbook(fileInputStream);
         	Sheet sheet = workbook.getSheet(sheetName);
         	
         	if (sheet == null) {
                 throw new RuntimeException("Sheet with name '" + sheetName + "' not found in the Excel file.");
            }

	        int rowCount = sheet.getPhysicalNumberOfRows();
	        Object[][] data = new Object[rowCount - 1][1];
	
	        for (int i = 1; i < rowCount; i++) {
	            Row row = sheet.getRow(i);
	            if (row != null) {
	            	Cell cell = row.getCell(0);
	            	if (cell != null) {
	            		data[i - 1][0] = cell.getStringCellValue();
	            	} else {
	                    data[i - 1][0] = "";  
	                }
	            }
	        }
	        return data;
    	} catch(Exception e){
    		System.err.println("Error reading Excel file at '" + filePath + "': " + e.getMessage());
            return new Object[0][0]; 
    	}  finally {
        	// Close resources
            try {
                if (workbook != null) {
                    workbook.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            } catch (IOException e) {
                System.err.println("Error closing Excel file resources: " + e.getMessage());
            }
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
