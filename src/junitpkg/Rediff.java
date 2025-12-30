package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff {

	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void display()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Number of link counts="+li.size());
		
		for (WebElement link : li) 
		{
			String l=link.getAttribute("href");
			String linktext=link.getText();
            System.out.println(l +"--------"+linktext);
        }
		
		driver.quit();
	}
}
