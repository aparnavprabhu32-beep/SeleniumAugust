package testngpkg;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;


	    public class Task {
	    	ChromeDriver driver;
        	String baseUrl="https://santamonicaedu.in/";

	    public void setUp()
	    {
	       driver=new ChromeDriver();
	       driver.get(baseUrl);
	    }
	    @Test
	    public void santaMonica()
	    {
	      WebElement logo = driver.findElement(By.xpath("//*[@id=\"logo-img\"]"));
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

	        	 @Test
	        	 public void clickFindCourse() {
	        	        WebElement findCourseBtn = driver.findElement(By.linkText("Find a Course"));
	        	        findCourseBtn.click();
	        	        Assert.assertTrue(driver.getTitle().contains("Course"), "Course page should open");
	        	    }
	        	
	        	  @AfterTest
	        	    public void tearDown() {
	        	        driver.quit();
	        	    }
	    }


