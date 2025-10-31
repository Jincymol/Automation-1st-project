package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		/*driver.get("https://practicetestautomation.com/practice-test-login/");
		
		//1.ID
		//driver.findElement(By.id("username")).sendKeys("student");
		
		//WebElement password = driver.findElement(By.id("password"));
		//password.sendKeys("Password123");
		
		//driver.findElement(By.id("password")).sendKeys("Password123");
		//driver.findElement(By.id("submit")).click();
		
		
		//Name
		driver.findElement(By.name("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click(); */ 
		
		driver.get("https://www.saucedemo.com/");
		//classname
		//driver.findElement(By.className("input_error")).sendKeys("standard_user");
		//driver.findElement(By.name("password")).sendKeys("secret_sauce");
		//driver.findElement(By.className("submit-button")).click();
		
		//tag name
		//WebElement pdt=driver.findElement(By.tagName("span"));
		//String productName=pdt.getText();
		//System.out.println("The value is "+productName);
		
		//1.ID selector
		//driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		
		//2.Class selector
		//driver.findElement(By.cssSelector(".form_input")).sendKeys("standard_user");
		
		//3.Tag+ID selector
		//driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		//4.Tag+class selector
		driver.findElement(By.cssSelector("input.form_input")).sendKeys("standard_user");
		
		//5.Tag+Attribute selector
		driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("standard_user");
		
		//6/Tag+class+attribute
		//driver.findElement(By.cssSelector("input.form_input[placeholder=Username]")).sendKeys("standard_user");
		
		
		driver.quit();

	}

}
