package basicAutomation;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_picker {

	public static void main(String[] args) throws IOException
	{
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Open the GlobalSQA date picker page
        driver.get("https://www.globalsqa.com/demo-site/datepicker/");

        // 2. Switch to iframe containing the date picker
        WebElement frame = driver.findElement(By.cssSelector(".demo-frame"));
        driver.switchTo().frame(frame);

        // 3. Open the date picker input
        driver.findElement(By.id("datepicker")).click();

        // 4. Select the date "27"
        driver.findElement(By.xpath("//a[text()='27']")).click();

        System.out.println("Date selected successfully!");
	        // 5. Close the browser
	        driver.quit();
		
	}

}
