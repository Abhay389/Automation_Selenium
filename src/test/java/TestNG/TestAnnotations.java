package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestAnnotations {
	
	/*@BeforeMethod             // if we remove BeforeMethod + AfterMethod then Tests will run sequentially
	public void testMethod()
	{
		System.out.println("This is Before Method");
	}*/
	
	@Test(priority=1) // we can set priority by (priority=1)to execute in order
	public void test1()
	{
		System.out.println("This is test1");
	}
	
	@Test(priority=3)  // we can also put(enabled=false) to not to execute that test. default value of enabled is true
	public void test2()
	{
		System.out.println("This is test2");
	}
	@Test(priority=2)
	public void test3()
	{
		System.out.println("This is test3");
	}
	/*
	@AfterMethod
	public void testAfter()
	{
		System.out.println("This is After Method");
	}*/
	


	
	
	
	

}
