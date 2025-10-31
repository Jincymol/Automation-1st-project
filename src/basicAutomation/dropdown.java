package basicAutomation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class dropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver(); 			//create webDriver instance
		driver.manage().window().maximize();			//maximize the window
		driver.get("https://letcode.in/dropdowns");		//launch URL
		
		//single select drop down
		//locate DropDown
		WebElement fruits=driver.findElement(By.id("fruits"));
		
		//create an instance of select class
		Select fruitsdropDown=new Select(fruits);
		

		/*
		 //1.select an item using index
		fruitsdropDown.selectByIndex(2);
		System.out.println("The selected value is:"+fruitsdropDown.getFirstSelectedOption().getText());
		
		
		//2.select an item using value
		fruitsdropDown.selectByValue("1");
		System.out.println("The selected value is:"+fruitsdropDown.getFirstSelectedOption().getText());
		
		
		
		
		 //3. select an item using visible text
		fruitsdropDown.selectByVisibleText("Pine Apple");
		System.out.println("The selected value is:"+fruitsdropDown.getFirstSelectedOption().getText());
		
		//4.Display all items in the dropDown
		List<WebElement>items=fruitsdropDown.getOptions();
		System.out.println("The items in the lists are : ");
		for(WebElement item:items)
		{
			System.out.println(item.getText());
		}
		
		//5.Find the size of list
		int listsize=items.size();
		System.out.println("The size of the list is:"+listsize);
		*/
		
		//6. Display last programming language and print all options in the list
		WebElement sharp=driver.findElement(By.id("lang"));
		Select lastprogramming_language=new Select(sharp);
		lastprogramming_language.selectByVisibleText("C#");
		System.out.println("The selected value is:"+lastprogramming_language.getFirstSelectedOption().getText());
		
		List<WebElement>programs=lastprogramming_language.getOptions();
		System.out.println("The programming language in the lists are : ");
		for(WebElement program:programs)
		{
			System.out.println(program.getText());
		}
		
		//select India using value
		WebElement country=driver.findElement(By.id("country"));
		Select countrydropDown=new Select(country);
		countrydropDown.selectByValue("India");
		System.out.println("The selected country is:"+countrydropDown.getFirstSelectedOption().getText());
		
		
		
		
		
		/*//multi select drop down
		WebElement superheros=driver.findElement(By.id("superheros"));
		Select herosdropDown=new Select(superheros);
		
		//check whether the drop down is multiselect or  not
		if(herosdropDown.isMultiple())
		{
			System.out.println("multiselect possible:");
			//select multiple items
			//1.select by value
			herosdropDown.selectByValue("bw");
			
			//select by index
			herosdropDown.selectByIndex(2);
			
			//select by visible text
			herosdropDown.selectByVisibleText("Black Panther");
			
			//display all selected items
			List<WebElement>selectedheros=herosdropDown.getAllSelectedOptions();
			System.out.println("The selected items are:");
			for(WebElement hero:selectedheros)
			{
				System.out.println(hero.getText());
			}
		}
		else 
		{
			System.out.println("multiselect not possible");
		}
		*/
		driver.quit();
	}

}
