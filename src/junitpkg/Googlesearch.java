package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Googlesearch {

	ChromeDriver driver;
	String baseUrl="https://www.google.com";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();//open browser
		driver.get(baseUrl);
	}
	@Test
	public void googleSearch()
	{
	    driver.findElement(By.name("q")).sendKeys("books",Keys.ENTER);
		//driver.findElement(By.name("btnk")).click(); 
	}
	
	
}
