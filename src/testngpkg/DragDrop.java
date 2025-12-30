package testngpkg;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragDrop {

	ChromeDriver driver;
	String baseUrl="https://demo.guru99.com/test/drag_drop.html";
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
			}
	
	@Test
	public void dragdrop()
	{
		Actions actions = new Actions(driver);
		
		WebElement sourceBank = driver.findElement(By.xpath("//a[contains(text(),'BANK')]"));
        WebElement targetDebitAccount = driver.findElement(By.xpath("//ol[@id='bank']/li"));
        actions.dragAndDrop(sourceBank, targetDebitAccount).perform();

     
        WebElement sourceDebitAmount = driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
        WebElement targetDebitAmount = driver.findElement(By.xpath("//ol[@id='amt7']/li"));
        actions.dragAndDrop(sourceDebitAmount, targetDebitAmount).perform();

        
        WebElement sourceSales = driver.findElement(By.xpath("//a[contains(text(),'SALES')]"));
        WebElement targetCreditAccount = driver.findElement(By.xpath("//ol[@id='loan']/li"));
        actions.dragAndDrop(sourceSales, targetCreditAccount).perform();

        
        WebElement sourceCreditAmount = driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
        WebElement targetCreditAmount = driver.findElement(By.xpath("//ol[@id='amt8']/li"));
        actions.dragAndDrop(sourceCreditAmount, targetCreditAmount).perform();
        
        WebElement message=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
        Assert.assertTrue(message.isDisplayed(), "message not displayed");
        
        driver.quit();

		 
	       
	}
}
