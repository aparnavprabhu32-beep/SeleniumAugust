package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {

	ChromeDriver driver;
	String baseUrl="https://www.facebook.com";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();//open browser
		driver.get(baseUrl);
	}
	@Test
	public void titleVerification()
	{
		String actualtitle=driver.getTitle();
		String exp="facebook";
		if(actualtitle.equals(exp))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
	
	@Test
	public void contentVerification()
	{
		String src=driver.getPageSource();
		String expcontent="create";
		if(src.contains(expcontent))
		{
			System.out.println("Content is present");
		}
		else
		{
			System.out.println("Not present");
		}
	}
	@After
	public void tearDown()
	{
		driver.quit();
	}
	
     
      
}
