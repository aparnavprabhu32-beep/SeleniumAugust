package seleniumpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demoscript {

	public static void main(String[] args) {
		
		//For chrome browser,we use chromedriver
		//For firefox browser,we use firefoxdriver
		//For edge browser, we use edgedriver
		
		ChromeDriver driver=new ChromeDriver(); //to open browser
		driver.get("https://www.facebook.com"); //to launch application
		String actualtitle=driver.getTitle();
		String exptitle="Facebook";
		if(actualtitle.equals(exptitle))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
		

	}

}
