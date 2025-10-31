package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_hovering {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/menu");
		
		//mouse hover
		
		driver.get("https://demoqa.com/menu");
		Actions act = new Actions (driver);
		//Locate the element

		WebElement mainitems2=driver.findElement(By.xpath("//a[text()='Main Item 2']"));
		act.moveToElement(mainitems2).perform();

		WebElement submenulist=driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
		act.moveToElement(submenulist).perform();

		WebElement submenulist2=driver.findElement(By.xpath("//a[text()='Sub Sub Item 2']"));
		act.moveToElement(submenulist2).click().perform();
		System.out.println("handled  mouse hovering");

		//chained action

		/*act.moveToElement(mainitems2)
		   .pause(10000)
		   .moveToElement(submenulist)
		   .pause(10000)
		   .moveToElement(submenulist2)
		   .click()
		   .build()
		   .perform();

		System.out.println("Mouse hovering handled successfully!"); */

		driver.quit();				

	}

}
