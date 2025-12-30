package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Textverification {

	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/register.php?FormName=user_details";
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void textverification()
	{
		WebElement b = driver.findElement(By.xpath("//input[@value='Check availability']"));
		String button = b.getAttribute("value");
        if(button.equals("Check availability"))
        {
        	System.out.println("Pass");
        }
        else
        {
        	System.out.println("Fail");
        }
        
	}
	
}
