package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logo {

	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/register.php?FormName=user_details";
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void logoverification()
	{
		WebElement logo = driver.findElement(By.xpath("//img[contains(@src,'rediff')]"));
        boolean l=logo.isDisplayed();
        if (l) 
        {
            System.out.println("Logo is displayed on the page.");
        } 
        else
        {
            System.out.println("Logo is not displayed on the page.");
        }
	}
}
