package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonlocator {

	
	ChromeDriver driver;
	String baseUrl="https://www.amazon.in/";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	
	@Test
	public void locate()
	{
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("books",Keys.ENTER);
		
		driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[6]/div/a")).click();
	    driver.findElement(By.xpath("//div[@id='nav-cart-count-container']/span[@id='nav-cart-count']")).click();
		
	    driver.navigate().back();
		driver.findElement(By.xpath("//a[@id='nav-hamburger-menu']")).click();
	}
}
