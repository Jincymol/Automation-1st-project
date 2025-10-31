package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

    //ABSOLUTE  xpath

    //    /html/body/div/div/div[2]/div[1]/div/div/form/div[1]/input

    //RELATIVE xpath


    //XPATH creation

        //1.Basic Relative xpath : syntax://tagname[@attribute='value'];

        //driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");

        //2.By multiple attributes : syntax://tagname[@attribute='value1' and @attribute='value2'];

        //driver.findElement(By.xpath("//input[@id='user-name' and @placeholder='Use']")).sendKeys("standard_user");

        //3.using contains syntax://tagname[contains(@attribute,'value'];

        //driver.findElement(By.xpath("//input[contains(@name,'-')]")).sendKeys("standard_user");

        //4.using starts-with syntax: //tagname[starts-with[@attribute,'value'];
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        //driver.findElement(By.xpath("//input[starts-with(@name,'u')]")).sendKeys("standard_user");

        //5.using normalize-space synatx://tagname[normalize-space(text())='Expected Text']
        //normalize-space()[not commonly used with attributes]

        WebElement text=driver.findElement(By.xpath("//div[text()='Swag Labs']"));
        String logoText = text.getText();
        System.out.println("Logo text: " + logoText);

	}

}
