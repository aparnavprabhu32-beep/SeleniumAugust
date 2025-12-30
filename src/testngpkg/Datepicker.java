package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {

	ChromeDriver driver;
	String baseUrl="https://demo.automationtesting.in/Datepicker.html";
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
	}
	
	@Test
	public void test()
	{
		String expmonth="May 2026";
		driver.findElement(By.id("datepicker1")).click();
		while(true)
		{
			String monthtext=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			if(monthtext.equals(expmonth))
			{
				System.out.println(monthtext);
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
			}
		}
		
		List<WebElement> datelist=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement dateElement:datelist)
		{
			String date=dateElement.getText();
			if(date.equals("1"))
			{
				dateElement.click();
				break;
			}
		}
		
	}
}
