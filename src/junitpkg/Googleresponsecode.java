package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Googleresponsecode {

	ChromeDriver driver;
	String baseUrl="https://www.google.com";
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void display()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Number of link counts="+li.size());
		
		for (WebElement link : li) 
		{
			String l=link.getAttribute("href");
			verify(l);
        }
	}
	 private void verify(String l) {
		
		try
		{
			URI ob=new URI(l);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
			if(con.getResponseCode()==200)
			{
				System.out.println("Successful: Response code=200" +l);
			}
			else if(con.getResponseCode()==404)
			{
				System.out.println("BrokenLink: Response code=404" +l);
			}
		}
		catch (Exception e) 
		{
			System.out.println(e.getMessage());
		}
	}
}
