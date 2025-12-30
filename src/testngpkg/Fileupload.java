package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriverInfo;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload {

    WebDriverWait wait;
    ChromeDriver driver;
	String baseUrl="https://demo.guru99.com/test/upload/";
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	@Test
	public void upload()
	{
		 WebElement uploadElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("uploadfile_0")));
	     uploadElement.sendKeys("C:\\Users\\Aparna\\Desktop\\Luminar Techonlab Software testing\\Test cases and Bug Reports/Kerala Property Bugreport.xlsx");
	     Assert.assertFalse(uploadElement.getAttribute("value").isEmpty(),"File path should not be empty");

	        
	     WebElement checkBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("terms")));
	     checkBox.click();
	     Assert.assertTrue(checkBox.isSelected(), "Checkbox should be selected");

	     
	     WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submitbutton")));
	     if (checkBox.isSelected())
	     {
	         submitBtn.click();
	     }
	     
	}
}
