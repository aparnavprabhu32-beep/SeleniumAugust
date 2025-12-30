package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterpgm {
	
	 ChromeDriver driver;
     String baseUrl="https://www.facebook.com/";
     
	@BeforeTest
	public void setUp()
    {
      driver=new ChromeDriver();
      driver.get(baseUrl);
	}
	
	@Parameters({"username", "password"})
	@Test
	public void login(String username, String password)
	{
        driver.findElement(By.id("email")).sendKeys(username);
        driver.findElement(By.id("pass")).sendKeys(password);
        driver.findElement(By.name("login")).click();
	}
	
}
