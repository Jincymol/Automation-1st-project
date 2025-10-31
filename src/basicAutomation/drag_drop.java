package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class drag_drop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/droppable");
		
		Actions act = new Actions (driver);

		//Locate the WebElement for drag and drop
		WebElement source=driver.findElement(By.id("draggable"));
		WebElement target=driver.findElement(By.id("droppable"));
		
		//perform drag and drop
		act.dragAndDrop(source, target).perform();
		System.out.println("Drag and Dropped");

		//get the update text from the target

		String Textmsg=target.getText();
		System.out.println("The message generated after dropping :"+Textmsg);
		
		driver.quit();
		
		
		
	}

}
