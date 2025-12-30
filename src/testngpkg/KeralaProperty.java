package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class KeralaProperty {

	ChromeDriver driver;
	String baseUrl="https://keralaproperty.in/member/login/";
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	
	@Test
	public void validlogin()
	{
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("aparnav@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("12345");
		driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
		String expurl="https://keralaproperty.in/member/myhome/";
		wait.until(ExpectedConditions.urlToBe(expurl));
		String actualurl=driver.getCurrentUrl();
		Assert.assertEquals(actualurl, expurl);
		
		driver.quit();
	}
}
