package seleniumpractice;

import java.io.File;
import java.util.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DownloadfileToCustomFolder {

	public static void main(String[] args) throws InterruptedException {
		
		String downloadFolderPath = System.getProperty("user.dir") + File.separator + "JenkinsDownload";
		File jenkinsFileDir = new File(downloadFolderPath);
		if(!jenkinsFileDir.exists()) {
			jenkinsFileDir.mkdir();
		}
		
		Map<String,Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", downloadFolderPath);
		prefs.put("download.prompt_for_download", false);
		
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://get.jenkins.io/war-stable/2.528.1/jenkins.war");
		
		//Verify the file is downloaded successfully
		
		File jenkinsFile = new File(jenkinsFileDir, "jenkins.war");
		int timeoutSeconds = 30;
		int timeElapsed = 0;
		while(timeElapsed<timeoutSeconds && !jenkinsFile.exists()) {
			Thread.sleep(1000);
			timeElapsed++;
			System.out.println("Waiting for file to download....");
		}
		
		if(jenkinsFile.exists()) {
			System.out.println("File downloaded successfully");
		} else {
			System.out.println("File couldn't be downloaded. Timeout Error!!");
		}
		
		driver.quit();
	}

}
