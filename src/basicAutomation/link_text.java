package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class link_text {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		//1.ID
		driver.findElement(By.id("username")).sendKeys("student");
		
		//WebElement password = driver.findElement(By.id("password"));
		//password.sendKeys("Password123");
		
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		
		
		//linktext
		//driver.findElement(By.linkText("Log out")).click();
		
		//partial linktext
		driver.findElement(By.partialLinkText("Log")).click();

	}

}
