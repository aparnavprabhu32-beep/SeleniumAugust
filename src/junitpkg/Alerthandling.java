package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerthandling {

	ChromeDriver driver;
	String baseUrl="file:///C:/Users/Aparna/Desktop/Luminar%20Techonlab%20Software%20testing/alert_example.html";
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void alerthandling()
	{
		driver.findElement(By.xpath("//input[@value='Display alert box']")).click();
		Alert a=driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		//a.dismiss(); //to cancel the alert
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Aparna");
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Prabhu");
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		
		
	}
}
