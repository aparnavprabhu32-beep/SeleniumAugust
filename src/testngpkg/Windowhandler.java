package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandler {

	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/popup.php");
		
	}
	
	@Test
	public void test()
	{
		String parentWindow=driver.getWindowHandle();
		System.out.println("Parent window title "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
		
		Set<String> allWindowHandles=driver.getWindowHandles();
		
		for(String Handle : allWindowHandles)
		{
			if(!Handle.equalsIgnoreCase(parentWindow))
			{
				driver.switchTo().window(Handle);
				driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("appu@gmail.com");
				driver.close();
			}
			driver.switchTo().window(parentWindow);
		}
	}
}
