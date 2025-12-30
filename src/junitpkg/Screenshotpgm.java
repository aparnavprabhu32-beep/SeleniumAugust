package junitpkg;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotpgm {

	ChromeDriver driver;
	String baseUrl="file:///C:/Users/Aparna/Desktop/Luminar%20Techonlab%20Software%20testing/alert_example.html";
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void screenshot() throws Exception
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\Aparna\\Desktop\\Luminar Techonlab Software testing/Error1.png"));
		
		WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
		File s=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./Screenshot/buttonscreenshot.png"));
	}
}
