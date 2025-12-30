package testngpkg;



import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Task2 {

	ChromeDriver driver;

	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
	}
	
	@Test
	public void locate()
	{
		
		//WebElement btn=driver.findElement(By.xpath("//button[contains(text(),'Continue shopping')]"));
		//if(btn.isDisplayed())
		//{
			//btn.click();
		//}
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("phones",Keys.ENTER);
		 driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]")).click();
		 ArrayList<String> list=new ArrayList<>(driver.getWindowHandles()); 
		 driver.switchTo().window(list.get(1));
         driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[39]/div[1]/span/span/span/input")).click();
		     

	       
	}
}

	            

