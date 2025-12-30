package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	ChromeDriver driver;
	String baseUrl="https://www.facebook.com";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();//open browser
		driver.get(baseUrl);
	}
	@Test
	public void login()
	{
	    WebElement email=driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("abc@123"); //for strings to pass, we use sendKeys()
		driver.findElement(By.xpath("//button[@name='login']")).click(); //for buttons we use click()
	}
}
