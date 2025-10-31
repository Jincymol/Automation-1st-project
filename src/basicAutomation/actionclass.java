package basicAutomation;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionclass {

	public static void main(String[] args) throws InterruptedException {
		

			WebDriver driver=new ChromeDriver(); 	//Create Webdriver Instance
			driver.manage().window().maximize();	//Maximize Window
			driver.get("https://demo.guru99.com/test/simple_context_menu.html");	//Lanuch URL

			Actions act = new Actions(driver);

			//Locate the Right Click Button

			WebElement rightclickbutton=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
			act.contextClick(rightclickbutton).perform();//code of rightclick action
			Thread.sleep(1000);
			//MANUAL ! RIGHT CLICK ON BUTTON--->LIST OF ITEMS--------->SHIFT+CTRL+I----------->SHIFT+CTRL+C SELECT AN ITEM
			//----IDENTIFY the HTML tag of that ITEM

			//Locate the menu item after the right click

			driver.findElement(By.xpath("//li[@class='context-menu-item context-menu-icon context-menu-icon-copy']")).click();
			//Handling alert

			driver.switchTo().alert().accept();
			System.out.println("handled the right click ");
		driver.quit();
	}

}
