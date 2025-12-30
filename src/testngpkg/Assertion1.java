package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion1 {

	ChromeDriver driver;
	String baseUrl="https://www.ebay.com/";
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get(baseUrl);
	}
	@Test
	public void title()
	{
		SoftAssert soft=new SoftAssert();
		String actualtitle= driver.getTitle();
		String exptitle="Ebay";
		soft.assertEquals(actualtitle, exptitle,"title mismatched");
		System.out.println("title compared");
		WebElement logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]"));
		boolean logodisplay=logo.isDisplayed();
		soft.assertTrue(logodisplay,"logo is nopt displayed");
		System.out.println("logo displayed");
		soft.assertAll();
	}
}
