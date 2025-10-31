package basicAutomation;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;
public class Edgeset_property {

	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver","C:\\Users\\ASUS\\Music\\Jincy\\Automation\\Edgedriver\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		
		
		//driver.quit();
	    
	} 

}
