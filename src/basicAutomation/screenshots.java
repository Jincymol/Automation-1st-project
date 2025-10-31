package basicAutomation;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class screenshots {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
		
		//screenshot capturing
		
		for(int i=1;i<=3;i++)
		{
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	
		File destination = new File ("C:\\Users\\ASUS\\Music\\Jincy\\Notes\\Automation\\sCREENSHOT\\" + i + ".png");
		FileUtils.copyFile(src, destination);
		System.out.println("File  " + i + "  saved");
		
		}
		driver.quit();
	}

}
