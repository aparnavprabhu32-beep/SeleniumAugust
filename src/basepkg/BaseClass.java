package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.LoginPage;

public class BaseClass {

	
	public static WebDriver driver;
	public static LoginPage ob;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		ob=new LoginPage(driver);
	}
}
