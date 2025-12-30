package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"email\"]")
	WebElement fbEmailField;
	
	@FindBy(xpath="//*[@id=\"pass\"]")
	WebElement fbPswdField;
	
	@FindBy(name="login")
	WebElement fbLoginbutton;
	
	@FindBy(xpath="//*[@id=\"content\"]/div/div/div/div[1]/div/img")
	WebElement fbLogo;
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void setValue(String email,String pswd)
	{
		fbEmailField.sendKeys(email);
		fbPswdField.sendKeys(pswd);
	}
	
	public void loginClick()
	{
		fbLoginbutton.click();
	}
	
	public String titleVerification()
	{
		return driver.getTitle();
	}
	
	public boolean logoDisplay()
	{
		return fbLogo.isDisplayed();
	}
}
