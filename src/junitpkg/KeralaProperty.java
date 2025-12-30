package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaProperty {

	ChromeDriver driver;
	String baseUrl="https://keralaproperty.in//member/login/";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void login()
	{
		WebElement username=driver.findElement(By.xpath("//input[@name='ulogin']"));
		username.sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@name='upass']")).sendKeys("abc@123"); 
		driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
	}
	
	
	}
	
	
