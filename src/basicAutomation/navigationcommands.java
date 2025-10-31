package basicAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class navigationcommands {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		//start at https://www.google.com
		driver.get("https://www.google.com");
		
		//2.Navigate to https://www.wikipedia.org
		driver.navigate().to("https://www.wikipedia.org");
		
		//3.go back
		driver.navigate().back();
		
		//4.print title and url
	
				
	}

}
