package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {

	ChromeDriver driver;
	String baseUrl="https://www.facebook.com";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void linkCount()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Number of link counts="+li.size());
	}
}
