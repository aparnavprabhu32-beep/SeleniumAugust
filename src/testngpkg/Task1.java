package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Task1 {

	ChromeDriver driver;
	String baseUrl="https://register.rediff.com/register/register.php?FormName=user_details";
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	
	@Test
	public void logo()
	{
		
		WebElement logo=driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		boolean logodisplay=logo.isDisplayed();
		Assert.assertTrue(logodisplay,"logo is not displayed");
		System.out.println("logo is displayed");
	}
	
	@Test
	public void radiobtn()
	{
		 WebElement maleRadio = driver.findElement(By.xpath("//input[@value='m']"));
         if (maleRadio.isSelected()) 
	        {
	            System.out.println("Male radio button is selected by default.");
	        } 
	        else 
	        {
	            System.out.println("Male radio button is not selected.");
	        }
	}
	
	@Test
	public void enable()
	{
		WebElement createAccount = driver.findElement(By.xpath("//*[@id=\"Register\"]"));
        if (createAccount.isEnabled())
        {
            System.out.println("Create my account button is enabled.");
        } 
        else
        {
            System.out.println("Create my account button is disabled.");
        }
	}
	
}
