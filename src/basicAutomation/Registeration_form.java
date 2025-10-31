package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Registeration_form {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		
		driver.findElement(By.id("name")).sendKeys("DIYA");
		System.out.println("My name is Diya ");
		driver.findElement(By.id("email")).sendKeys("diya@gmail.com");
		System.out.println("My email is diya@gmail.com ");
		driver.findElement(By.id("mobile")).sendKeys("23478532348");
		System.out.println("My mobile is 23478532348");
		driver.findElement(By.id("subjects")).sendKeys("English");
		System.out.println("English is fav.subject");
		driver.findElement(By.id("dob")).sendKeys("24-08-2025");
		
		driver.findElement(By.xpath("//textarea[@id='picture']")).sendKeys("Trivandram");
		System.out.println("trivandram");
		
		driver.findElement(By.xpath("//input[@type='radio' and @class='form-check-input mt-0' and following-sibling::label[text()='Female']]")).click();
		System.out.println("Gender selected: Female");
		//femaleRadio.click();
		
		driver.findElement(By.xpath("//input[@type='checkbox' and @class='form-check-input mt-0' and following-sibling::label[text()='Reading']]")).click();
		System.out.println("Reading");
		
		driver.findElement(By.cssSelector("input[id='picture']")).sendKeys("C:\\Users\\ASUS\\Music\\Jincy\\Notes\\Automation\\sCREENSHOT\\1.png");
		System.out.println("1.png image is loaded");
		
		WebElement stateDropdown = driver.findElement(By.cssSelector("select[id='state']"));
		Select select = new Select(stateDropdown);		// create a Select object
		select.selectByVisibleText("Uttar Pradesh");	// select by visible text
		System.out.println("Current state is Uttar Pradesh ");
		
		WebElement cityDropdown = driver.findElement(By.cssSelector("select[id='city']"));
		Select select1 = new Select(cityDropdown) ;
		select1.selectByVisibleText("Lucknow");
		System.out.println("Current city is Lucknow");
		
		//driver.findElement(By.linkText("Login")).click();
		//System.out.println("successfully logged in");     
		
		    //OR
		
		WebElement btn=driver.findElement(By.linkText("Login"));
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",btn);
		System.out.println("successfully logged in");
		driver.quit();
	}

}
