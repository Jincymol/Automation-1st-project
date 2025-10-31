package basicAutomation;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class wait_cmd {
	public static void main(String[] args) throws IOException
	{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println("waited");
		driver.get("https://www.saucedemo.com/");
		
		// Question 2:Selenium Script (2 Marks) Write a Selenium WebDriver script
		// to open a browser, navigate to a website, and capture a screenshot.
		// List at least two WebDriver commands and one wait command used in your script.
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File destination = new File ("C:\\Users\\ASUS\\Music\\Jincy\\Notes\\Automation\\sCREENSHOT\\.png");
		FileUtils.copyFile(src, destination);
		System.out.println("File saved");
		
		driver.quit();
	}

}
