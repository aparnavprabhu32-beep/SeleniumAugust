package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngDemo {

	//@Beforesuite
	//@Beforetest
	//@Beforeclass
	//@Beforemethod
	//@test
	//@Aftermethod
	//@Afterclass
	//@Aftertest
	//@Aftersuite
	
	@BeforeTest
	public void setUp()
	{
		System.out.println("Browser open");
	}
	
	@BeforeMethod
	public void urlloading()
	{
		System.out.println("Url");
	}
	
	@Test(priority=4,groups= {"smoke","regression"})
	public void test1()
	{
		System.out.println("Test1");
	}
	
	@Test(priority=2,groups= {"sanity"})
	public void test2()
	{
		System.out.println("Test2");
	}
	
	@Test(priority=1,groups= {"smoke"})
	public void test3()
	{
		System.out.println("Test3");
	}
	
	@Test(groups= {"sanity"})
	public void test4()
	{
		System.out.println("Test4");
	}
	
	@AfterMethod
	public void aftrmthd()
	{
		System.out.println("After method");
	}
	
	@AfterTest
	public void tearDown()
	{
		System.out.println("Browser closed");
	}
	
}
