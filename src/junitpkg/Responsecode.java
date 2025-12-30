package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecode {

	ChromeDriver driver;
	String url="https://www.facebook.com";
	
	@Test
	public void test() throws Exception
	{
		URI ob=new URI(url);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		con.connect();
		int code=con.getResponseCode();
		System.out.println(code);
	}
	
}
